var communityCenterSettingJson = [];

function clearCustomForm() {
    document
        .querySelectorAll('input[type="text"], textarea, select:not(.page-size)')
        .forEach(el => el.value = '');
    $('input[name="conditions[disabled]"][value="true"]').prop('checked', false);
    $('input[name="conditions[disabled]"][value="false"]').prop('checked', false);
}

var bindModal = function (communityCenterSetting) {
    $(":input[name=id]").val(communityCenterSetting.id);
    if (communityCenterSetting.city && communityCenterSetting.city.id) {
        $(":input[name=city]").val(communityCenterSetting.city.id).trigger('change');
    }
    setTimeout(function(){
        if (communityCenterSetting.town && communityCenterSetting.town.id) {
            $(":input[name=town]").val(communityCenterSetting.town.id).trigger('change');
        }
        setTimeout(function(){
            if (communityCenterSetting.village && communityCenterSetting.village.id) {
                $(":input[name=village]").val(communityCenterSetting.village.id).trigger('change');
            }
        }, 200);
    }, 200);
    $(":input[name=address]").val(communityCenterSetting.address);
    if (communityCenterSetting.disabled === true) {
        $('input[name="disabled"][value="true"]').prop('checked', true);
    } else if (communityCenterSetting.disabled === false) {
        $('input[name="disabled"][value="false"]').prop('checked', true);
    }
    $("#addCommunityCenterSetting").hide();
    $("#updateCommunityCenterSetting").show();
    $("#communityCenterSettingModal").modal("show");
};

var newModal = function () {
    $(":input[name=id]").val("");
    $(":input[name=city] option").each(function() {
        if ($(this).text() === "台北市" || $(this).text() === "臺北市") {
            $(":input[name=city]").val($(this).val());
        }
    });
    $(":input[name=town]").val("");
    $(":input[name=village]").val("");
    $(":input[name=address]").val("");
    $('input[name="disabled"][value="true"]').prop('checked', false);
    $('input[name="disabled"][value="false"]').prop('checked', false);
    $("#addCommunityCenterSetting").show();
    $("#updateCommunityCenterSetting").hide();
    $("#communityCenterSettingModal").modal("show");
};

$(function () {
    var ADD_URL = com.tist.BASE_URL + "/admin/community-center-setting/add";
    var UPDATE_URL = com.tist.BASE_URL + "/admin/community-center-setting/update";

    $("#updateCommunityCenterSetting").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }
        var id = $(":hidden[name=id]").val();
        var city = $(":input[name=city]").val();
        var town = $(":input[name=town]").val();
        var village = $(":input[name=village]").val();
        var address = $(":input[name=address]").val();
        var disabled = $('input[name="disabled"]:checked').val();
        $.post(UPDATE_URL, {
            "id": id,
            "city.id": city,
            "town.id": town,
            "village.id": village,
            "address": address,
            "disabled": disabled
        }, function (result) {
            $("#communityCenterSettingModal").modal("hide");
            $(":input[name=id]").val("");
            $(":input[name=city] option").each(function() {
                if ($(this).text() === "台北市" || $(this).text() === "臺北市") {
                    $(":input[name=city]").val($(this).val());
                }
            });
            $(":input[name=town]").val("");
            $(":input[name=village]").val("");
            $(":input[name=address]").val("");
            $('input[name="disabled"][value="true"]').prop('checked', false);
            $('input[name="disabled"][value="false"]').prop('checked', false);
            if (result) {
                com.tist.util.ModalDialog.confirm("訊息", "編輯成功", function () {
                    $('#form').submit();
                });
            } else {
                com.tist.util.ModalDialog.confirm("訊息", "編輯失敗", null);
            }
        }, "json");
    });

    $("#addCommunityCenterSetting").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }
        var id = $(":hidden[name=id]").val();
        var city = $(":input[name=city]").val();
        var town = $(":input[name=town]").val();
        var village = $(":input[name=village]").val();
        var address = $(":input[name=address]").val();
        var disabled = $('input[name="disabled"]:checked').val();
        $.post(ADD_URL, {
            "id": id,
            "city.id": city,
            "town.id": town,
            "village.id": village,
            "address": address,
            "disabled": disabled
        }, function (result) {
            $("#communityCenterSettingModal").modal("hide");
            $(":input[name=id]").val("");
            $(":input[name=city] option").each(function() {
                if ($(this).text() === "台北市" || $(this).text() === "臺北市") {
                    $(":input[name=city]").val($(this).val());
                }
            });
            $(":input[name=town]").val("");
            $(":input[name=village]").val("");
            $(":input[name=address]").val("");
            $('input[name="disabled"][value="true"]').prop('checked', false);
            $('input[name="disabled"][value="false"]').prop('checked', false);
            if (result) {
                com.tist.util.ModalDialog.confirm("訊息", "儲存成功", function () {
                    $('#form').submit();
                });
            } else {
                com.tist.util.ModalDialog.confirm("訊息", "儲存失敗", null);
            }
        }, "json");
    });
});