$(function () {
    var COPY_URL = com.tist.BASE_URL + "/admin/equipment-price/copy";
    var INDEX_URL = com.tist.BASE_URL + "/admin/equipment-price/index";

    $("#copyEquipmentPrice").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }

        var lastYyy = $(":input[name=lastYyy]").val();
        var nextYyy = $(":input[name=nextYyy]").val();
        if (lastYyy && lastYyy !== '' && nextYyy && nextYyy !== '') {
            if (lastYyy.toString() !== nextYyy.toString()) {
                $.post(COPY_URL, {
                    "lastYyy": lastYyy.toString(),
                    "nextYyy": nextYyy.toString()
                }, function (result) {
                    $("#equipmentPriceModal").modal("hide");
                    $(":input[name=lastYyy]").val("");
                    $(":input[name=nextYyy]").val("");
                    if (result) {
                        com.tist.util.ModalDialog.confirm("訊息", "複製成功", function () {
                            $('#form').submit();
                        });
                    } else {
                        com.tist.util.ModalDialog.confirm("訊息", "複製失敗", null);
                    }
                }, "json");
            } else {
                com.tist.util.ModalDialog.confirm("訊息", "年度不可相同", null);
            }
        } else {
            com.tist.util.ModalDialog.confirm("訊息", "請填寫年度", null);
        }
    });
});