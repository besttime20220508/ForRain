$(function () {
    initButtonAction();
    // 表單驗證初始化
    com.tist.util.CrudHelper.initValidator('#form1');
    com.tist.util.CrudHelper.initValidator('#form2');
    com.tist.util.CrudHelper.initValidator('#form3');
    $('#form1 [name="advanceAmount"]').rules("add", {
        limitHalfMoney: true
    });
    $('#form2 [name="advanceAmount"]').rules("add", {
        limitHalfMoney: true
    });
});

/**
 * 驗證金額是否為核定金額一半
 */
$.validator.addMethod('limitHalfMoney', function (value, element) {
    if (!value) return true;

    // 將當前輸入值去掉千分位符號並轉成數字
    let currentValue = parseFloat(value.replace(/,/g, ''));

    // 從指定的元素取得文字內容並去掉千分位，轉成數字
    let targetText = $(element).siblings('span').text();
    let match = targetText.match(/[\d,]+/);
    let targetValue = match ? parseFloat(match[0].replace(/,/g, '')) : NaN;
    if (isNaN(currentValue) || isNaN(targetValue)) {
        return false; // 只要有任一方不是數字就驗證失敗
    }
    return currentValue <= targetValue;
}, '必須小於或等於核定金額的一半');

/**
 * 取得申請歷程
 * @param id uuid
 * @param type 取的哪一種歷程
 */
function getHistories(id, type) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    $historyTbody.empty();
    let url;
    if (type === 'advance-funding') {
        url = com.tist.BASE_URL + `/admin/advance-funding/get-histories/${id}`;
    } else {
        url = com.tist.BASE_URL + `/admin/advance-funding/get-yield-histories/${id}`;
    }
    $.ajax({
        url: url,
        type: "GET",
        success: function (response) {
            let rows = "";
            response.forEach(history => {
                let formattedDate = convertToROC(history.createTime);
                let note = history.note || '';
                rows += `
                <tr>
                    <td>${formattedDate}</td>
                    <td>${history.projectStatus}</td>
                    <td>${note}</td>
                </tr>
                `;
            })
            $historyTbody.html(rows);
            $historyModal.modal('show');
        }
    });

    // 轉換LocalDateTime至指定格式
    function convertToROC(isoDateString) {
        let date = new Date(isoDateString);
        if (isNaN(date.getTime())) {
            return "無效日期"; // 避免錯誤
        }

        let rocYear = date.getFullYear() - 1911; // 計算民國年
        let month = String(date.getMonth() + 1).padStart(2, "0"); // 月份補零
        let day = String(date.getDate()).padStart(2, "0"); // 日期補零
        let hours = String(date.getHours()).padStart(2, "0");
        let minutes = String(date.getMinutes()).padStart(2, "0");
        let seconds = String(date.getSeconds()).padStart(2, "0");

        return `${rocYear}/${month}/${day} ${hours}:${minutes}:${seconds}`;
    }
}

/**
 * 初始化所有送出按鈕
 */
let initButtonAction = function () {
    // 預撥申請 送出申請
    $('#main1-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/advance-funding/update';
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            if (!$form.valid()) {
                return
            }
            $form.attr('action', url);
            $form.submit();
        });
    });

    // 加值預撥申請 送出申請
    $('#main2-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form2');
        let url = com.tist.BASE_URL + '/admin/advance-funding/update';
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            if (!$form.valid()) {
                return
            }
            $form.attr('action', url);
            $form.submit();
        });
    });

    // 孳息繳回 送出申請
    $('#main3-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form3');
        let url = com.tist.BASE_URL + '/admin/advance-funding/yield-pay-back-update';
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            if (!$form.valid()) {
                return
            }
            $form.attr('action', url);
            $form.submit();
        });
    });
}

/**
 * 刷新加值預撥核定金額
 * (停用)
 */
function refreshAmount(stationId, yyy) {
    $.ajax({
        url: com.tist.BASE_URL + "/admin/advance-funding/refresh-funding",
        type: "POST",
        data: {
            stationId: stationId,
            yyy: yyy
        },
        success: function (newFunding) {
            let halfValue = Math.floor(newFunding / 2);
            let formatted = halfValue.toLocaleString();
            let $target = $('#plus-limit');
            let originalText = $target.text();
            let updatedText = originalText.replace(/[\d,]+/, formatted);
            $target.text(updatedText);
        }
    })
}