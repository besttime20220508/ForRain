$(function () {
    initNeedCalBudget();
    initMonthlyTable();
});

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
 * 首次渲染畫面初始化該顯示的月份
 */
function initMonthlyTable() {
    $('.monthly-tbody tr').each(function () {
        calNormalBusiness($(this));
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