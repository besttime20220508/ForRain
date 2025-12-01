$(function () {
    initNeedCalBudget();
    propertyInventorySave();
    initButtonAction();
});

/**
 * 刪除設備
 * @param button 當前按鈕
 */
function deleteEquipment(button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let $btn = $(button);
        let $deletedInput = $btn.next('input');
        let $tr = $btn.closest('tr');
        $deletedInput.val("true");
        $tr.find('[required]').each(function () {
            $(this).removeAttr('required'); // 移除所有必填屬性
        });
        $tr.hide();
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
 * 新增財產資訊
 */
function copyPropertyInventoryFromToModal() {
    let $modal = $('#property-inventory-modal');
    initPropertyInventoryModal($modal);
    $modal.modal({
        backdrop: 'static' // 不允許點旁邊進行關閉
    }).modal('show');
}

/**
 * 點擊新增財產資訊後，初始化模板
 */
function initPropertyInventoryModal($modal) {
    let propertyInventoryFormContainer = $modal.find('#property-inventory-form-container');
    propertyInventoryFormContainer.empty(); // 先清空
    let $formTemplate = $('#property-inventory-form-template');
    let $clonedForm = $formTemplate.clone(true);
    initializeDatepickerTW($clonedForm.find('input.datepickerTW').removeClass('hasDatepicker')); // 日期欄位
    propertyInventoryFormContainer.append($clonedForm.show());
    com.tist.util.CrudHelper.initValidator('#property-inventory-form'); // 表單驗證初始化

    // 動態載入後再綁定必填切換
    [
        ['isBought', 'buyDate'],
        ['isScrapped', 'agreeScrapDate']
    ].forEach(([formName, toName]) => initToggleRequired(formName, toName));
}

/**
 * Radio Button 切換時，日期欄位是否必填
 */
function initToggleRequired(formName, toName) {
    const $radioButton = $(`input[name="${formName}"]`);
    const $dateInput = $(`input[name="${toName}"]`);
    const $dateLabel = $(`label[for="${toName}"]`);

    function toggleRequired() {
        const selectedValue = $radioButton.filter(':checked').val();
        if (selectedValue === 'true') {
            $dateInput.attr('required', true);
            $dateLabel.addClass('required');
        } else {
            $dateInput.val('');
            $dateInput.attr('required', false);
            $dateLabel.removeClass('required');
        }
    }

    toggleRequired(); // 初始化一次
    $radioButton.on('change', toggleRequired);
}

/**
 * 財產資訊-執行儲存
 */
function propertyInventorySave() {
    $("#property-inventory-save-button").click(function (event) {
        event.preventDefault(); // 停止submit預設動作
        let $form = $('#property-inventory-form');
        if (!$form.valid()) { // 驗證表單
            return false;
        } else {
            let formData = $form.serialize();
            $.ajax({
                url: com.tist.BASE_URL + '/admin/project-of-learning-approve/property-inventory-save',
                type: 'POST',
                data: formData,
                success:
                    function (propertyInventory) {
                        if (propertyInventory) {
                            $('#property-inventory-modal').modal('hide');
                            com.tist.util.AlertDialog.confirm('提示訊息', '儲存成功');
                        }
                    },
                error: function () {
                    $('#activity-modal').modal('hide');
                }
            });
        }
    });
}

/**
 * 選擇財產
 */
function choicePropertyInventory(btn, stationId, yyy) {
    let $modal = $('#propertyModal');
    let $tbody = $modal.find('#property-tbody');
    let $currentBtn = $(btn);
    let propertyId = $currentBtn.next('input').val() || "0"; // 按鈕旁的隱藏財產id，沒有預設"0"
    let $checkBtn = $modal.find('.check-property');
    let equipmentId = $currentBtn.closest('tr').data('id');
    $tbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-of-learning-approve/choice-property-inventory/" + stationId + "/" + yyy + "/" + propertyId,
        type: "GET",
        success: function (response) {
            if (response && response.length > 0) {
                let rows = "";
                response.forEach(property => {
                    rows += `
                    <tr>
                        <td>
                    `;
                    if (property.isChoice) {
                        rows += '已選擇';
                    } else if (property.isChoice === null) {
                        rows += `<input type="radio" name="propertyId" class="form-check-input" value="${property.id}" checked>`;
                    } else {
                        rows += `<input type="radio" name="propertyId" class="form-check-input" value="${property.id}">`;
                    }
                    rows += `
                        </td>
                        <td>${property.propertyNo}</td>
                        <td>${property.propertyName}</td>
                    </tr>
                    `;
                });
                $tbody.html(rows);
                $checkBtn.off('click').on('click', function () {
                    checkPropertyInventory(equipmentId, $currentBtn);
                });
                $modal.modal('show');
            } else {
                com.tist.util.AlertDialog.confirm('提示訊息', '目前無任何財產可帶出，請新增財產清冊');
            }
        }
    })
}

