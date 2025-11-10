// 取得申請歷程
function getHistories(projectId, isPlus) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    let url = '';
    if (isPlus) {
        url = '/admin/project-plus-base/get-histories/';
    } else {
        url = '/admin/project-of-time-period/get-histories/';
    }
    $historyTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + url + projectId,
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

function plusProjectCountOverThree() {
    let $addModal = $('#addPlusModal');
    com.tist.util.ModalDialog.confirm("提示訊息", "是否已與業務承辦告知並討論！", function () {
        $addModal.modal('show');
    })
}