$(function () {
    initNeedCalBudget();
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