$(function () {
    initNeedCalBudget();
    propertyInventorySave();
    initMonthlyTable();
    checkMonthlyAndShowNormalBusiness();
    initButtonAction();
    initNormalBusinessApplyFundingValid();
});

/**
 * 線上核銷紀錄取得申請歷程
 */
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
                url: com.tist.BASE_URL + '/admin/project-of-time-period-approve/property-inventory-save',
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
        url: com.tist.BASE_URL + "/admin/project-of-time-period-approve/choice-property-inventory/" + stationId + "/" + yyy + "/" + propertyId,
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
            url: com.tist.BASE_URL + "/admin/project-of-time-period-approve/check-property-inventory",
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
 * 首次渲染畫面初始化該顯示的月份
 */
function initMonthlyTable() {
    $('.monthly-tbody tr').hide();
    $('input[name="monthTypes"]:checked').each(function () {
        let month = $(this).val();
        let $currentTr = $(`.monthly-tbody tr[data-month="${month}"]`);
        $currentTr.find('input[name$=".applyFunding"]').attr('required', true);
        calNormalBusiness($currentTr);
        $currentTr.show();
    });
}

/**
 * 勾選核銷月份，動態更新一般業務費人次及顯示月份
 */
function checkMonthlyAndShowNormalBusiness() {
    $('input[name="monthTypes"]').on('change', function () {
        let month = $(this).val();
        let projectId = $('input[id="projectId"]').val();
        let $currentTr = $(`.monthly-tbody tr[data-month="${month}"]`);
        let currentTrId = $currentTr.attr('data-id');
        if ($(this).prop('checked')) {
            $.ajax({
                url: com.tist.BASE_URL + `/admin/project-of-time-period-approve/update-normal-business/${projectId}/${month}/${currentTrId}`,
                method: 'GET',
                success: function (response) {
                    let activityPeopleNumber = response.activityPeopleNumber || 0;
                    let lunchPeopleNumber = response.lunchPeopleNumber || 0;
                    $currentTr.find('td').eq(1).text(activityPeopleNumber);
                    $currentTr.find('td').eq(2).text(lunchPeopleNumber);
                    $currentTr.find("input[name$='.activityPeopleNumber']").val(activityPeopleNumber);
                    $currentTr.find("input[name$='.lunchPeopleNumber']").val(lunchPeopleNumber);
                    $currentTr.find("input[name$='.applyFunding']").attr('required', true);
                    calNormalBusiness($currentTr);
                    $currentTr.show();
                }
            });
        } else {
            $currentTr.hide();
            $currentTr.find('td').eq(1).text('');
            $currentTr.find('td').eq(2).text('');
            $currentTr.find("input[name$='.activityPeopleNumber']").val('');
            $currentTr.find("input[name$='.lunchPeopleNumber']").val('');
            $currentTr.find("input[name$='.applyFunding']").val('').attr('required', false);
        }
    });
}

/**
 * 計算顯示的一般業務費，平均人次、申請人次
 */
function calNormalBusiness($currentTr) {
    // 1. 取得活動與午餐人數
    let activity = parseInt($currentTr.find('td').eq(1).text().replace(/,/g, '')) || 0;
    let lunch = parseInt($currentTr.find('td').eq(2).text().replace(/,/g, '')) || 0;

    // 2. 計算平均人數
    let average = Math.round((activity + lunch) / 2);

    // 3. 計算補助金額（平均人數 * 40）
    let funding = average * 40;

    // 4. 格式化為千分位字串
    let averageFormatted = average.toLocaleString();
    let fundingFormatted = funding.toLocaleString();

    // 5. 寫入第 4 與第 5 個 <td>
    $currentTr.find('td').eq(3).text(averageFormatted); // 第 4 個 td = 平均人次
    $currentTr.find('td').eq(4).text(fundingFormatted); // 第 5 個 td = 平均人次*40
}

/**
 * 選取課程
 */
function getActivities(id, projectId) {
    let $activityModal = $('#activityModal');
    let $activityTbody = $activityModal.find('#activity-tbody');
    $activityTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + `/admin/project-of-time-period-approve/get-activities/${id}/${projectId}`,
        type: "GET",
        success: function (response) {
            if (response && response.length > 0) {
                let rows = "";
                response.forEach(activity => {
                    rows += `
                    <tr>
                        <td>
                    `;
                    if (activity.isChoice) {
                        rows += '已選擇';
                    } else {
                        rows += `<input type="checkbox" class="form-check-input activity-checkbox" value="${activity.id}">`;
                    }
                    rows += `
                        </td>
                        <td>${activity.serialNum}</td>
                        <td>${activity.name}</td>
                        <td>${convertToROCDate(activity.startDate)} ~ ${convertToROCDate(activity.endDate)}</td>
                    </tr>
                    `;
                });
                $activityTbody.html(rows);
                $activityModal.modal('show');
            } else {
                com.tist.util.AlertDialog.confirm('提示訊息', '目前無任何活動可新增')
            }
        }
    });
}

