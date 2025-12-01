$(function () {
    $("#select-all").on("change", function () {
        $(".checkbox-group").prop("checked", $(this).prop("checked"));
    });

    // 當 .checkbox-group 內的 checkbox 變化時，更新主控制 checkbox 狀態
    $(".checkbox-group").on("change", function () {
        $("#select-all").prop("checked", $(".checkbox-group:checked").length === $(".checkbox-group").length);
    });
});

function supplementary(message) {
    let selectedIds = [];
    $(".checkbox-group:checked").each(function () {
        selectedIds.push($(this).val());
    });

    let signinDate = $("input[name='signinDate']").val();
    let signinTime = $("input[name='signinTime']").val();
    let activityInformationId = $("#activityInformationId").val();
    if (selectedIds.length === 0) {
        com.tist.util.AlertDialog.confirm("提示訊息", "您未勾選任何長者!");
        return;
    }
    com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
        $.ajax({
            url: com.tist.BASE_URL + "/admin/community-elder-signin/supplementary",
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({
                ids: selectedIds, 
                signinDate: signinDate, 
                signinTime: signinTime, 
                activityInformationId: activityInformationId
            }),
            success: function (response) {
                if (response.success) {
                    location.href = com.tist.BASE_URL + "/admin/community-elder-signin";
                } else {
                    com.tist.util.AlertDialog.confirm("提示訊息", response.msg);
                }                
            }
        });
    });
}
