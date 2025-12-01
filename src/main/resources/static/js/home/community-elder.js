
var newModal = function (id) {
    $(":hidden[name=id]").val(id);
    $(":input[name=endReason]").val("");
    $(":input[name=endReasonOther]").val("");
    $(":input[name=endDate]").val("");
    $(":input[name=endRemark]").val("");
    $("#endModal").modal("show");
};

var convertTWDate = function (date) {
    date = date.split('T')[0];
    var year = date.split('-')[0];
    var yyy = parseInt(year) - 1911;
    return yyy + '/' + date.split('-')[1] + '/' + date.split('-')[2];
};

var convertDate = function (twDate) {
    var yyy = twDate.split('/')[0];
    var year = parseInt(yyy) + 1911;
    return year + twDate.split('/')[1] + twDate.split('/')[2];
};

$(function () {
    var END_URL = com.tist.BASE_URL + "/admin/community-elder/end";

    $("#endBtn").click(function () {
        if (!$('#form2').valid()) {
            return false;
        }
        var id = $(":hidden[name=id]").val();
        var endReason = $(":input[name=endReason]").val();
        var endReasonOther = $(":input[name=endReasonOther]").val();
        var endDate = convertDate($(":input[name=endDate]").val());
        var endRemark = $(":input[name=endRemark]").val();
        
        if (endReason === '其他') {
            endReason = endReasonOther;
        }

        $.post(END_URL, {
            "id": id,
            "endReason": endReason,
            "endDate": endDate,
            "endRemark": endRemark
        }, function (result) {
            $("#endModal").modal("hide");
            $(":hidden[name=id]").val("");
            $(":input[name=endReason]").val("");
            $(":input[name=endReasonOther]").val("");
            $(":input[name=endDate]").val("");
            $(":input[name=endRemark]").val("");
            if (result) {
                com.tist.util.ModalDialog.confirm("訊息", "儲存成功", function () {
                    window.location.href = "/admin/community-elder/view/" + id;
                });
            } else {
                com.tist.util.ModalDialog.confirm("訊息", "儲存成功", null);
            }
        }, "json");
    });

    $(".unend-item").click(function (event) {
        event.preventDefault();
        var button = this;
        com.tist.util.ModalDialog.confirm("確認訊息", "確認解除結案嗎?", function () {
            var url = $(button).attr("formaction");
            $.getJSON(url, function (result) {
                if (result) {
                    $(button).parent().parent().slideUp(200, function () {
                        $(this).remove();
                        var badge = $("ul.pagination span.badge");
                        badge.text(parseInt(badge.text()) - 1);
                    });
                    com.tist.util.ModalDialog.confirm("提示訊息", "解除結案成功");
                    location.reload();
                }
            });
        })
    });
});