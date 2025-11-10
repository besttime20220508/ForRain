$(function () {
    initNeedCalBudget();
    calApproveFunding();

    $('.cal-approve-funding').on('input', function () {
        calApproveFunding();
    });
    initRemainMoneyValidation(); // 審核 & 核銷實支/轉正 金額檢核

    // // === 額外處理：一開始不帶金額 ===
    // let $colorMoney = $('input[name="colorMoney"]');
    // let $actuallyPay = $('input[name="actuallyPay"]');
    // let $prepaymentConversion = $('input[name="prepaymentConversion"]');
    //
    // [$colorMoney, $actuallyPay, $prepaymentConversion].forEach($el => {
    //     if ($el.length > 0) {
    //         $el.val('');   // 清空初始值
    //     }
    // });
})

/**
 * 計算總核定經費
 */
function calApproveFunding() {
    let total = 0;
    $('.cal-approve-funding').each(function () {
        total += parseNumber($(this).is('input') ? $(this).val() : $(this).text());
    });
    let formatted = total.toLocaleString();
    $('#total-approve-funding').text(formatted);
}

function parseNumber(str) {
    if (!str) {
        return 0;
    }
    return parseFloat(str.toString().replace(/,/g, '')) || 0;
}


function initNeedCalBudget() {
    $('.need-cal-budget').each(function () {
        let $tr = $(this);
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
    $tr.find('.schedule-box').each(function () {
        let certificateAmount = parseInt($(this).find(".certificateAmount").text().replace(/,/g, "")) || 0;
        let reimburseAmount = parseInt($(this).find(".reimburseAmount").text().replace(/,/g, "")) || 0;
        certificateAmountTotal += certificateAmount;
        reimburseAmountTotal += reimburseAmount;
        calTotal += (certificateAmount - reimburseAmount);
    });
    $tr.find('.certificateAmount-total').text("憑證金額：" + certificateAmountTotal.toLocaleString(undefined));
    $tr.find('.reimburseAmount-total').text("核銷金額：" + reimburseAmountTotal.toLocaleString(undefined));
    $tr.find('.cal-total').text("自籌金額：" + calTotal.toLocaleString(undefined));
}

/**
 * 表單送出統一核心
 * @param projectStatus 送出狀態
 * @param currentTab 首頁Tab訊息
 * @param message 提示訊息
 */
function sendForm(projectStatus, currentTab, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL +
        '/admin/project-plus-reimburse-review/plus-update/' + projectStatus + '/' + currentTab;
    $form.attr('action', url);

    // === 共用金額檢核 ===
    function validateAmounts() {
        let currentAccount = parseNumber($('input[name="currentAccount"]').val());
        let officialBudget = parseNumber($('input[name="officialBudget"]').val());
        let colorMoney = parseNumber($('input[name="colorMoney"]').val());
        let actuallyPay = parseNumber($('input[name="actuallyPay"]').val());
        let prepaymentConversion = parseNumber($('input[name="prepaymentConversion"]').val());
        let totalApproveFunding = parseNumber($('#total-approve-funding').text());

        // 經常門+公務預算+彩金
        let sumBudget = currentAccount + officialBudget + colorMoney;
        // 實支+轉正
        let sumPay = actuallyPay + prepaymentConversion;

        let errors = [];

        // 有填金額才檢核（避免完全沒輸入暫存被卡住）
        if (sumBudget > 0 || sumPay > 0) {
            if (sumBudget !== totalApproveFunding) {
                errors.push("【經常門+公務預算+彩金】必須等於【總核定金額】。");
            }
            if (sumPay !== totalApproveFunding) {
                errors.push("【實支+預撥轉正】必須等於【總核定金額】。");
            }

            // === 不可超過剩餘可分配金額 ===
            function getRemain(labelFor) {
                let text = $(`label[for="${labelFor}"]`).text();
                let match = text.match(/剩餘可分配金額：([\d,]+)/);
                return match ? parseFloat(match[1].replace(/,/g, '')) : 0;
            }

            let remainCurrent = getRemain("currentAccount");
            if (currentAccount > remainCurrent) {
                errors.push(`【經常門】不可超過剩餘可分配金額：${remainCurrent.toLocaleString()}。`);
            }

            let remainOfficial = getRemain("officialBudget");
            if (officialBudget > remainOfficial) {
                errors.push(`【公務預算】不可超過剩餘可分配金額：${remainOfficial.toLocaleString()}。`);
            }

            let remainColor = getRemain("colorMoney");
            if (colorMoney > remainColor) {
                errors.push(`【彩金】不可超過剩餘可分配金額：${remainColor.toLocaleString()}。`);
            }
        }

        if (errors.length > 0) {
            com.tist.util.AlertDialog.confirm("提示訊息", errors.join("<br>"));
            return false;
        }
        return true;
    }

    // === 狀態判斷 ===
    if (projectStatus === 'reviewed-passed' || projectStatus === 'temp' || projectStatus === 'reviewing') {
        if (!validateAmounts()) {
            return; // 檢核失敗就不要送出
        }
    }

    if (projectStatus === 'temp' || projectStatus === 'reviewed-return') {
        $form.find('[required]').each(function () {
            $(this).removeAttr('required');
        });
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

/**
 * 審核 & 核銷實支/轉正
 * 檢核金額不可超過剩餘可分配金額
 */
function initRemainMoneyValidation() {
    function getRemain(labelFor) {
        let text = $(`label[for="${labelFor}"]`).text();
        let match = text.match(/剩餘可分配金額：([\d,]+)/);
        return match ? parseFloat(match[1].replace(/,/g, '')) : 0;
    }

    function bindValidation(inputName, labelFor, labelText) {
        let isAlerting = false; // 避免連續跳窗

        $(`input[name="${inputName}"]`).on('input change blur', function () {
            if (isAlerting) return; // 已經在提示中，直接略過

            let self = this;
            setTimeout(function () {
                let max = getRemain(labelFor);
                let val = parseFloat($(self).val().replace(/,/g, '')) || 0;
                if (val > max) {
                    isAlerting = true;
                    com.tist.util.AlertDialog.confirm(
                        "提示訊息",
                        labelText + "不可超過剩餘可分配金額：" + max.toLocaleString(),
                        function () { // 按確定後清空
                            $(self).val('').trigger('change');
                            isAlerting = false; // 恢復檢查
                        }
                    );
                }
            }, 0);
        });
    }

    // 三個欄位一起綁定
    bindValidation("currentAccount", "currentAccount", "社家署據點-經常門");
    bindValidation("officialBudget", "officialBudget", "公務預算");
    bindValidation("colorMoney", "colorMoney", "彩金");

}