/**
 * 勾選財產後，點擊確定
 */
function checkPropertyInventory(equipmentId, $currentBtn) {
    let $modal = $('#propertyModal');
    let selectedId = $modal.find("input[name='propertyId']:checked").val();
    if (selectedId) {
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-learning-approve/check-property-inventory",
            type: "POST",
            data: {
                selectedId: selectedId,
                equipmentId: equipmentId
            },
            traditional: true,
            success: function (response) {
                if (response) {
                    $currentBtn.next('input').val(selectedId);
                    $modal.modal('hide');
                    com.tist.util.AlertDialog.confirm("提示訊息", "設定財產成功");
                } else {
                    com.tist.util.AlertDialog.confirm("提示訊息", "設定財產失敗");
                }
            }
        });
    } else {
        com.tist.util.AlertDialog.confirm('提示訊息', '請選擇一個財產');
    }
}

/**
 * 驗證各類型預算總和與【尚未核銷金額】
 * @param fieldName 要驗證的名稱，與class相對映，不能錯誤
 */
function totalMoneyValid(fieldName) {
    switch (fieldName) {
        case "equipments":
            return normalMoneyValidCore(fieldName, 'tbody', "設施設備費");
        case "businesses":
            return normalMoneyValidCore(fieldName, 'tbody', "業務費");
        case "food-businesses":
            return normalMoneyValidCore(fieldName, 'tr', "業務費 - 食材費");
        case "volunteer-businesses":
            return normalMoneyValidCore(fieldName, 'tr', "業務費 - 志工費");
    }
}

/**
 * 除業務費之外的限制邏輯核心
 */
function normalMoneyValidCore(fieldName, elementType, message) {
    // 限制上限
    let limit = parseFloat($(`#${fieldName}-limit`).text().replace(/,/g, '').trim()) || 0;
    let $tbody_OR_$tr = $(`.${fieldName}-${elementType}`);
    let $boxes = $tbody_OR_$tr.find('.schedule-box').filter(':visible');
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

    // 防呆如果超過預算上限邏輯
    function validateMessage() {
        // 儲存驗證失敗訊息
        let errorMessages = [];

        const fieldNames = [
            'equipments',
            'businesses',
            'food-businesses',
            'volunteer-businesses',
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

    // 暫存並且重新設置設備
    $('#temp-update-and-reset-equipments-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-learning-approve/temp-and-reset-online-update/' + projectId;
        $form.find('[required]').each(function () {
            $(this).removeAttr('required'); // 暫存移除所有必填屬性
        });
        $form.attr('action', url);
        com.tist.util.ModalDialog.confirm("提示訊息", "確定是否進行暫存並重新載入全部設備費？", function () {
            $form.submit();
        });
    });

    // 暫存
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-learning-approve/temp-online-update/' + projectId;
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
        let url = com.tist.BASE_URL + '/admin/project-of-learning-approve/online-update/' + projectId;
        $form.attr('action', url);
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            let errorMessages = validateMessage();
            if (errorMessages.length > 0) {
                com.tist.util.AlertDialog.confirm("提示訊息", "以下經費超過上限，請調整後再送出申請！<br><br>" + errorMessages.join("<br>"));
            } else {
                $form.submit();
            }
        });
    });
}