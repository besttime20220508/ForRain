$(function () {
    initToggleRequired();
});

/**
 * 取得申請歷程
 * @param projectId 案件id
 * @param isPlus 是否為加值頁面
 */
function getHistories(projectId, isPlus) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    let url;
    if (isPlus) {
        url = com.tist.BASE_URL + '/admin/advance-funding-plus-review/get-histories/' + projectId;
    } else {
        url = com.tist.BASE_URL + '/admin/advance-funding-review/get-histories/' + projectId;
    }
    $historyTbody.empty();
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
                    <td>${history.createUserId}</td>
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
 * "已收到領據"勾選動作
 */
function initToggleRequired() {
    const $checkBox = $('input[name="isGetReceipt"]');
    const $dateInput = $('input[name="getReceiptDate"]');
    const $dateLabel = $('label[for="getReceiptDate"]');

    function toggleRequired() {
        if ($checkBox.is(':checked')) {
            $dateInput.attr('disabled', false);
            $dateInput.attr('required', true);
            $dateLabel.addClass('required');
        } else {
            $dateInput.val('');
            $dateInput.attr('disabled', true);
            $dateInput.attr('required', false);
            $dateLabel.removeClass('required');
        }
    }

    toggleRequired();

    $checkBox.on('change', toggleRequired);
}

/**
 * 表單發送
 * @param projectStatus
 * @param currentTab
 * @param isPlus
 * @param message
 */
function sendForm(projectStatus, currentTab, isPlus, message) {
    let $form = $('#form1');
    let url;
    if (isPlus) {
        url = com.tist.BASE_URL + '/admin/advance-funding-plus-review/update/' + projectStatus + '/' + currentTab;
    } else {
        url = com.tist.BASE_URL + '/admin/advance-funding-review/update/' + projectStatus + '/' + currentTab;
    }
    $form.attr('action', url);
    if (projectStatus === 'temp' || projectStatus === 'reviewed-return') {
        // $form.find('[required]').each(function () {
        //     $(this).removeAttr('required');
        // });
        if (projectStatus === 'reviewed-return') {
            com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
                $form.submit();
            });
        } else {
            $form.submit();
        }
    } else {
        com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
            $form.submit();
        });
    }
}