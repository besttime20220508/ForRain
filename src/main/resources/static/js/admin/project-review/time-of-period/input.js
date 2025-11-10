$(function () {
    ['equipment-budget-table',
        'business-budget-table',
        'employer-budget-table',
        'house-budget-table',
        'person-budget-table'
    ].forEach(staticCalBudget);

    ['equipment-budget-table',
        'business-budget-table',
        'employer-budget-table',
        'house-budget-table',
        'person-budget-table'
    ].forEach(initBudgetTotal);

    initDisabilityBudget();
});

// 共用預算計算，預算數、自籌經費
function staticCalBudget(tableId) {
    $(`#${tableId} tbody tr`).each(function () {
        let quantity = parseInt($(this).find("td:eq(2)").text().replace(/,/g, '')) || 0;
        let unitPrice = parseInt($(this).find("td:eq(3)").text().replace(/,/g, '')) || 0;
        let applyFund = parseInt($(this).find("td:eq(5)").text().replace(/,/g, '')) || 0;
        let budget = quantity * unitPrice; // 預算數 = 單價 * 數量
        let selfFund = budget - applyFund; // 自籌經費 = 預算數 - 申請經費

        if (!$(this).find("td:first").text().includes("小計")) {
            // 更新當前列的 "預算數" 和 "自籌經費"
            $(this).find("td:eq(4)").text(budget.toLocaleString());
            $(this).find("td:eq(6)").text(selfFund.toLocaleString());
        }
    });
}

// 經費概算-初始化通用模板
let initBudgetTotal = function (tableId) {
    calBudgetTotal(tableId);
    $(document).on("input",
        `#${tableId} [name*='approveFunding']`,
        function () {
            calBudgetTotal(tableId);
        });
}

// 核定金額小計
function calBudgetTotal(tableId) {
    let approveFundTotal = 0;
    $(`#${tableId} tbody tr`).each(function () {
        let input = $(this).find("[name*='approveFunding']");
        if (input.length === 0) return;
        let approveFund = parseInt(input.val().replace(/,/g, "")) || 0; // 核定金額
        approveFundTotal += approveFund;
    });
    $(`#${tableId}-approve-sum`).text(approveFundTotal.toLocaleString(undefined));
}

// 初始化 經費概算-預防延緩失能
function initDisabilityBudget() {
    let issueNumber = parseInt($('#expectedIssueNumberTemp').text());
    let disabilityPrice = convertToNumberWithCommas($('#disabilityPrice').val()); // 每期金額
    $('#disabilityAmount').text((issueNumber * disabilityPrice).toLocaleString(undefined));
}

function convertToNumberWithCommas(str) {
    return str ? parseFloat(str.replace(/,/g, '')) : 0;
}

function sendForm(projectStatus, currentTab, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/project-review/time-period-update/' + projectStatus + '/' + currentTab;
    $form.attr('action', url);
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