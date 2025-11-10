// 線上核銷紀錄取得申請歷程
function getOnlineHistories(id) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    $historyTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + '/admin/project-of-time-period-approve/get-online-histories/' + id,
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
}

// 延緩失能線上核銷紀錄取得申請歷程
function getDisabilityHistories(id) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    $historyTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + '/admin/project-of-time-period-approve/get-disability-histories/' + id,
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
}

// 加值方案核銷取得申請歷程
function getPlusHistories(id) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    $historyTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + '/admin/project-of-time-period-approve/get-plus-histories/' + id,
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
}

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

// 刪除時刷新頁面
function deleteByUrl(url) {
    com.tist.util.ModalDialog.confirm("提醒", "確定要刪除嗎？", function () {
        $.ajax({
            url: com.tist.BASE_URL + url,
            type: "GET",   // 因為 Controller 用 @GetMapping
            success: function (res) {
                if (res === true) {
                    com.tist.util.AlertDialog.confirm("提示訊息", "刪除成功！", function () {
                        window.location.reload();
                    });
                } else {
                    com.tist.util.AlertDialog.confirm("提示訊息", "刪除失敗！");
                }
            },
            error: function (xhr) {
                com.tist.util.AlertDialog.confirm("提示訊息", "刪除失敗：" + (xhr.responseText || xhr.status));
            }
        });
    });
}





