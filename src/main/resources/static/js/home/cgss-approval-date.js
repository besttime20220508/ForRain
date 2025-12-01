$(function () {
    /**
     * 檢查成對欄位是否都有填寫
     */
    function validateDatePairs() {
        let isValid = true;

        const grouped = {};

        $('.datepickerTW').each(function () {
            const $input = $(this);
            const index = $input.data('index');

            if (index !== undefined) {
                if (!grouped[index]) {
                    grouped[index] = [];
                }
                grouped[index].push($input);
            }
        });

        for (const index in grouped) {
            const pair = grouped[index];
            if (pair.length === 2) {
                const val1 = pair[0].val().trim();
                const val2 = pair[1].val().trim();

                if ((val1 && !val2) || (!val1 && val2)) {
                    com.tist.util.AlertDialog.confirm("提示訊息", "申請與核定日期需成對填寫。");
                    isValid = false;
                    break;
                }
            }
        }

        return isValid;
    }

    /**
     * Modal 確認按鈕驗證
     */
    $('[data-action="saveAll"]').on('click', function (e) {
        if (!validateDatePairs()) {
            e.preventDefault();
        }
    });

    /**
     * 傳統 submit 備援
     */
    $('form').on('submit', function () {
        return validateDatePairs();
    });
});
