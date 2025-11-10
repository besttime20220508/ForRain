package com.tist.web.admin;

import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.UserBean;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.domain.Department;
import com.tist.domain.User;
import com.tist.repository.GenericUserRepository;
import com.tist.security.SecurityContext;
import com.tist.service.*;
import com.tist.util.AuthorityHelper;
import com.tist.util.ControllerUtils;
import com.tist.util.UrlUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.jfree.util.Log;
import org.jxls.common.Context;
import org.jxls.util.JxlsHelper;

import javax.annotation.Resource;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public abstract class GenericUserController<T extends User, S extends GenericUserService<T, ? extends GenericUserRepository<T>>>
        implements CrudHook<T> {

    protected static final String REDIRECT_INDEX = "redirect:index";

    @Autowired
    private UserService userService;
    @Resource
    private RoleService roleService;
    @Resource
    private LocaleMessageService localeMessageService;
    @Resource
    private PasswordConfigService passwordConfigService;
    @Value("${tist.admin.ignore-case:false}")
    private boolean ignoreCase;
    private Map<String, String> disables = null;

    public GenericUserController() {
    }

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == this.disables) {
            this.disables = new LinkedHashMap<>();
            this.disables.put("true", this.localeMessageService.getMessage("department.disable.yes"));
        }

        return this.disables;
    }

    @RequestMapping({ "", "index" })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        this.beforeQuery(queryContext);
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        queryContext.getConditions().put("ge-department.left", helper.getDepartmentLeft().toString());
        queryContext.getConditions().put("le-department.left", helper.getDepartmentRight().toString());
        Page<User> page = this.userService.queryAll(queryContext);
        model.addAttribute("page", page);
        return ControllerUtils.getAdminViewIndex(this.getClass());
    }

    protected List<String> getDepartIds(Department depart) {
        List<String> ids = new ArrayList<>();
        if (depart != null) {
            ids.add(depart.getId());
            if (depart.getParent() != null) {
                ids.addAll(this.getDepartIds(depart.getParent()));
            }
        }

        return ids;
    }

    @GetMapping({ "update/{id}" })
    public String edit(@PathVariable("id") String id, Model model) {
        User currentUser = SecurityContext.getUser();
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        User user = this.userService.findOne(id);
        Department department = user.getDepartment();
        List<String> departIds = this.getDepartIds(user.getDepartment());
        if (!helper.isManager() && !department.equals(currentUser.getDepartment())) {
            departIds = departIds.subList(0, departIds.indexOf(currentUser.getDepartment().getId()) + 1);
        }

        Collections.reverse(departIds);
        String rolesJson = this.roleService.getAvailableRoleJson(helper, user);
        model.addAttribute("user", user);
        model.addAttribute("departIds", departIds);
        if (!helper.isManager() && department.equals(currentUser.getDepartment())) {
            model.addAttribute("lockDepartment", "true");
        } else {
            model.addAttribute("lockDepartment", "false");
        }

        model.addAttribute("rolesJson", rolesJson);
        model.addAttribute("passwordConfig", this.passwordConfigService.findOne());
        return ControllerUtils.getAdminViewInput(this.getClass());
    }

    @PostMapping({ "update" })
    public String update(@Validated({ Update.class }) @ModelAttribute("user") T user, BindingResult result) {
        String viewName = REDIRECT_INDEX;
        if (result.hasErrors()) {
            viewName = ControllerUtils.getAdminViewInput(this.getClass());
        } else {
            // ➤ 處理停用/啟用時間
            if (Boolean.TRUE.equals(user.getDisabled())) {
                // 停用 → 設時間（不管原本是 null 還是有值）
                user.setDisabledTime(LocalDateTime.now());
            } else {
                // 啟用 → 一律清空
                user.setDisabledTime(null);
            }

            this.userService.update(user);
        }

        return viewName;
    }

    @GetMapping({ "add" })
    public String add(Model model) {
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        T user = this.provideEmptyUser();
        String rolesJson = this.roleService.getAvailableRoleJson(helper);
        model.addAttribute("user", user);
        model.addAttribute("rolesJson", rolesJson);
        model.addAttribute("passwordConfig", this.passwordConfigService.findOne());
        return ControllerUtils.getAdminViewInput(this.getClass());
    }

    protected abstract T provideEmptyUser();

    @PostMapping({ "add" })
    public String save(@Validated({ Insert.class }) @ModelAttribute("user") T user, BindingResult result) {
        String viewName = REDIRECT_INDEX;
        if (result.hasErrors()) {
            viewName = ControllerUtils.getAdminViewInput(this.getClass());
        } else {
            // ➤ 處理停用/啟用時間
            if (Boolean.TRUE.equals(user.getDisabled())) {
                // 停用 → 設時間（不管原本是 null 還是有值）
                user.setDisabledTime(LocalDateTime.now());
            } else {
                // 啟用 → 一律清空
                user.setDisabledTime(null);
            }

            this.userService.save(user);
        }

        return viewName;
    }

    @PermissionControl
    @GetMapping({ "delete/{id}" })
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        T target = (T) (this.userService.delete(id));
        return target != null;
    }

    @PermissionControl
    @RequestMapping({ "export" })
    @ResponseBody
    public ResponseEntity<org.springframework.core.io.Resource> export(
            @ModelAttribute("queryContext") QueryContext queryContext) {
        this.beforeQuery(queryContext);

        // 根據查詢條件取得使用者資料
        List<User> users = this.userService.queryAll(queryContext.getConditions());
        Context context = new Context();
        try (InputStream excelTemplate = getClass().getResourceAsStream("/jxls/使用者帳號清冊.xlsx");
                ByteArrayOutputStream baos = new ByteArrayOutputStream();) {
            JxlsHelper.getInstance().processTemplate(excelTemplate, baos, context);
            return ResponseEntity
                    .ok()
                    .header("Content-Disposition",
                            UrlUtils.getFileDownloadHeader("使用者帳號清冊.xlsx"))
                    .body(new ByteArrayResource(baos.toByteArray()));
        } catch (Exception e) {
            Log.info(e.getLocalizedMessage(), e);
        }
        return ResponseEntity.noContent().build();

        // return this.userService.createExportResponseEntity(queryContext);
        // return this.getUserService().createExportResponseEntity(queryContext);
    }

    @PostMapping({ "/queryUserId" })
    @ResponseBody
    public String queryUserId(@RequestParam("userId") String userId) {
        User user = this.ignoreCase ? this.userService.findByUserIdIgnoreCase(userId)
                : this.userService.findByUserId(userId);
        return Objects.isNull(user) ? "" : user.getUserId();
    }

    @GetMapping({ "find-by-department-id" })
    @ResponseBody
    public List<User> findByDepartmentId(@RequestParam("departmentId") Optional<String> optionalDepartmentId) {
        if (optionalDepartmentId.isPresent()) {
            String departmentId = (String) optionalDepartmentId.get();
            return this.userService.findByDepartmentId(departmentId);
        } else {
            return this.userService.findAll();
        }
    }

    public UserService getUserService() {
        return this.userService;
    }

    public void setUserService(final UserService userService) {
        this.userService = userService;
    }

    public RoleService getRoleService() {
        return this.roleService;
    }

    public void setRoleService(final RoleService roleService) {
        this.roleService = roleService;
    }

    public LocaleMessageService getLocaleMessageService() {
        return this.localeMessageService;
    }

    public void setLocaleMessageService(final LocaleMessageService localeMessageService) {
        this.localeMessageService = localeMessageService;
    }

    public PasswordConfigService getPasswordConfigService() {
        return this.passwordConfigService;
    }

    public void setPasswordConfigService(final PasswordConfigService passwordConfigService) {
        this.passwordConfigService = passwordConfigService;
    }
}
