$(function () {
    initReimburseViewData();
    initNeedCalBudget();
    initRemainMoneyValidation(); // 審核 & 核銷實支/轉正 金額檢核
});

/**
 * 初始化頁面上方的統計表 - 線上核銷申請
 */
function initReimburseViewData() {
    $('.reimburse-view-data-tbody tr').each(function (index) {
        const $tds = $(this).find('td');
        const totalTds = $tds.length;

        // 若欄位數小於 5，就跳過
        if (totalTds < 5) {
            remainingAmount($tds, totalTds, 0, index);
            return;
        }

        // 計算累計金額
        let sum = 0;
        // 第 3 個到倒數第 3 個 td 加總
        $tds.slice(2, totalTds - 2).each(function () {
            // 申請中跳過
            if ($(this).hasClass('reimburse-funding-applying')) {
                return;
            }
            const text = $(this).text().replace(/,/g, '').trim();
            const num = parseFloat(text) || 0;
            sum += num;
        });

        // 塞入倒數第2個td
        const formattedSum = sum.toLocaleString();
        $tds.eq(totalTds - 2).text(formattedSum);

        remainingAmount($tds, totalTds, sum, index);
    });

    // 計算尚未核銷金額，並塞入倒數第1個td
    function remainingAmount($tds, totalTds, sum, index) {
        const secondText = $tds.eq(1).text().replace(/,/g, '').trim();
        const secondNum = parseFloat(secondText) || 0;
        const diff = secondNum - sum;
        let isFinal = (index === 8 || index === 9); // 實支、轉正不用塞
        $tds.eq(totalTds - 1).text(isFinal ? "" : diff.toLocaleString());
    }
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

    bindValidation("currentAccount", "currentAccount", "經常門");
    bindValidation("officialBudget", "officialBudget", "公務預算");
    bindValidation("colorMoney", "colorMoney", "彩金");
}