/**
 * 勾選課程後，點擊確定
 */
function checkActivities(id) {
    let $activityModal = $('#activityModal');
    let $activityTbody = $('#activity-table-tbody');
    let currentIndex = $activityTbody.find('tr').length || 0;
    let selectedIds = [];
    $('.activity-checkbox:checked').each(function () {
        selectedIds.push($(this).val());
    });
    if (selectedIds.length > 0) {
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-time-period-approve/check-activities",
            type: "POST",
            data: {
                selectedIds: selectedIds,
                id: id
            },
            traditional: true,
            success: function (response) {
                if (response) {
                    let rows = "";
                    response.forEach(lecturer => {
                        rows += `
                        <tr class="need-cal-budget">
                            <input type="hidden" name="lecturers[${currentIndex}].id" value="${lecturer.id}">
                            <input type="hidden" name="lecturers[${currentIndex}].name" value="${lecturer.name}">
                            <input type="hidden" name="lecturers[${currentIndex}].approveFunding" value="${lecturer.approveFunding ?? ''}">
                            <input type="hidden" name="lecturers[${currentIndex}].projectBudget" value="${lecturer.projectBudget ?? ''}">
                            <td>${lecturer.name}</td>
                            <td>
                                <button type="button" class="btn btn-info"
                                        onclick="addCertificateInfo(this, 'lecturers', '3')">
                                    <i class="fa-solid fa-add fa-fw ms-1"></i>
                                    新增一筆
                                </button>
                            </td>
                            <td>
                                <div>
                                    <p class="certificateAmount-total" style="margin: 0 !important;"></p>
                                    <p class="reimburseAmount-total" style="margin: 0 !important;"></p>
                                    <p class="cal-total" style="margin: 0 !important;"></p>
                                </div>
                            </td>
                            <td><input type="text" name="lecturers[${currentIndex}].note" value="" class="form-control"></td>
                        </tr>
                    `;
                        currentIndex++; // 如果依次多筆，需要遞增
                    });
                    $activityTbody.append(rows);
                    $activityModal.modal('hide');
                }
            }
        });
    } else {
        $activityModal.modal('hide');
    }
}

/**
 * 新增人事資料
 * @param button 當前按鈕
 */
function addpersonnelInfo(button) {
    let $btn = $(button);
    let $tr = $btn.closest('tr');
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
    let $personnelBoxes = $parentTd.find(".personnel-box");
    let newIndex = $personnelBoxes.length;

    if (newIndex === 0) {
        // 若沒有 .schedule-box，創建新的
        let $newBox = $(
            `<div class="personnel-box">
                <input type="hidden" name="personnels[${nowBudgetIndex}].personnelInfos[0].id" class="form-control">
                <input type="hidden" name="personnels[${nowBudgetIndex}].personnelInfos[0].deleted" class="form-control">
                <button type="button" class="btn btn-danger" onclick="deletePersonnelInfo(this)">
                    <i class="fa-solid fa-delete-right fa-fw ms-1"></i> 刪除
                </button>
                <div class="certificate-div">
                    <label class="required">姓名</label>
                    <input type="text" name="personnels[${nowBudgetIndex}].personnelInfos[0].name" class="form-control" required>
                </div>
                <div class="certificate-div">
                    <label class="required">身分證字號</label>
                    <input type="text" name="personnels[${nowBudgetIndex}].personnelInfos[0].personalId" class="form-control" required>
                </div>
                <div class="certificate-div">
                    <label class="required">通訊地址</label>
                    <input type="text" name="personnels[${nowBudgetIndex}].personnelInfos[0].conAddress" class="form-control" required>
                </div>
                <div class="certificate-div">
                    <label class="required">薪資</label>
                    <input type="text" name="personnels[${nowBudgetIndex}].personnelInfos[0].salary" class="form-control" required>
                </div>
                <input type="checkbox" name="personnels[${nowBudgetIndex}].personnelInfos[0].haveProofOfTraining" 
                class="form-check-input" value="true">
                <label>檢附受訓或資格證明</label>
            </div>`
        );
        $btn.before($newBox);
    } else {
        let $currentLastBox = $personnelBoxes.last(); // 若已有，複製當前td中的最後一個.schedule-box
        let $newBox = $currentLastBox.clone();
        // 更新 name 屬性中 personnelInfos 的索引值
        $newBox.find("input").each(function () {
            let $input = $(this);
            let name = $input.attr("name");
            if (name) {
                name = name.replace(/personnelInfos\[\d+\]/, `personnelInfos[${newIndex}]`);
                $input.attr("name", name);
            }
        });
        // 清空輸入框值
        $newBox.find("input[name$='.id']").val("");
        $newBox.find("input[name$='.deleted']").val("");
        $newBox.find("input[name$='.name']").attr('required', true).val("");
        $newBox.find("input[name$='.personalId']").attr('required', true).val("");
        $newBox.find("input[name$='.conAddress']").attr('required', true).val("");
        $newBox.find("input[name$='.salary']").attr('required', true).val("");
        $newBox.find("input[name$='.haveProofOfTraining']").prop("checked", false);
        // 新增到表格內
        $currentLastBox.after($newBox);
        $newBox.show(); // 可能前一個是刪除的
    }
    // 並將按鈕移到最後
    $parentTd.append($btn);
}

