$(function () {
    initNeedCalBudget();
    initButtonAction();
});

/**
 * 加值方案核銷取得申請歷程
 */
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

/**
 * 初始化所有需要計算憑證金額小計的tr
 */
function initNeedCalBudget() {
    $('.need-cal-budget').each(function () {
        let $tr = $(this);
        calCertificateInfo($tr);
        $tr.find('.schedule-box').each(function () {
            setCertificateInfoOnInput($(this), $tr);
        });
    });
}

/**
 * 新增憑證資訊
 * @param button 當前按鈕
 * @param budgetType 申請類型
 * @param certificateInfoPrefixNo 申請類型的no前墜
 */
function addCertificateInfo(button, budgetType, certificateInfoPrefixNo) {
    let $btn = $(button);
    let $tr = $btn.closest('tr');
    let $tbody = $tr.closest('tbody');
    let nowBudgetInput = $tr.find("input[type='hidden']").first()
    let nowBudgetInputName = nowBudgetInput.attr('name');
    let nowBudgetIndex = null; // 當前的項目index
    if (nowBudgetInputName) {
        let match = nowBudgetInputName.match(/\[(\d+)\]/);
        if (match) {
            nowBudgetIndex = parseInt(match[1])
        }
    }
    let $parentTd = $btn.closest("td");
    let $scheduleBoxes = $parentTd.find(".schedule-box");
    let newIndex = $scheduleBoxes.length;
    let maxSuffix = 1; // 用來儲存no最大後墜值
    let maxElement = null; // 儲存擁有最大後墜值的元素
    $tbody.find("input[name$='.no']").each(function () {
        let value = $(this).val(); // 取得 input 的值
        let match = value.match(/^(\d+)-(\d+)$/); // 正則匹配 1-1, 1-2, 1-3 這類型的格式
        if (match) {
            let suffix = parseInt(match[2], 10) + 1; // 取得後墜數字並轉換為整數
            if (suffix > maxSuffix) {
                maxSuffix = suffix;
                maxElement = $(this);
            }
        }
    });

    if (newIndex === 0) {
        // 若沒有 .schedule-box，創建新的
        let $newBox = $(
            `<div class="schedule-box">
                <input type="hidden" name="${budgetType}[${nowBudgetIndex}].certificateInfos[0].id" class="form-control">
                <input type="hidden" name="${budgetType}[${nowBudgetIndex}].certificateInfos[0].no" value="${certificateInfoPrefixNo}-${maxSuffix}" class="form-control">
                <input type="hidden" name="${budgetType}[${nowBudgetIndex}].certificateInfos[0].deleted" class="form-control">
                <button type="button" class="btn btn-danger" onclick="deleteCertificateInfo(this)">
                    <i class="fa-solid fa-delete-right fa-fw ms-1"></i> 刪除
                </button>
                <div class="certificate-div">
                    <label class="required">憑證金額</label>
                    <input type="text" name="${budgetType}[${nowBudgetIndex}].certificateInfos[0].certificateAmount" class="form-control money-field" required>
                </div>
                <div class="certificate-div">
                    <label class="required">核銷金額</label>
                    <input type="text" name="${budgetType}[${nowBudgetIndex}].certificateInfos[0].reimburseAmount" class="form-control money-field" required>
                </div>
            </div>`
        );
        setCertificateInfoOnInput($newBox, $tr);
        $btn.before($newBox);
    } else {
        let $currentLastBox = $scheduleBoxes.last(); // 若已有，複製當前td中的最後一個.schedule-box
        let $newBox = $currentLastBox.clone();
        // 更新 name 屬性中 certificateInfos 的索引值
        $newBox.find("input").each(function () {
            let $input = $(this);
            let name = $input.attr("name");
            if (name) {
                name = name.replace(/certificateInfos\[\d+\]/, `certificateInfos[${newIndex}]`);
                $input.attr("name", name);
            }
        });
        // 清空輸入框值
        $newBox.find("input[name$='.id']").val("");
        $newBox.find("input[name$='.deleted']").val("");
        $newBox.find("input[name$='.certificateAmount']").attr('required', true).val("");
        $newBox.find("input[name$='.reimburseAmount']").attr('required', true).val("");
        // 設置no編號
        $newBox.find("input[name$='.no']").val(certificateInfoPrefixNo + '-' + maxSuffix)
        // 新增到表格內
        $currentLastBox.after($newBox);
        setCertificateInfoOnInput($newBox, $tr);
        $newBox.show(); // 可能前一個是刪除的
    }
    // 並將按鈕移到最後
    $parentTd.append($btn);
    calCertificateInfo($tr);
}

/**
 * 刪除憑證資訊
 * @param button 當前按鈕
 */
