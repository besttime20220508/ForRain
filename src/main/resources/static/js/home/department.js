var parentIds = [""];
var lockDepartmentParent = false;
var showPlaceholder = true;
$(function () {
    var MAX_LEVEL = 5;
    var url = com.tist.BASE_URL + "/admin/department/query";
    var currentIdx = 0;
    var excludeId = $(":hidden[name=id]").val();

    var parentComboChange = function () {
        var parentId = $(this).val();
        $(":hidden[name='parent.id']").val(parentId);
        $(this).nextAll("select").remove();
        if (parentId !== "") {
            createParentComboById(parentId);
        }
    };

    var createParentComboById = function (parentId, defaultId, callback) {
        $.post(url, {
            parentId: parentId
        }, function (result) {
            if ($("select", "#parentContainer").length >= MAX_LEVEL - 1) {
                return;
            }

            var select = document.createElement("select");
            var opts = select.options;
            opts.length = 0;
            opts.add(new Option("請選擇...", ""));
            $(result).each(function () {
                var item = this;
                if (item.id === excludeId) {
                    return;
                }
                var opt = new Option(item.name, item.id);
                opt.selected = (item.id === defaultId);
                opts.add(opt);
            });
            if (opts.length > 1) {
                if (!showPlaceholder && currentIdx === 0) {
                    opts.remove(0);
                }
                $(select).addClass("form-select").css("width", "auto")
                    .appendTo("#parentContainer");
                $(select).change(parentComboChange);
                if (callback) {
                    callback.apply();
                }
            }
            select.disabled = lockDepartmentParent;
        }, "json");
    };
    var createParentComboRecursive = function () {
        if (currentIdx >= parentIds.length) {
            if ($("input[name=id]").val() === "") {
                $("select:eq(0)", "#parentContainer").change();
            }
            return;
        }

        var parentId = (parentIds[currentIdx - 1]) ? parentIds[currentIdx - 1]
            : "";
        var defaultId = parentIds[currentIdx];
        createParentComboById(parentId, defaultId, function () {
            currentIdx++;
            createParentComboRecursive();
        });

    };
    createParentComboRecursive();

});