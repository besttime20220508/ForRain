var programsJson = [];
var requestMapsJson = [];
$(function () {
    var GET_URL = com.tist.BASE_URL + "/admin/program/get";
    var SAVE_URL = com.tist.BASE_URL + "/admin/program/add";
    var UPDATE_URL = com.tist.BASE_URL + "/admin/program/update";
    var DELETE_URL = com.tist.BASE_URL + "/admin/program/delete";
    var RENAME_URL = com.tist.BASE_URL + "/admin/program/rename";
    var MOVE_URL = com.tist.BASE_URL + "/admin/program/move";
    var MAX_DEPTH = 3;
    var REGEXP_JT_ID = /^j\d+_\d+$/;

    var currentData;
    var controllerMap = {};

    var bindModal = function (program) {
        $(":hidden[name=id]").val(program.id);
        $(":hidden[name=sort]").val(program.sort);
        $(":hidden[name=icon]").val(program.icon);
        $(":hidden[name=largeIcon]").val(program.largeIcon);
        $(":text[name=name]").val(program.name);
        $(":text[name=url]").val(program.url);
        $(".iconpicker-component").html("<i class=\"fa fa-fw fa-" + program.icon + "\"/>");
        if (program.invisible) {
            $(":radio[name=invisible]:eq(0)").click();
        } else {
            $(":radio[name=invisible]:eq(1)").click();
        }
        if (program.controller) {
            $("select[name=controller]").val(program.controller);
            $("#radioController").prop("checked", true).trigger("click");
        } else {
            $("#radioUrl").prop("checked", true).trigger("click");
        }
    };

    programsJson.unshift({
        "id": "root",
        "parent": "#",
        "icon": "fa fa-home",
        "state": {"opened": true}
    });
    $("#programTree").jstree({
        "core": {
            "animation": 0,
            "check_callback": true,
            "themes": {
                "stripes": false,
                "variant": "large"
            },
            "data": programsJson
        },
        "types": {
            "#": {
                "max_children": 1,
                "max_depth": MAX_DEPTH,
                "valid_children": ["menu"]
            },
            "menu": {
                "icon": "glyphicon glyphicon-file",
                "valid_children": ["item"]
            },
            "item": {
                "icon": "glyphicon glyphicon-file"
            }
        },
        "plugins": ["contextmenu", "dnd", "types", "wholerow", "search"],
        "contextmenu": {
            "items": {
                "create": {
                    "separator_before": false,
                    "separator_after": true,
                    "_disabled": function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        return obj.parents.length >= MAX_DEPTH;
                    },
                    "label": "新增",
                    "icon": "fa fa-plus-square",
                    "action": function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        inst.create_node(obj, {"icon": "fa fa-desktop"}, "last", function (new_node) {
                            setTimeout(function () {
                                inst.edit(new_node);
                            }, 0);
                        });
                    }
                },
                "rename": {
                    "separator_before": false,
                    "separator_after": false,
                    "_disabled": function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        return obj.parents.length <= 1;
                    },
                    "label": "更名",
                    "icon": "fa fa-pencil",
                    "action": function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        inst.edit(obj);
                    }
                },
                "remove": {
                    "separator_before": false,
                    "icon": "fa fa-remove",
                    "separator_after": false,
                    "_disabled": function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        return obj.parents.length <= 1;
                    },
                    "label": "刪除",
                    "action": function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        com.tist.util.ModalDialog.confirmDelete(function () {
                            $.getJSON(DELETE_URL + "/" + obj.id, {}, function (result) {
                                if (result) {
                                    if (inst.is_selected(obj)) {
                                        inst.delete_node(inst.get_selected());
                                    } else {
                                        inst.delete_node(obj);
                                    }
                                }
                            });
                        });
                    }
                },
                "editDetail": {
                    "separator_before": false,
                    "separator_after": false,
                    "_disabled": function (data) {
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        return obj.parents.length <= 1;
                    },
                    "label": "編輯",
                    "icon": "fa fa-pencil",
                    "action": function (data) {
                        currentData = data;
                        var inst = $.jstree.reference(data.reference),
                            obj = inst.get_node(data.reference);
                        var parent = inst.get_parent(obj);
                        var icon = inst.get_icon(obj);
                        var id = $(obj).attr("id");
                        if (!REGEXP_JT_ID.test(id)) {
                            $.getJSON(GET_URL + "/" + id, {}, function (result) {
                                bindModal(result);
                                $("#programModal").modal("show");
                            });
                        } else {
                            $("#programModal").modal("show");
                        }
                    }
                }

            }
        },
        "search": {
            "show_only_matches": true
        }
    }).on("rename_node.jstree", function (e, data) {
        if (data.text !== "" && data.text !== data.old) {
            var id = data.node.id;
            var name = data.text;
            $.post(RENAME_URL, {
                "id": id,
                "name": name
            }, function (result) {
            }, "json");
        }
    }).on("move_node.jstree", function (e, data) {
        var id = data.node.id;
        var parentId = (!REGEXP_JT_ID.test(data.parent)) ? data.parent : null;
        var sort = data.position;
        $.post(MOVE_URL, {
            "id": id,
            "parentId": parentId,
            "sort": sort
        }, function (result) {
        }, "json");

    }).on("create_node.jstree", function (e, data) {
        var parentId = (!REGEXP_JT_ID.test(data.parent)) ? data.parent : null;
        var sort = data.position;
        var name = data.node.text;
        var icon = data.node.icon.replace("fa fa-", "");
        $.post(SAVE_URL, {
            "parent.id": parentId,
            "name": name,
            "icon": icon,
            "sort": sort
        }, function (result) {
            if (result.id) {
                data.instance.set_id(data.node, result.id);
            }
        }, "json");
    });

    $(".icp-dd").each(function () {
        var $this = $(this);
        $this.iconpicker({
            title: "請選擇圖示",
            container: $(" ~ .dropdown-menu:first", $this)
        });
    });

    $(".icp").on("iconpickerSelected", function (e) {
        var icon = e.iconpickerValue.replace("fa-", "");
        $(".iconpicker-component").html("<i class=\"fa fa-fw fa-" + icon + "\"/>");
        $(":hidden[name=icon]").val(icon);
    });
    $('[name="url"]').rules("add", {
        notEqualStringArray: ['/admin', '/admin/']
    });
    $("#updateProgram").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }
        $("#programModal").modal("hide");

        var inst = $.jstree.reference(currentData.reference),
            obj = inst.get_node(currentData.reference);
        var parent = inst.get_node(obj.parent);
        var id = (!REGEXP_JT_ID.test(obj.id)) ? obj.id : null;
        var parentId = (!REGEXP_JT_ID.test(obj.parent)) ? obj.parent : null;
        var sort = $.inArray(obj.id, parent.children);
        var url = $(":text[name=url]").val();
        var icon = $(":hidden[name=icon]").val();
        var largeIcon = $(":hidden[name=largeIcon]").val();
        var name = $(":text[name=name]").val();
        var invisible = $(":radio[name=invisible]:eq(0)").prop("checked");
        var controller = null;
        var actions = [];
        if ($("#radioController").prop("checked")) {
            controller = $("select[name=controller]").val();
            var map = controllerMap[controller];
            url = map.base;
            actions = map.actions;
        }
        $.post(UPDATE_URL, {
            "id": id,
            "parent.id": parentId,
            "name": name,
            "icon": icon,
            "largeIcon": largeIcon,
            "sort": sort,
            "url": url,
            "invisible": invisible,
            "controller": controller,
            "actions": actions
        }, function (result) {
            if (result.id) {
                inst.set_id(obj, result.id);
                inst.set_icon(obj, "fa fa-" + icon);
                inst.set_text(obj, name);
            }

        }, "json");
    });


    var renderActions = function () {
        var radioController = $("#radioController")[0];
        if (radioController.checked) {
            $("#actionContainer").removeClass("hide");
            var actionDiv = $("#actionContainer").find("div");
            actionDiv.empty();
            var map = controllerMap[$("select[name=controller]").val()];
            $(map.actions).each(function () {
                actionDiv.append("&nbsp;<button type=\"button\" class=\"btn btn-raised btn-info\">" + this + "</button>");
            });
        } else {
            $("#actionContainer").addClass("hide");
        }
    };

    var checkUrlType = function () {
        $(":radio[name=urlType]").each(function () {
            $(this).parents(".input-group").find(":text,select").prop("disabled", !this.checked);
        });
        renderActions();
    };


    $(":radio[name=urlType]").click(checkUrlType);

    requestMapsJson.sort((a, b) => {
        let textA = a.controller.substr(a.controller.lastIndexOf(".") + 1).replace("Controller", "");
        let textB = b.controller.substr(b.controller.lastIndexOf(".") + 1).replace("Controller", "");
        return textA.localeCompare(textB);
    });

    var select = $("select[name=controller]")[0];

    requestMapsJson.forEach(item => {
        var controller = item.controller;
        var text = controller.substr(controller.lastIndexOf(".") + 1).replace("Controller", "");
        select.add(new Option(text, controller));
        controllerMap[controller] = item;
    });

    $("select[name=controller]").change(function () {
        var map = controllerMap[$(this).val()];
        $(":text[name=url]").val(map.base);
        renderActions();
    });

    checkUrlType();

    var searchInput = '<input type="text" class="jstree-search-input form-control" ' +
        'placeholder="請輸入關鍵字過濾" />';
    $("#programTree").before(searchInput);

    var to = false;
    $(".jstree-search-input").keyup(function () {
        if (to) {
            clearTimeout(to);
        }
        to = setTimeout(function () {
            var v = $(".jstree-search-input").val();
            $("#programTree").jstree(true).search(v);
        }, 250);
    });
});