function deleteCertificateInfo(button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let $btn = $(button);
        let $tr = $btn.closest('tr');
        let $scheduleBox = $btn.closest('.schedule-box');
        $scheduleBox.find("input[name$='.deleted']").val("true");
        $scheduleBox.find('[required]').each(function () {
            $(this).removeAttr('required'); // 移除所有必填屬性
        });
        $scheduleBox.hide();
        calCertificateInfo($tr);
    });
}

/**
 * 憑證金額小計計算核心
 */
function calCertificateInfo($tr) {
    let certificateAmountTotal = 0; // 憑證金額小計
    let reimburseAmountTotal = 0; // 核銷金額小計
    let calTotal = 0; // 自籌金額小計
    $tr.find('.schedule-box:visible').each(function () {
        let certificateAmount = parseInt($(this).find("[name$='.certificateAmount']").val().replace(/,/g, "")) || 0;
        let reimburseAmount = parseInt($(this).find("[name$='.reimburseAmount']").val().replace(/,/g, "")) || 0;
        certificateAmountTotal += certificateAmount;
        reimburseAmountTotal += reimburseAmount;
        calTotal += (certificateAmount - reimburseAmount);
    });
    $tr.find('.certificateAmount-total').text("憑證金額：" + certificateAmountTotal.toLocaleString(undefined));
    $tr.find('.reimburseAmount-total').text("核銷金額：" + reimburseAmountTotal.toLocaleString(undefined));
    $tr.find('.cal-total').text("自籌金額：" + calTotal.toLocaleString(undefined));
}

/**
 * 設置憑證金額、核銷金額 onInput
 */
function setCertificateInfoOnInput($newBox, $tr) {
    $newBox.on(
        "input",
        "input[name$='.certificateAmount'], input[name$='.reimburseAmount']",
        function () {
            calCertificateInfo($tr);
        });
}

/**
 * 驗證各類型預算總和與【尚未核銷金額】
 * @param fieldName 要驗證的名稱，與class相對映，不能錯誤
 */
function totalMoneyValid(fieldName) {
    switch (fieldName) {
        case "pluses":
            return normalMoneyValidCore(fieldName, 'tbody', "經費執行情形");
    }
}

/**
 * 限制邏輯核心
 */
function normalMoneyValidCore(fieldName, elementType, message) {
    // 限制上限
    let limit = parseFloat($(`#${fieldName}-limit`).text().replace(/,/g, '').trim()) || 0;
    let $tbody = $(`.${fieldName}-${elementType}`);
    let $boxes = $tbody.find('.schedule-box').filter(':visible');
    let sum = 0;
    $boxes.each(function () {
        let currentMoney = parseFloat($(this).find('input[name$=".reimburseAmount"]').val().replace(/,/g, '').trim()) || 0;
        sum += currentMoney;
    });
    if (sum > limit) {
        let diffSum = sum - limit;
        return `${message}：【尚未核銷金額】為${limit.toLocaleString()}元，您填寫的金額為${sum.toLocaleString()}元，您超出${diffSum.toLocaleString()}元`;
    } else {
        return '';
    }
}

/**
 * 申請、暫存按鈕送出邏輯
 */
function initButtonAction() {
    let projectId = $('#projectId').val();
    let projectPlusId = $('#projectPlusId').val();
    let reportId = $('#report').val();

    // 防呆如果超過預算上限邏輯
    function validateMessage() {
        // 儲存驗證失敗訊息
        let errorMessages = [];

        const fieldNames = [
            'pluses',
        ];

        // 各個費用的總核銷+申請經費驗證
        fieldNames.forEach(name => {
            const msg = totalMoneyValid(name);
            if (msg) errorMessages.push(msg);
        });

        // 移除空字串
        errorMessages = errorMessages.filter(msg => msg !== '');
        return errorMessages;
    }

    // 暫存
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + `/admin/project-of-time-period-approve/temp-plus-update/${projectPlusId}/${projectId}`;
        $form.find('[required]').each(function () {
            $(this).removeAttr('required'); // 暫存移除所有必填屬性
        });
        $form.attr('action', url);
        let errorMessages = validateMessage();
        if (errorMessages.length > 0) {
            com.tist.util.ModalDialog.confirm("提示訊息", "以下經費超過上限，請確認是否繼續執行暫存？<br><br>" + errorMessages.join("<br>"), function () {
                $form.submit();
            });
        } else {
            $form.submit();
        }
    });

    // 送出申請
    $('#update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + `/admin/project-of-time-period-approve/plus-update/${projectId}`;
        $form.attr('action', url);
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            let errorMessages = validateMessage();
            if (errorMessages.length > 0) {
                com.tist.util.AlertDialog.confirm("提示訊息", "以下經費超過上限，請調整後再送出申請！<br><br>" + errorMessages.join("<br>"));
            } else if (!reportId && reportId === '') {
                com.tist.util.AlertDialog.confirm("提示訊息", "請先填寫「成果報告書」！");
            } else {
                $form.submit();
            }
        });
    });
}