

$(function () {
    var COPY_URL = com.tist.BASE_URL + "/admin/project-point-setting/copy";
    var INDEX_URL = com.tist.BASE_URL + "/admin/project-point-setting/index";

    $("#copyProjectPointSetting").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }

        var lastYyy = $(":input[name=lastYyy]").val();
        var nextYyy = $(":input[name=nextYyy]").val();
        if (lastYyy && lastYyy !== '' && nextYyy && nextYyy !== '') {
            $.post(COPY_URL, {
                "lastYyy": lastYyy.toString(),
                "nextYyy": nextYyy.toString()
            }, function (result) {
                $("#projectPointSettingModal").modal("hide");
                $(":input[name=lastYyy]").val("");
                $(":input[name=nextYyy]").val("");
                if (result) {
                    com.tist.util.ModalDialog.confirm("訊息", "複製成功", function () {
                        window.location.href = INDEX_URL;
                    });
                } else {
                    com.tist.util.ModalDialog.confirm("訊息", "複製失敗", null);
                }
            }, "json");
        } else {
            com.tist.util.ModalDialog.confirm("訊息", "請填寫年度與類型", null);
        }
    });
    CKEDITOR.replace('applyRemark');
    CKEDITOR.replace('equipmentRemark');
    CKEDITOR.replace('serviceRemark');
    CKEDITOR.replace('insuranceRemark');
    CKEDITOR.replace('rentRemark');
    CKEDITOR.replace('staffRemark');
    CKEDITOR.replace('disabilityRemark');
});