/**
 * 刪除人事資料
 * @param button 當前按鈕
 */
function deletePersonnelInfo(button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let $btn = $(button);
        let $tr = $btn.closest('tr');
        let $personnelBox = $btn.closest('.personnel-box');
        $personnelBox.find("input[name$='.deleted']").val("true");
        $personnelBox.find('[required]').each(function () {
            $(this).removeAttr('required'); // 移除所有必填屬性
        });
        $personnelBox.hide();
    });
}

/**
 * 新增房東資訊
 */
function addLandlordInfo() {
    let $tbody = $('#landlordInfo-table-tbody');
    let currentIndex = $tbody.find('tr').length || 0;
    let rows =
        `
            <tr>
                <input type="hidden" name="landlordInfos[${currentIndex}].id" value="">
                <input type="hidden" name="landlordInfos[${currentIndex}].deleted" value="false">
                <td>
                    <button type="button" class="btn btn-danger" onclick="deleteLandlordInfo(this)">
                        <i class="fa-solid fa-delete-right fa-fw ms-1"></i> 刪除
                    </button>
                </td>
                <td><input type="text" name="landlordInfos[${currentIndex}].name" value="" class="form-control" required></td>
                <td><input type="text" name="landlordInfos[${currentIndex}].personalId" value="" class="form-control" required></td>
                <td><input type="text" name="landlordInfos[${currentIndex}].conAddress" value="" class="form-control" required></td>
                <td><input type="text" name="landlordInfos[${currentIndex}].rent" value="" class="form-control" required></td>
            </tr>
        `;
    $tbody.append(rows);
}

function deleteLandlordInfo(button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let $btn = $(button);
        let $tr = $btn.closest('tr');
        $tr.find("input[name$='.deleted']").val("true");
        $tr.find('[required]').each(function () {
            $(this).removeAttr('required'); // 移除所有必填屬性
        });
        $tr.hide();
    });
}

/**
 * ISO日期轉換成民國
 */
function convertToROCDate(isoDate) {
    if (!isoDate) {
        return '';
    }
    const date = new Date(isoDate);
    const rocYear = date.getFullYear() - 1911;
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    return `${rocYear}/${month}/${day}`;
}

/**
 * 千分位格式化的輔助函數
 */
function formatMoney(value) {
    return value.replace(/,/g, '');
}

/**
 * 一般業務費申請經費驗證邏輯
 */
function normalBusinessValid($tr) {
    let isCityOwnedPlace = $('input[name="isCityOwnedPlace"]').val();
    // 是否為市有房地，是的話就不判斷金額上限
    if (isCityOwnedPlace && isCityOwnedPlace === 'true') {
        return true;
    }
    let value = $tr.find('input[name$=".applyFunding"]').val();
    if ($tr.is(":visible")) {
        // 獲取當前行的第5、6、7個<td>的值
        let td5Value = $tr.find('td').eq(4).text().replace(/,/g, '');
        let td6Value = $tr.find('td').eq(5).text().replace(/,/g, '');
        let inputValue = formatMoney(value);

        td5Value = parseFloat(td5Value);
        td6Value = parseFloat(td6Value);
        inputValue = parseFloat(inputValue);

        // 第一種情況：如果第5個 td 小於第6個 td
        if (td5Value < td6Value) {
            if (inputValue > td5Value) {
                return false; // 不允許大於第5個 td 的數值
            }
        }
        // 第二種情況：如果第5個 td 大於第6個 td
        else if (td5Value >= td6Value) {
            if (inputValue > td6Value) {
                return false; // 不允許大於第6個 td 的數值
            }
        }
        return true;
    } else {
        return true;
    }
}

/**
 * 一般業務費申請經費驗證訊息顯示
 */
