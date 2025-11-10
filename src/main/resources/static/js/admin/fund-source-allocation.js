$(function () {

    /**
     * 根據 方案申請 執行對應驗證
     */
    $('#projectForm').on('submit', function (e) {
        let isValid = true;

        $('.regularLimit').each(function () {
            let index = $(this).data('index');

            let $regular = $('.regularLimit[data-index="' + index + '"]');
            let $gov = $('.govBudgetLimit[data-index="' + index + '"]');
            let $bonus = $('.bonusLimit[data-index="' + index + '"]');

            let valRegular = $.trim($regular.val());
            let valGov = $.trim($gov.val());
            let valBonus = $.trim($bonus.val());

            let hasAnyValue = valRegular !== '' || valGov !== '' || valBonus !== '';
            let hasAllValue = valRegular !== '' && valGov !== '' && valBonus !== '';

            if (hasAnyValue && !hasAllValue) {
                isValid = false;
                $regular.addClass('is-invalid');
                $gov.addClass('is-invalid');
                $bonus.addClass('is-invalid');
            } else {
                $regular.removeClass('is-invalid');
                $gov.removeClass('is-invalid');
                $bonus.removeClass('is-invalid');
            }
        })

        if (!isValid) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請確認每一列資料，若有填寫任何一欄，則必須三欄都填寫。");
            e.preventDefault(); // 阻止送出
        }
    })

    /**
     * 根據 加值方案 執行對應驗證
     */
    $('#projectPlusForm').on('submit', function (e) {
        let isValid = true;

        $('.plusBonusLimit').each(function () {
            let index = $(this).data('index');

            let $regular = $('.plusRegularLimit[data-index="' + index + '"]');
            let $gov = $('.plusGovBudgetLimit[data-index="' + index + '"]');
            let $bonus = $('.plusBonusLimit[data-index="' + index + '"]');
            let $date = $('#projectPlusForm input[name="dataList[' + index + '].approveDate"]');

            let valRegular = $.trim($regular.val());
            let valGov = $.trim($gov.val());
            let valBonus = $.trim($bonus.val());
            let valDate = $.trim($date.val());

            let anyFilled = valRegular !== '' || valGov !== '' || valBonus !== '' || valDate !== '';
            let allFilled = valRegular !== '' && valGov !== '' && valBonus !== '' && valDate !== '';

            if (!anyFilled) {
                // 四個都沒填 → 直接跳過這列
                $regular.removeClass('is-invalid');
                $gov.removeClass('is-invalid');
                $bonus.removeClass('is-invalid');
                $date.removeClass('is-invalid');
                return; // continue each
            }

            if (anyFilled && !allFilled) {
                // 有填但不完整 → 紅框
                isValid = false;
                $regular.addClass('is-invalid');
                $gov.addClass('is-invalid');
                $bonus.addClass('is-invalid');
                $date.addClass('is-invalid');
            } else {
                // 四欄都有填 → 清掉紅框
                $regular.removeClass('is-invalid');
                $gov.removeClass('is-invalid');
                $bonus.removeClass('is-invalid');
                $date.removeClass('is-invalid');
            }
        })

        if (!isValid) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請確認每一列資料，若有填寫任何一欄，則必須四欄都填寫。");
            e.preventDefault(); // 阻止送出
        }
    })

    /**
     * 根據 延緩失能 執行對應驗證
     */
    $('#disabilityForm').on('submit', function (e) {
        let validRows = 0;

        $('input.disabilityRegularLimit').each(function () {
            const $input = $(this);
            const value = $input.val();
            const index = $input.data('index');

            if (value !== '' && value != null) {
                // 有填值 → 保留
                validRows++;
            } else {
                // 沒填值 → 將 id 清空，讓後端略過這一筆
                $(`input[name="mainDisability.dataList[${index}].id"]`).val('');
            }
        });

        if (validRows === 0) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請至少填寫一筆資料再送出");
            e.preventDefault(); // 阻止送出
        }
    })

});
