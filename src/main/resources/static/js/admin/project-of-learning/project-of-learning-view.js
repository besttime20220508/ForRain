$(function () {
    ['equipment-budget-table',
        'food-budget-table',
        'volunteer-budget-table'
    ].forEach(calEquipmentTotal);

    calAllBudgetsTotal();
});

// 共用預算計算
function calEquipmentTotal(tableId) {
    let totalQuantity = 0;
    let totalUnitPrice = 0;
    let totalBudget = 0;
    let totalApplyFund = 0;
    let totalSelfFund = 0;

    $(`#${tableId} tbody tr`).each(function () {
        let quantity = parseInt($(this).find("td:eq(2)").text().replace(/,/g, '')) || 0;
        let unitPrice = parseInt($(this).find("td:eq(3)").text().replace(/,/g, '')) || 0;
        let applyFund = parseInt($(this).find("td:eq(5)").text().replace(/,/g, '')) || 0;
        let budget = quantity * unitPrice; // 預算數 = 單價 * 數量
        let selfFund = budget - applyFund; // 自籌經費 = 預算數 - 申請經費

        if (!$(this).find("td:first").text().includes("小計")) {
            totalQuantity += quantity;
            totalUnitPrice += unitPrice;
            totalBudget += budget;
            totalApplyFund += applyFund;
            totalSelfFund += selfFund;

            // 更新當前列的 "預算數" 和 "自籌經費"
            $(this).find("td:eq(4)").text(budget.toLocaleString());
            $(this).find("td:eq(6)").text(selfFund.toLocaleString());
        }
    });

    let subtotalRow = $(`#${tableId} tbody tr:last`);
    subtotalRow.find("td:eq(2)").text(totalQuantity.toLocaleString());
    subtotalRow.find("td:eq(3)").text(totalUnitPrice.toLocaleString());
    subtotalRow.find("td:eq(4)").text(totalBudget.toLocaleString());
    subtotalRow.find("td:eq(5)").text(totalApplyFund.toLocaleString());
    subtotalRow.find("td:eq(6)").text(totalSelfFund.toLocaleString());
}

// 申請經費總額 設施設備 + 食材 + 志工
let calAllBudgetsTotal = function () {
    let total = 0;
    $('.sub-total').each(function () {
        total += convertToNumberWithCommas($(this).text());
    });
    $('#all-budget-table-sum').text(total.toLocaleString());
}

function convertToNumberWithCommas(str) {
    return str ? parseFloat(str.replace(/,/g, '')) : 0;
}