function initNormalBusinessApplyFundingValid() {
    $('.normalBusiness-applyFunding-valid').on('input blur', function () {
        let $tr = $(this).closest('tr');
        let $errorMessage = $(this).siblings('.error-message');
        let valid = normalBusinessValid($tr);
        if (!valid) {
            $errorMessage.show();
        } else {
            $errorMessage.hide();
        }
    });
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
            return businessMoneyValidCore(fieldName, "業務費");
        case "personnels":
            return normalMoneyValidCore(fieldName, 'tbody', "人事費");
        case "full-personnels":
            return normalMoneyValidCore(fieldName, 'tr', "人事費 - 專職");
        case "part-personnels":
            return normalMoneyValidCore(fieldName, 'tr', "人事費 - 兼職");
        case "houseRents":
            return normalMoneyValidCore(fieldName, 'tbody', "房屋租金");
        case "employers":
            return normalMoneyValidCore(fieldName, 'tbody', "雇主應負擔保費");
    }
}

/**
 * 除業務費之外的限制邏輯核心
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
 * 業務費限制邏輯核心
 */
function businessMoneyValidCore(fieldName, message) {
    const parseMoney = (val) => parseFloat(val.replace(/,/g, '').trim()) || 0;

    const limit = parseMoney($(`#${fieldName}-limit`).text());
    const $visibleTrs = $('.monthly-tbody tr:visible');
    const $businessBoxes = $(`.${fieldName}-tbody .schedule-box:visible`);
    const $lecturerBoxes = $(`.lecturers-${fieldName}-tbody .schedule-box:visible`);

    let sum = 0;
    // 統計每個 tr 裡面的 .applyFunding 值
    $visibleTrs.each(function () {
        const val = $(this).find('input[name$=".applyFunding"]').val() || '';
        sum += parseMoney(val);
    });
    // 統計兩種 tbody 的 .reimburseAmount 值
    const calcReimburse = ($boxes) => {
        $boxes.each(function () {
            const val = $(this).find('input[name$=".reimburseAmount"]').val() || '';
            sum += parseMoney(val);
        });
    };

    calcReimburse($businessBoxes);
    calcReimburse($lecturerBoxes);

    if (sum > limit) {
        const diff = sum - limit;
        return `${message}：【尚未核銷金額】為${limit.toLocaleString()}元，您填寫的金額為${sum.toLocaleString()}元，超出${diff.toLocaleString()}元`;
    }
    return '';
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

        // 一般業務費各個月份的驗證
        $('.monthly-tbody tr').each(function () {
            let $tr = $(this);
            if (!normalBusinessValid($tr)) {
                let month = $tr.attr('data-month');
                errorMessages.push("【" + month + "】" + "一般業務費，申請經費超過上限");
            }
        });

        const fieldNames = [
            'equipments',
            'businesses',
            'personnels',
            'full-personnels',
            'part-personnels',
            'houseRents',
            'employers'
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
        let url = com.tist.BASE_URL + '/admin/project-of-time-period-approve/temp-and-reset-online-update/' + projectId;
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
        let url = com.tist.BASE_URL + '/admin/project-of-time-period-approve/temp-online-update/' + projectId;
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

    // 送出申請（先檢查必填資料，再走原流程）
    $('#update-button').click(function (event) {
        event.preventDefault(); // 阻止預設送出

        let $form = $('#form1');
        let yyy = $("input[name='yyy']").val();
        let stationId = $("input[name='station']").val();
        let url = com.tist.BASE_URL + '/admin/project-of-time-period-approve/online-update/' + projectId;

        // 收集勾選的月份
        let months = $("input[name='monthTypes']:checked").map(function () {
            return $(this).val();
        }).get();

        // 呼叫後端檢查必填項目
        $.ajax({
            url: com.tist.BASE_URL + '/admin/project-of-time-period-approve/validate-missing/' + projectId,
            type: "GET",
            traditional: true,
            data: {
                yyy: yyy,
                stationId: stationId,
                months: months
            },
            success: function (res) {
                if (!res.valid) {
                    let msg = "送出失敗，請先補齊以下月份資料：<br>";
                    $.each(res.missingMap, function (month, items) {
                        msg += month + " 月：缺少 " + items.join("、") + "<br>";
                    });

                    hideLoading(); // 手動關閉遮罩，避免卡圈圈
                    com.tist.util.AlertDialog.confirm("提示訊息", msg);
                    return;
                }

                // 驗證通過 → 繼續送出申請
                $form.attr('action', url);
                com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
                    let errorMessages = validateMessage();
                    if (errorMessages.length > 0) {
                        hideLoading(); // 若超過上限也關閉遮罩
                        com.tist.util.AlertDialog.confirm(
                            "提示訊息",
                            "以下經費超過上限，請調整後再送出申請！<br><br>" + errorMessages.join("<br>")
                        );
                    } else {
                        $form.get(0).submit();
                    }
                });
            },
            error: function () {
                hideLoading(); // 後端錯誤時關閉遮罩
                com.tist.util.AlertDialog.confirm("提示訊息", "檢查時發生錯誤，請稍後再試");
            }
        });
    });

}