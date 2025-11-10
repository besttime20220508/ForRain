function pinLoginCheckData() {
    checkHealthCard()
    setTimeout(function () {
        var nhiCode = $("#nhiCode").val();
        var nhiId = $("#nhiId").val();
        var idNum = $("#idNum").val();

        if (nhiCode !== "" && nhiId !== "" && idNum !== "" && nhiCode.length >= 6) {
            $.ajax({
                url: com.tist.BASE_URL + "/home/pincode-login/nhi-checkData",
                data: {
                    queryData: JSON.stringify({
                        nhiCode: nhiCode,
                        nhiId: nhiId,
                        idNum: idNum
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
    }, 1000)

}

$(function () {
    // 綁定健保卡
    $('#pinBindBtn').click(function () {
        checkHealthCard()
        setTimeout(function () {
            var userId = $('#userId').val();
            var password = $('#password').val();
            var nhiCode = $("#nhiCode").val();
            var nhiId = $("#nhiId").val();
            var idNum = $("#idNum").val();
            if (nhiCode !== "" && nhiId !== "" && idNum !== "" && nhiCode.length >= 6) {
                $.ajax({
                    url: com.tist.BASE_URL + "/home/pincode-login/nhi-card",
                    data: {
                        bindingData: JSON.stringify({
                            userId: userId,
                            password: password,
                            nhiCode: nhiCode,
                            nhiId: nhiId,
                            idNum: idNum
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
        }, 1000)
    });
});
