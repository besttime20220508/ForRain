//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.tist.web.admin;

import com.tist.annotation.PermissionControl;
import com.tist.bean.QueryContext;
import com.tist.bean.validation.group.Insert;
import com.tist.bean.validation.group.Update;
import com.tist.domain.Department;
import com.tist.domain.DepartmentType;
import com.tist.domain.FeatureWithNo;
import com.tist.domain.User;
import com.tist.repository.GenericDepartmentRepository;
import com.tist.security.SecurityContext;
import com.tist.service.CrudHook;
import com.tist.service.FileAttachService;
import com.tist.service.GenericDepartmentService;
import com.tist.service.LocaleMessageService;
import com.tist.util.AuthorityHelper;
import com.tist.util.ControllerUtils;
import com.tist.util.EnumUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;

public abstract class GenericDepartmentController<T extends Department, S extends GenericDepartmentService<T, ? extends GenericDepartmentRepository<T>>> implements CrudHook<T> {
    private static final Logger log = LoggerFactory.getLogger(GenericDepartmentController.class);
    protected static final String REDIRECT_INDEX = "redirect:index";
//    @Autowired
//    private S departmentService;

    @Autowired
    private GenericDepartmentService departmentService;

    @Resource
    private FileAttachService fileAttachService;
    @Resource
    private LocaleMessageService localeMessageService;
    private Map<String, DepartmentType> types = null;
    private Map<String, String> cloudOpens = null;
    private Map<String, String> disables = null;

    public GenericDepartmentController() {
    }

    @ModelAttribute("types")
    public Map<String, DepartmentType> getTypes() {
        if (null == this.types) {
            this.types = EnumUtils.getMap(DepartmentType.class);
        }

        return this.types;
    }

