$(function () {
    selectAllCheckBox();
    batchSave();
});

// 切換案件狀態並查詢
function changeStatus(projectStatus, currentTab) {
    let form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/advance-funding-plus-review/index';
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
        url: com.tist.BASE_URL + '/admin/advance-funding-plus-review/get-histories/' + projectId,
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
            url: com.tist.BASE_URL + "/admin/advance-funding-plus-review/changeStatus/" + projectStatus,
            type: "POST",
            contentType: "application/json",
            data: JSON.stringify({ids: selectedIds}),
            success: function (response) {
                location.href = com.tist.BASE_URL + "/admin/advance-funding-plus-review/index/" + currentTab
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
                url: com.tist.BASE_URL + "/admin/advance-funding-plus-review/changeStatus-by-batch-code/" + projectStatus + "/" + batchId,
                type: "GET",
                success: function (response) {
                    location.href = com.tist.BASE_URL + "/admin/advance-funding-plus-review/index/" + currentTab
                }
            });
        });
    }
}

/**
 * 修改批次資訊(通過加註)
 */
function addBatchNote() {
    let $modal = $('#batch-modal');
    let $selectedOption = $('input[name="batch"]:checked');
    if ($selectedOption.length === 0) {
        com.tist.util.AlertDialog.confirm("提示訊息", "您未勾選任何批次號碼!");
    } else {
        initBatchModal($modal, $selectedOption.val());
        $modal.modal({
            backdrop: 'static' // 不允許點旁邊進行關閉
        }).modal('show');
    }
}

/**
 * 點擊新增財產資訊後，初始化模板
 */
function initBatchModal($modal, batchId) {
    let batchFormContainer = $modal.find('#batch-form-container');
    batchFormContainer.empty(); // 先清空
    let $formTemplate = $('#batch-form-template');
    let $clonedForm = $formTemplate.clone(true);
    initializeDatepickerTW($clonedForm.find('input.datepickerTW').removeClass('hasDatepicker')); // 日期欄位
    batchFormContainer.append($clonedForm.show());
    com.tist.util.CrudHelper.initValidator('#batch-form'); // 表單驗證初始化
    $.ajax({
        url: com.tist.BASE_URL + `/admin/advance-funding-plus-review/get-batch/${batchId}`,
        type: 'GET',
        success: function (batch) {
            $.each(batch, function (key, value) {
                if (key === 'batchCode') {
                    $clonedForm.find(`label[id="${key}"]`).text(value);
                } else if (key === 'submitDate' || key === 'advanceDate') {
                    $clonedForm.find(`input[name="${key}"]`).val(convertToROCDate(value));
                } else {
                    $clonedForm.find(`input[name="${key}"]`).val(value);
                }
            });
        }
    })
}

/**
 * 財產資訊-執行儲存
 */
function batchSave() {
    $("#batch-save-button").click(function (event) {
        event.preventDefault(); // 停止submit預設動作
        let $form = $('#batch-form');
        if (!$form.valid()) { // 驗證表單
            return false;
        } else {
            let formData = $form.serialize();
            $.ajax({
                url: com.tist.BASE_URL + '/admin/advance-funding-plus-review/batch-save',
                type: 'POST',
                data: formData,
                success:
                    function (batch) {
                        if (batch) {
                            $('#batch-modal').modal('hide');
                            com.tist.util.AlertDialog.confirm('提示訊息', '儲存成功');
                        }
                    },
                error: function () {
                    $('#batch-modal').modal('hide');
                }
            });
        }
    });
}

// ISO日期轉換成民國
function convertToROCDate(isoDate) {
    if (!isoDate) { // 上年度帶入的活動預設是null
        return '';
    }
    // 將 ISO 格式的日期轉換為 Date 物件
    const date = new Date(isoDate);
    // 計算民國年
    const rocYear = date.getFullYear() - 1911;
    // 取得月份和日期，月份需加 1 (JavaScript 的月份從 0 開始)
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    // 組合成 "民國年/月/日" 格式
    return `${rocYear}/${month}/${day}`;
}

