$(function () {
    selectAllCheckBox();
});

// 切換案件狀態並查詢
function changeStatus(projectStatus, currentTab) {
    let form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/yield-pay-back-review/index';
    let $projectStatus = $('[name="conditions[status]"]');
    form.attr('action', url + "/" + currentTab);
    $projectStatus.val(projectStatus);
    form.submit();
}

// 流水號checkbox
function selectAllCheckBox() {
    // 當 #selectAll (主控制) 被點擊時，控制所有 .checkbox-group
    $("#select-all").on("change", function () {
        $(".checkbox-group").prop("checked", $(this).prop("checked"));
    });

    // 當 .checkbox-group 內的 checkbox 變化時，更新主控制 checkbox 狀態
    $(".checkbox-group").on("change", function () {
        $("#select-all").prop("checked", $(".checkbox-group:checked").length === $(".checkbox-group").length);
    });
}

// 取得申請歷程
function getHistories(projectId) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    $historyTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + '/admin/yield-pay-back-review/get-histories/' + projectId,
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
 * 切換案件狀態
 */
function changeProjectStatus(projectStatus, message, currentTab) {
    let selectedIds = [];
    $(".checkbox-group:checked").each(function () {
        selectedIds.push($(this).val());
    });
    if (selectedIds.length === 0) {
        com.tist.util.AlertDialog.confirm("提示訊息", "您未勾選任何方案!");
        return;
    }
    com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
        $.ajax({
            url: com.tist.BASE_URL + "/admin/yield-pay-back-review/changeStatus/" + projectStatus,
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({ids: selectedIds}),
            success: function (response) {
                location.href = com.tist.BASE_URL + "/admin/yield-pay-back-review/index/" + currentTab
            }
        });
    });
}

/**
 * 切換案件狀態 透過批次碼
 */
function changeProjectStatusByBatchCode(projectStatus, message, currentTab) {
    let $selectedOption = $('input[name="batch"]:checked');
    if ($selectedOption.length === 0) {
        com.tist.util.AlertDialog.confirm("提示訊息", "您未勾選任何批次號碼!");
    } else {
        let batchId = $selectedOption.val();
        com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
            $.ajax({
                url: com.tist.BASE_URL + "/admin/yield-pay-back-review/changeStatus-by-batch-code/" + projectStatus + "/" + batchId,
                type: "GET",
                success: function (response) {
                    location.href = com.tist.BASE_URL + "/admin/yield-pay-back-review/index/" + currentTab
                }
            });
        });
    }
}

