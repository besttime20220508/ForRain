var eventDateSettingJson = [];

var bindModal = function (eventDateSetting) {
    $(":input[name=id]").val(eventDateSetting.id);
    $(":input[name=yyy]").val(eventDateSetting.yyy);
    $(":input[name=startTime]").val(convertTWDate(eventDateSetting.startTime));
    $(":input[name=endTime]").val(convertTWDate(eventDateSetting.endTime));
    $("#addEventDateSetting").hide();
    $("#updateEventDateSetting").show();
    $("#eventDateSettingModal").modal("show");
};

var newModal = function () {
    $(":input[name=id]").val("");
    $(":input[name=yyy]").val("");
    $(":input[name=startTime]").val("");
    $(":input[name=endTime]").val("");
    $("#addEventDateSetting").show();
    $("#updateEventDateSetting").hide();
    $("#eventDateSettingModal").modal("show");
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
    var INDEX_URL = com.tist.BASE_URL + "/admin/event-date-setting/index";
    var ADD_URL = com.tist.BASE_URL + "/admin/event-date-setting/add";
    var UPDATE_URL = com.tist.BASE_URL + "/admin/event-date-setting/update";

    $("#updateEventDateSetting").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }
        var id = $(":hidden[name=id]").val();
        var yyy = $(":input[name=yyy]").val();
        var startTime = convertDate($(":input[name=startTime]").val());
        var endTime = convertDate($(":input[name=endTime]").val());
        $.post(UPDATE_URL, {
            "id": id,
            "yyy": yyy,
            "startTime": startTime,
            "endTime": endTime
        }, function (result) {
            $("#eventDateSettingModal").modal("hide");
            $(":hidden[name=id]").val("");
            $(":input[name=yyy]").val("");
            $(":input[name=startTime]").val("");
            $(":input[name=endTime]").val("");
            if (result) {
                com.tist.util.ModalDialog.confirm("訊息", "編輯成功", function () {
                    window.location.href = INDEX_URL;
                });
            } else {
                com.tist.util.ModalDialog.confirm("訊息", "編輯失敗", null);
            }
        }, "json");
    });

    $("#addEventDateSetting").click(function () {
        if (!$('#form1').valid()) {
            return false;
        }
        var id = $(":hidden[name=id]").val();
        var yyy = $(":input[name=yyy]").val();
        var startTime = convertDate($(":input[name=startTime]").val());
        var endTime = convertDate($(":input[name=endTime]").val());
        $.post(ADD_URL, {
            "id": id,
            "yyy": yyy,
            "startTime": startTime,
            "endTime": endTime
        }, function (result) {
            $("#eventDateSettingModal").modal("hide");
            $(":hidden[name=id]").val("");
            $(":input[name=yyy]").val("");
            $(":input[name=startTime]").val("");
            $(":input[name=endTime]").val("");
            if (result) {
                com.tist.util.ModalDialog.confirm("訊息", "儲存成功", function () {
                    window.location.href = INDEX_URL;
                });
            } else {
                com.tist.util.ModalDialog.confirm("訊息", "儲存失敗", null);
            }
        }, "json");
    });
});