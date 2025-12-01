$(function () {
    calApproveFunding();
    $('.cal-approve-funding').on('input', function () {
        calApproveFunding();
    });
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
    return parseFloat(str.replace(/,/g, '')) || 0;
}

/**
 * 表單送出統一核心
 * @param projectStatus 送出狀態
 * @param currentTab 首頁Tab訊息
 * @param message 提示訊息
 */
function sendForm(projectStatus, currentTab, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/project-reimburse-review/time-period-update/' + projectStatus + '/' + currentTab;
    $form.attr('action', url);

    // === 共用的檢核邏輯 ===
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

        // 判斷有填才做檢核（避免完全沒輸入時卡住暫存）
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
            return; // 有錯誤就不要送出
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