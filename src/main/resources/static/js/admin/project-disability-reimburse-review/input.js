$(function () {

    calApproveFunding();
    initNeedCalBudget();
    initRecordViewData();

    $('.cal-approve-funding').on('input', function () {
        calApproveFunding();
    });
})

$(window).on('load', function () {
    calApproveFunding(); // 保證第一次載入時也跑
});

/**
 * 初始化頁面上方的統計表 - 預防及延緩失能
 */
function initRecordViewData() {
    $('.record-view-data-tbody tr').each(function (index) {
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
            if ($(this).hasClass('record-funding-applying')) {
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
        const firstText = $tds.eq(0).text().trim();
        const secondText = $tds.eq(1).text().replace(/,/g, '').trim();
        const secondNum = parseFloat(secondText) || 0;
        const diff = secondNum - sum;
        let isFinal = (index === 5 || firstText === '指導員' || firstText === '協助員' || firstText === '其他費用'); // 不用塞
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
 * 計算總核定經費
 */
function calApproveFunding() {
    let total = 0;
    $('.cal-approve-funding').each(function () {
        total += parseNumber($(this).is('input') ? $(this).val() : $(this).text());
    });
    let formatted = total.toLocaleString();
    $('#total-approve-funding').text(formatted);

    // 讓 currentAccount、actuallyPay 欄位自動同步顯示（有逗號）
    $('#currentAccountDisplay').val(formatted);
    $('#actuallyPayDisplay').val(formatted);

    // 隱藏欄位（純數字，送後端）
    $('input[name="currentAccount"]').val(total);
    $('input[name="actuallyPay"]').val(total);
}

function parseNumber(str) {
    if (!str) {
        return 0;
    }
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
    let url = com.tist.BASE_URL + '/admin/project-disability-reimburse-review/disability-update/' + projectStatus + '/' + currentTab;
    $form.attr('action', url);

    // === 共用金額檢核 ===
    function validateAmounts() {
        let currentAccount = parseNumber($('input[name="currentAccount"]').val());
        let totalApproveFunding = parseNumber($('#total-approve-funding').text());

        let sumBudget = currentAccount;
        let errors = [];

        // 有填才檢核
        if (sumBudget > 0) {
            if (sumBudget !== totalApproveFunding) {
                errors.push("【經常門+公務預算+彩金】必須等於【總核定金額】。");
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
            return; // 檢核失敗就中斷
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