    @ModelAttribute("cloudOpens")
    public Map<String, String> getCloudOpens() {
        if (null == this.cloudOpens) {
            this.cloudOpens = new LinkedHashMap();
            this.cloudOpens.put("true", this.localeMessageService.getMessage("department.cloud.enable"));
        }

        return this.cloudOpens;
    }

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == this.disables) {
            this.disables = new LinkedHashMap();
            this.disables.put("true", this.localeMessageService.getMessage("department.disable.yes"));
        }

        return this.disables;
    }

    @RequestMapping({"", "index"})
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        queryContext.getConditions().put("ge-left", helper.getDepartmentLeft().toString());
        queryContext.getConditions().put("le-left", helper.getDepartmentRight().toString());
        Page<T> page = this.departmentService.queryAll(queryContext);
        model.addAttribute("page", page);
        return ControllerUtils.getAdminViewIndex(this.getClass());
    }

    @RequestMapping({"export"})
    @ResponseBody
    public ResponseEntity<org.springframework.core.io.Resource> export(@ModelAttribute("queryContext") QueryContext queryContext) {
        QueryContext context = null != queryContext ? queryContext : new QueryContext();
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        context.getConditions().put("ge-left", helper.getDepartmentLeft().toString());
        context.getConditions().put("le-left", helper.getDepartmentRight().toString());
        return this.getDepartmentService().createExportResponseEntity(queryContext);
    }

    @GetMapping({"add"})
    public String add(Model model) {
        T department = this.provideEmptyDepartment();
        model.addAttribute("department", department);
        model.addAttribute("parentIds", new ArrayList());
        return ControllerUtils.getAdminViewInput(this.getClass());
    }

    protected abstract T provideEmptyDepartment();

    @PostMapping({"add"})
    public String save(@Validated({Insert.class}) @ModelAttribute("department") T department, BindingResult bindingResult) {
        String viewName = "redirect:index";
        if (bindingResult.hasErrors()) {
            viewName = ControllerUtils.getAdminViewInput(this.getClass());
        } else {
            this.departmentService.save(department);
        }

        return viewName;
    }

    @GetMapping({"update/{id}"})
    public String edit(@PathVariable("id") String id, Model model) {
        User currentUser = SecurityContext.getUser();
        AuthorityHelper helper = new AuthorityHelper(currentUser);
//        T department = (Department)this.departmentService.findOne(id);
        Department department = (Department) this.departmentService.findOne(id);
        model.addAttribute("department", department);
        List<String> parentIds = this.getParentIds(department);
        if (!helper.isManager() && !department.equals(currentUser.getDepartment())) {
            parentIds = parentIds.subList(0, parentIds.indexOf(currentUser.getDepartment().getId()) + 1);
        }

        Collections.reverse(parentIds);
        model.addAttribute("parentIds", parentIds);
        if (!helper.isManager() && department.equals(currentUser.getDepartment())) {
            model.addAttribute("lockDepartmentParent", "true");
        } else {
            model.addAttribute("lockDepartmentParent", "false");
        }

        return ControllerUtils.getAdminViewInput(this.getClass());
    }

    protected List<String> getParentIds(Department depart) {
        List<String> ids = new ArrayList();
        Department parent = depart.getParent();
        if (parent != null) {
            ids.add(parent.getId());
            ids.addAll(this.getParentIds(parent));
        }

        return ids;
    }

    @PostMapping({"update"})
    public String update(@Validated({Update.class}) @ModelAttribute("department") T department, BindingResult bindingResult) {
        String viewName = "redirect:index";
        if (bindingResult.hasErrors()) {
            viewName = ControllerUtils.getAdminViewInput(this.getClass());
        } else {
            this.departmentService.update(department);
        }

        return viewName;
    }

    @GetMapping({"delete/{id}"})
    @ResponseBody
    @PermissionControl
    public boolean delete(@PathVariable("id") String id) {
//        T target = (Department)this.departmentService.delete(id);
        Department target = (Department) this.departmentService.delete(id);
        return target != null;
    }

    @RequestMapping({"query"})
    @ResponseBody
    public List<FeatureWithNo> query(@RequestParam(value = "parentId", required = false) String parentId) {
        List result;
        if (StringUtils.isEmpty(parentId)) {
            AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
            if (helper.isManager()) {
                result = this.departmentService.findAllByParentIsNullOrderBySortAsc();
            } else {
                Department depart = SecurityContext.getUser().getDepartment();
                result = Collections.singletonList(FeatureWithNo.of(depart.getId(), depart.getName(), depart.getNo()));
            }
        } else {
            result = this.departmentService.findAllByParentIdOrderBySortAsc(parentId);
        }

        return result;
    }

    @PostMapping({"/findByNameLikeForHomeLink"})
    @ResponseBody
    public List<T> findByNameLikeForHomeLink(@RequestParam("like-name") String likeName) {
        List<T> list = new ArrayList();
        if (!StringUtils.isEmpty(likeName)) {
            AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
            Collection<DepartmentType> departmentTypes = new HashSet();
            departmentTypes.add(DepartmentType.中央);
            departmentTypes.add(DepartmentType.縣市);
            departmentTypes.add(DepartmentType.社區據點);
            departmentTypes.add(DepartmentType.長青學苑);
            list = this.departmentService.findByLeftBetweenAndTypesInAndNameLike(helper.getDepartmentLeft(), helper.getDepartmentRight(), departmentTypes, "%" + likeName + "%");
        }

        return (List) list;
    }

    @PostMapping({"query-like"})
    @ResponseBody
    public List<T> queryLike(@RequestParam("name") String name) {
        List<T> list = new ArrayList();
        if (!StringUtils.isEmpty(name)) {
            AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
            Map<String, String> conditions = new HashMap();
            conditions.put("ge-left", helper.getDepartmentLeft().toString());
            conditions.put("le-left", helper.getDepartmentRight().toString());
            conditions.put("like-name", name);
            list = this.departmentService.queryAll(conditions);
        }

        return (List) list;
    }

    public GenericDepartmentService getDepartmentService() {
        return this.departmentService;
    }

    public void setDepartmentService(final S departmentService) {
        this.departmentService = departmentService;
    }

    public void setFileAttachService(final FileAttachService fileAttachService) {
        this.fileAttachService = fileAttachService;
    }

    public void setLocaleMessageService(final LocaleMessageService localeMessageService) {
        this.localeMessageService = localeMessageService;
    }
}