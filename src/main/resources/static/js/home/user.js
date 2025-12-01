var departIds = [""];
var MAX_LEVEL = 5;
var lockDepartment = false;
var showPlaceholder = true;
$(function () {
    var url = com.tist.BASE_URL + "/admin/department/query";
    var currentIdx = 0;

    var departComboChange = function () {
        var departId = $(this).val();
        $(":hidden[name='department.id']").val(departId);

        createUserCombo(departId);

        $(this).nextAll("select").remove();
        if (departId !== "") {
            createDepartComboById(departId);
        }
    };

    var createUserCombo = function (departId) {
        var userContainer = $("#userContainer");
        if (0 == userContainer.length) {
            return;
        }
        var url = com.tist.BASE_URL + "/admin/user/find-by-department-id";
        $.getJSON(url, {departmentId: departId}).done(function (data) {
            var combo = userContainer.find("select");
            var select;
            if (combo.length == 0) {
                select = document.createElement("select");
                $(select).addClass("form-select").appendTo(userContainer);
            } else {
                select = combo[0];
            }
            var opts = select.options;
            opts.length = 0;
            opts.add(new Option("請選擇...", ""));
            $(data).each(function () {
                var opt = new Option(this.name, this.id);
                $(opt).data("user", this);
                opts.add(opt);
            });
        });

    };

    var createDepartComboById = function (parentId, defaultId, callback) {
        $.post(url, {
            parentId: parentId
        }, function (result) {
            if ($("select", "#departContainer").length >= MAX_LEVEL - 1) {
                return;
            }

            var select = document.createElement("select");
            var opts = select.options;
            opts.length = 0;
            opts.add(new Option("請選擇...", ""));
            for (var i = 0; i <= result.length - 1; i++) {
                var item = result[i];
                var opt = new Option(item.name, item.id);
                opt.selected = (item.id === defaultId);
                opts.add(opt);
            }
            if (opts.length > 1) {
                if (!showPlaceholder && currentIdx == 0) {
                    opts.remove(0);
                }
                $(select).addClass("form-select").css("width", "auto")
                    .appendTo("#departContainer");
                $(select).change(departComboChange);
                if (callback) {
                    callback.apply();
                }
            }
        }, "json");
    };
    var createDepartComboRecursive = function () {
        if (currentIdx >= departIds.length) {
            if ($("input[name=id]").val() == "") {
                $("select:eq(0)", "#departContainer").change();
            }
            return;
        }
        var departId = (departIds[currentIdx - 1]) ? departIds[currentIdx - 1]
            : "";
        var defaultId = departIds[currentIdx];
        createDepartComboById(departId, defaultId, function () {
            currentIdx++;
            createDepartComboRecursive();
        });

    };
    if (!lockDepartment) {
        createDepartComboRecursive();
    }


});

var rolesJson = [];
$(function () {
    rolesJson.unshift({
        "id": "root",
        "parent": "#",
        "icon": "fa fa-home",
        "state": {"opened": true}
    });
    /**
     * 將HIDDEN的元素開啟
     */
    rolesJson.forEach(function (value) {
        if (value.state.hidden === true) {
            value.state.hidden = false;
            rolesJson[0].state.disabled = true;
        }
    });
    /**
     * jsTree
     */
    $("#roleTree")
        .on('select_node.jstree', function (e, data) {
            if (data.event) {
                data.instance.select_node(data.node.children_d);
            }
        })
        .on('deselect_node.jstree', function (e, data) {
            if (data.event) {
                data.instance.deselect_node(data.node.children_d);
            }
        })
        .jstree({
            "core": {
                "animation": 0,
                "check_callback": true,
                "themes": {
                    "stripes": false,
                    "variant": "large"
                },
                "data": rolesJson
            },
            "plugins": ["checkbox", "wholerow"],
            "checkbox": {cascade: "", three_state: false},
            "expand_selected_onload": true
        });

    $("form.tist-validate").submit(function () {
        var form = this;
        var ids = $("#roleTree").jstree("get_selected");
        var idx = -1;
        var roleInput = [];
        $('.fake').each(function (index, data) {
            roleInput.push($(data).val());
        });
        $(ids).each(function (index) {
            if (roleInput.indexOf(this.valueOf()) === -1) {
                idx++;
                var hidden = document.createElement("input");
                var name = "roleIds[" + idx + "]";
                $(hidden).attr({"type": "hidden", "name": name}).val(this).appendTo(form);
                $(hidden).addClass('fake');
            }

        });
    });

});

/**
 * 判斷userId是否重複
 */
$(function () {
    $(".id-exist").hide();
    $("#userId").change(function () {
        $.post(com.tist.BASE_URL + "/admin/user/queryUserId", {userId: $(this).val()}, function (data) {
            if (!data) {
                $(".id-exist").hide();
            } else {
                $(".id-exist").show();
                $("#userId").val("");
            }
        }, 'html');
    });
});