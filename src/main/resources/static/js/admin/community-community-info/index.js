// 切換狀態並查詢
function changeStatus(status, currentTab) {
    let form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/community-community-info/index';
    let $status = $('[name="conditions[status]"]');
    form.attr('action', url + "/" + currentTab);
    $status.val(status);
    form.submit();
}

function changeType() {
    let form = $('#form1');
    form.submit();
}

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
    if (type === 'touching-story') {
        url = com.tist.BASE_URL + `/admin/community-community-info/get-touching-story-histories/${id}`;
    } else {
        url = com.tist.BASE_URL + `/admin/community-community-info/get-achievement-histories/${id}`;
    }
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

// 新增一筆服務村里
let addServiceTownAndVillage = function (id) {
    $.ajax({
        url: com.tist.BASE_URL + '/admin/community-community-info/service-town-and-village-save/' + id,
        type: 'GET',
        dataType: 'text',
        success: function (response) {
            let newId = response;
            let lastRow = $("#stv-table tbody tr:last-child");
            let _lastRow = lastRow.find("select[name*='serviceTownAndVillages']");
            let lastIndex = _lastRow.attr("name") ? _lastRow.attr("name").match(/\d+/) : [0];
            let newIndex = parseInt(lastIndex[0]) + 1;
            let newRow = lastRow.clone(true);
            let deleteButtonHtml = '' +
                '<button type="button" class="btn btn-danger" onclick="deleteServiceTownAndVillage(this)">' +
                '<i class="fa-solid fa-delete-right fa-fw ms-1"></i>刪除' +
                '</button>';
            // 更新 input 和 select 元素
            newRow.find('input, select').each(function () {
                let $this = $(this);
                let name = $this.attr('name');
                let id = $this.attr('id');
                if (name) {
                    $this.attr("name", name.replace(/\d+/, newIndex));
                }
                if (id) {
                    $this.attr("id", id.replace(/\d+/, newIndex));
                }
                if ($this.is('input')) {
                    // 如果是 input，處理其值
                    let name = $this.attr('name');
                    if (name && name.includes(".id")) {
                        $this.val(newId);  // 設置 id 欄位的值
                    } else {
                        $this.val("");  // 清空其他欄位的值
                    }
                    // 假設某些 input 元素需要設定 deleted=false
                    if (name && name.includes("deleted")) {
                        $this.val("false");  // 設定 deleted 欄位為 false
                    }
                } else {
                    // 清空 select 欄位的值
                    $this.val("");
                    $this.prop("required", true); // 上一筆如果是刪除，需要恢復必填
                }
            });
            // 第一列沒有刪除要加上按鈕
            if (parseInt(lastIndex[0]) === 0) {
                newRow.find('td:last-child').html(deleteButtonHtml);
            }
            // 將新行插入表格
            newRow.show(); // 上一筆如果是刪除，需要恢復顯示
            $("#stv-table").append(newRow);
        }
    });
}

// 刪除一筆服務村里
let deleteServiceTownAndVillage = function (button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        row.find("input[name*='.deleted']").val('true');
        row.find("select").each(function () {
            $(this).prop("required", false);
        });
        row.hide();
    });
}

// 新增一筆主打特色
let addMainFeatures = function () {
    index = index + 1;
    var tdHtml = `
        <td>
            <input type="text" id="communityFeature.mainFeatures${index}" name="communityFeature.mainFeatures[${index}]" value="" class="form-control ">
        </td>
        <td>
            <button type="button" class="btn btn-danger" onclick="deleteMainFeatures(this)">
                <i class="fa-solid fa-delete-right fa-fw ms-1"></i>刪除
            </button>
        </td>`;
    var newTR = $(`<tr id="table_${index}">`);
    newTR.html(tdHtml);
    $('#stv-table').append(newTR);
}

// 刪除一筆主打特色
let deleteMainFeatures = function (button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        row.remove();
        index = index - 1;
    });
}