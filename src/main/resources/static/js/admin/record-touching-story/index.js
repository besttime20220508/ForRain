/**
 * 取得申請歷程
 * @param id uuid
 */
function getHistories(id) {
    let $historyModal = $('#historyModal');
    let $historyTbody = $historyModal.find('#history-tbody');
    $historyTbody.empty();
    let url = com.tist.BASE_URL + `/admin/record-touching-story/get-histories/${id}`;
    $.ajax({
        url: url,
        type: "GET",
        success: function (response) {
            let rows = "";
            response.forEach(history => {
                let formattedDate = convertToDate(history.createTime);
                let user = history.createUserId || '';
                rows += `
                <tr>
                    <td>${formattedDate}</td>
                    <td>${user}</td>
                </tr>
                `;
            })
            $historyTbody.html(rows);
            $historyModal.modal('show');
        }
    });

    // 轉換LocalDateTime至指定格式
    function convertToDate(isoDateString) {
        let date = new Date(isoDateString);
        if (isNaN(date.getTime())) {
            return "無效日期"; // 避免錯誤
        }

        let rocYear = date.getFullYear(); // 計算年
        let month = String(date.getMonth() + 1).padStart(2, "0"); // 月份補零
        let day = String(date.getDate()).padStart(2, "0"); // 日期補零
        let hours = String(date.getHours()).padStart(2, "0");
        let minutes = String(date.getMinutes()).padStart(2, "0");
        let seconds = String(date.getSeconds()).padStart(2, "0");

        return `${rocYear}/${month}/${day} ${hours}:${minutes}:${seconds}`;
    }
}