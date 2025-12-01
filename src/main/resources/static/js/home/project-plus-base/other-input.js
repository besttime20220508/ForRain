$(function () {
    initBudgetById('business-plus-budget-table');
    initButtonAction();
    let projectStatus = $('input[name="projectStatus"]').val();
    com.tist.util.AutoTempUpdate(
        'form1',
        projectStatus === "暫存",
        '/admin/project-plus-base/other-ajax-temp-update');
});

// 經費概算-加值一般業務費-新增一筆
let addBusinessPlusPrice = function (projectId) {

    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-plus-base/other-budget-save/" + projectId,
        method: "GET",
        success: function (budget) {
            addBudgetRow(budget);
        }
    });

    function addBudgetRow(budget) {
        let $budgetTemplate = $('#budget-template').prop('content');
        let $budgetCopy = $($budgetTemplate).find('tr').clone();
        let currentIndex = $('#business-plus-budget-table tbody tr').length;
        let $businessPlusBudgeTable = $('#business-plus-budget-table');
        $budgetCopy.find('[name]').each(function () {
            let name = $(this).attr('name');
            if (name) {
                name = name
                    .replace(/^budgetTemps/, 'projectBudgets') // 更換模板中的名稱
                    .replace(/\d+/, currentIndex); // 取代index
                $(this).attr('name', name)
            }
            if (name.includes("].id")) { // 必須有"]"，不然會連equipmentPrice.id也算進去
                $(this).val(budget.id);
            }
        });
        $businessPlusBudgeTable.find('tbody').append($budgetCopy);
    }
}

// 經費概算-設施設備費-刪除一筆
let budgetDelete = function (button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        row.find("input[name*='.deleted']").val('true');
        row.find("input").each(function () {
            $(this).prop("required", false);
        });
        row.hide();
        calBudget('business-plus-budget-table');
    });
}

// 申請經費總額初始化
let initBudgetById = function (tableId) {
    calBudget(tableId);
    $(document).on("input",
        `#${tableId} [name*='amount'], ` +
        `#${tableId} [name*='unitPrice'], ` +
        `#${tableId} [name*='applyFunding']`,
        function () {
            calBudget(tableId);
        });
}

// 預算的核心計算邏輯
let calBudget = function (tableId) {
    let total = 0;
    $(`#${tableId} tbody tr`).each(function () {
        const $tr = $(this);
        const isDeleted = $tr.find("[name*='deleted']").val();
        if (isDeleted === "true") {
            return; // 跳過
        }
        const amount = parseInt($tr.find("[name*='amount']").val().replace(/,/g, "")) || 0; // 數量
        const unitPrice = parseInt($tr.find("[name*='unitPrice']").val().replace(/,/g, "")) || 0; // 單價
        const applyFunding = parseInt($tr.find("[name*='applyFunding']").val().replace(/,/g, "")) || 0; // 申請經費
        const budgetNumber = amount * unitPrice; // 預算數
        const selfFunding = budgetNumber - applyFunding; // 自籌經費
        $tr.find("td:nth-of-type(5)").text(budgetNumber.toLocaleString());
        $tr.find("td:nth-of-type(7)").text(selfFunding.toLocaleString());
        total += applyFunding;
    });
    $(`#${tableId}-sum`).text(total.toLocaleString());
}

let initButtonAction = function () {
    let comeFrom = $('#come-from').val();
    // 暫存
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-plus-base/other-temp-update/' + comeFrom;
        $form.find('[required]').each(function () {
            $(this).removeAttr('required'); // 暫存移除所有必填屬性
        })
        $form.attr('action', url);
        $form.submit();
    });

    // 送出申請
    $('#update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-plus-base/other-update/' + comeFrom;
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            $form.attr('action', url);
            $form.submit();
        });
    });
}