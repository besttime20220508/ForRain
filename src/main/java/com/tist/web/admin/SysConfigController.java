package com.tist.web.admin;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tist.annotation.ProgramInfo;
import com.tist.bean.tree.Node;
import com.tist.domain.FileAttach;
import com.tist.domain.SysConfig;
import com.tist.service.SysConfigImportService;
import com.tist.service.SysConfigService;
import com.tist.util.JsonUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 參數管理
 */
@ProgramInfo("SZ13010")
@Controller("com.tist.web.admin.SysConfigController")
@RequestMapping({"/admin/sys-config"})
public class SysConfigController {

    private static final Logger log = LoggerFactory.getLogger(SysConfigController.class);
    private static final String VIEW_INDEX = "/admin/sys-config/sys-config-index";
    private static final String VIEW_IMPORT = "/admin/sys-config/sys-config-import";

    @Resource
    private SysConfigService sysConfigService;
    @Resource
    private SysConfigImportService sysConfigImportService;

    @RequestMapping({"", "index"})
    public String index(Model model) {
        List<Node> nodes = this.sysConfigService.findAllNodes();
        String configsJson = "[]";
        try {
            configsJson = JsonUtils.stringify(nodes);
        } catch (JsonProcessingException e) {
            log.warn(e.getLocalizedMessage());
        }
        model.addAttribute("configsJson", configsJson);
        return VIEW_INDEX;
    }

    @PostMapping({"add"})
    @ResponseBody
    public SysConfig save(@ModelAttribute("main") @Valid SysConfig main, BindingResult bindingResult) {
        SysConfig target = main;
        if (!bindingResult.hasErrors()) {
            target = this.sysConfigService.save(main);
        }
        return target;
    }

    @GetMapping({"get/{id}"})
    @ResponseBody
    public SysConfig get(@PathVariable("id") String id) {
        return this.sysConfigService.findOne(id);
    }

    @PostMapping({"update"})
    @ResponseBody
    public SysConfig update(@ModelAttribute("main") @Valid SysConfig main, BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) {
            this.sysConfigService.update(main);
        }
        return main;
    }

    @GetMapping({"delete/{id}"})
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        SysConfig target = this.sysConfigService.delete(id);
        return target != null;
    }

    @PostMapping({"rename"})
    @ResponseBody
    public boolean rename(@RequestParam("id") String id, @RequestParam("name") String name) {
        return this.sysConfigService.rename(id, name);
    }

    @PostMapping({"move"})
    @ResponseBody
    public boolean move(@RequestParam("id") String id, @RequestParam("parentId") String parentId, @RequestParam("sort") Integer sort) {
        return this.sysConfigService.move(id, parentId, sort);
    }

    @GetMapping({"import"})
    public String showImport(Model model) {
        model.addAttribute("file", new FileAttach());
        return VIEW_IMPORT;
    }

    @PostMapping({"import"})
    public String importFile(@ModelAttribute("file") FileAttach file, Model model) {
        this.sysConfigImportService.importFile(file.getFile());
        return VIEW_IMPORT;
    }

    /**
     * 取得子類別們
     *
     * @param id 主類別id
     */
    @PostMapping("get-sub-categories")
    @ResponseBody
    public Map<String, String> getSubCategories(@RequestParam("id") String id) {
        SysConfig mainCategory = sysConfigService.findOne(id);
        Map<String, String> subCategoriesMap = new LinkedHashMap<>();
        if (Objects.nonNull(mainCategory)) {
            List<SysConfig> subCategories = mainCategory.getChildren();
            if (Objects.nonNull(subCategories) && !subCategories.isEmpty()) {
                for (SysConfig subCategory : subCategories) {
                    subCategoriesMap.put(subCategory.getId(), subCategory.getName());
                }
            }
        }
        return subCategoriesMap;
    }
}
