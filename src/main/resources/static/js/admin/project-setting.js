

$(function () {
    var COPY_URL = com.tist.BASE_URL + "/admin/project-setting/copy";
    var INDEX_URL = com.tist.BASE_URL + "/admin/project-setting/index";

    $(":input[name=type]").change(function () {
        var selectedName = $(this).find("option:selected").text();
        $("#typeName").html(selectedName);
    });

    $("#copyProjectSetting").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }

        var lastYyy = $(":input[name=lastYyy]").val();
        var type = $(":input[name=type]").val();
        var nextYyy = $(":input[name=nextYyy]").val();
        if (lastYyy && lastYyy !== '' && nextYyy && nextYyy !== '' && type && type !== '') {
            $.post(COPY_URL, {
                "lastYyy": lastYyy.toString(),
                "type": type.toString(),
                "nextYyy": nextYyy.toString()
            }, function (result) {
                $("#projectSettingModal").modal("hide");
                $(":input[name=lastYyy]").val("");
                $(":input[name=type]").val("");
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
});