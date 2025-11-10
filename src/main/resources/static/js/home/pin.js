function pinLoginCheckData() {
    var oidCode = $("#oidCode").val();
    var serNum = $("#sernum").val();
    var pinCode = $("#pinCode").val();

    if (oidCode !== "" && serNum !== "" && pinCode !== "" && pinCode.length >= 6) {
        $.ajax({
            url: com.tist.BASE_URL + "/home/pincode-login/checkData",
            data: {
                queryData: JSON.stringify({
                    oidCode: oidCode,
                    serNum: serNum,
                    pinCode: pinCode
                })
            },
            type: "POST",
            success: function (result) {
                if (result.length > 0) {
                    $("form[name='form1']").submit();
                } else {
                    $("#pinLoginLabel").text("查無此帳號或PinCode輸入錯誤");
                }
            }
        });
    } else {
        $('#pinLoginLabel').text("請確認是否插入卡片後讀取成功並輸入pin碼(至少6碼)，謝謝！");
    }

}

$(function () {
    // 綁定自然人憑證
    $('#pinBindBtn').click(function () {
        var userId = $('#userId').val();
        var password = $('#password').val();
        var oidCode = $("#oidCode").val();
        var serNum = $("#sernum").val();
        var pinCode = $("#pinCode").val();
        if (oidCode !== "" && serNum !== "" && pinCode !== "" && pinCode.length >= 6) {
            $.ajax({
                url: com.tist.BASE_URL + "/home/pincode-login/bind-card",
                data: {
                    bindingData: JSON.stringify({
                        userId: userId,
                        password: password,
                        oidCode: oidCode,
                        serNum: serNum,
                        pinCode: pinCode
                    })
                },
                type: "POST",
                success: function (result) {
                    $('#pinLoginLabel').text(result.message);
                }
            });
        } else {
            $('#pinLoginLabel').text("請確認是否插入卡片後讀取成功並輸入pin碼(至少6碼)，謝謝！");
        }
    });
});
