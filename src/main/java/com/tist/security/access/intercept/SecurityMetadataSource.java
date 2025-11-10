package com.tist.security.access.intercept;

import com.tist.bean.SimpleRule;
import com.tist.config.TistSecurityConfig;
import com.tist.repository.RoleRepository;
import com.tist.service.AccessRuleService;
import com.tist.service.ProgramService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.security.web.util.matcher.RegexRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.condition.PatternsRequestCondition;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
@Slf4j
public class SecurityMetadataSource implements FilterInvocationSecurityMetadataSource {

    private static final String QUERY_PARAM_PATTERN = "(\\?[\\w\\.=&\\-\\+@:#;_]+)?";

    @Resource
    private RequestMappingHandlerMapping requestMappingHandlerMapping;
    @Resource
    private RoleRepository roleRepository;
    @Resource
    private ProgramService programService;
    @Resource
    private AccessRuleService accessRuleService;
    @Resource
    private TistSecurityConfig config;

    private static final Map<String, Collection<ConfigAttribute>> resourceToRoles = new ConcurrentHashMap<>();
    private static final Map<String, RegexRequestMatcher> resourceToRequestMatchers = new ConcurrentHashMap<>();

    @PostConstruct
    private void loadResource() {
        this.loadBaseResource();
        this.loadFunctionResource();
    }

    public void reloadResource() {
        resourceToRoles.clear();
        resourceToRequestMatchers.clear();
        this.loadResource();
    }

    /**
     * 取得所有RestAPI，所有角色都能執行
     */
    private void loadBaseResource() {
        List<String> roleNos = this.roleRepository.findActiveRoleNos();
        Map<RequestMappingInfo, HandlerMethod> methods = this.requestMappingHandlerMapping.getHandlerMethods();

        for (Map.Entry<RequestMappingInfo, HandlerMethod> entry : methods.entrySet()) {
            RequestMappingInfo requestMappingInfo = entry.getKey();
            HandlerMethod handlerMethod = entry.getValue();
            Class<?> clazz = handlerMethod.getBeanType();
            if ((clazz.isAnnotationPresent(RestController.class) || handlerMethod.getMethod().isAnnotationPresent(ResponseBody.class))) {
                PatternsRequestCondition condition = requestMappingInfo.getPatternsCondition();
                if (condition != null) {
                    // "全部角色"都能訪問 == 不限制角色皆可訪問
                    for (String pattern : condition.getPatterns()) {
                        resourceToRoles.put(pattern, SecurityConfig.createList(roleNos.toArray(new String[0])));
                        String fixedPattern = this.processRequestMapping(pattern, Pattern.compile("\\{.+\\}"), "[-\\w\\.]+") + QUERY_PARAM_PATTERN;
                        resourceToRequestMatchers.put(pattern, new RegexRequestMatcher(fixedPattern, null));
                    }
                }
            }
        }

        log.info("Loading Base Resource");
    }

    private void addResource(String urlPattern, String... roles) {
        resourceToRoles.put(urlPattern, SecurityConfig.createList(roles));
        resourceToRequestMatchers.put(urlPattern, new RegexRequestMatcher(urlPattern, null));
    }

    private void loadFunctionResource() {
        this.config.getAnonymousUrls().forEach((url) -> this.addResource(url, "ROLE_ANONYMOUS"));
        List<String> urlPatterns = this.programService.findActiveUrlPatterns();
        urlPatterns.forEach((urlPattern) -> this.addResource(urlPattern, "ROLE_ADMIN"));
        List<SimpleRule> rules = this.accessRuleService.findAllSimpleRules();
        rules.forEach((rule) -> {
            if (resourceToRoles.containsKey(rule.getUrlPattern())) {
                (resourceToRoles.get(rule.getUrlPattern())).add(new SecurityConfig(rule.getRole()));
            }

        });
        log.info("Loading Function Resource");
    }

    private String processRequestMapping(String url, Pattern pattern, String replacement) {
        Matcher matcher = pattern.matcher(url);
        if (matcher.find()) {
            url = this.processRequestMapping(url.replace(matcher.group(), replacement), pattern, replacement);
        }

        return url;
    }

    public Collection<ConfigAttribute> getAttributes(Object object) throws IllegalArgumentException {
        if (object instanceof FilterInvocation) {
            HttpServletRequest request = ((FilterInvocation) object).getRequest();
            String uri = request.getRequestURI();
            String method = request.getMethod();

            // 要放行的 API
            // 避免前端使用地址3階下拉功能無法取得資料
            if ("/admin/country-code/query".equals(uri) && "POST".equalsIgnoreCase(method)) {
                return null;
            }

            for (Map.Entry<String, Collection<ConfigAttribute>> entry : resourceToRoles.entrySet()) {
                RequestMatcher requestMatcher = resourceToRequestMatchers.get(entry.getKey());
                if (requestMatcher.matches(request)) {
                    return entry.getValue();
                }
            }
        }
        return SecurityConfig.createList("ROLE_NONE");
    }

    public Collection<ConfigAttribute> getAllConfigAttributes() {
        return null;
    }

    public boolean supports(Class<?> clazz) {
        return FilterInvocation.class.isAssignableFrom(clazz);
    }
}
