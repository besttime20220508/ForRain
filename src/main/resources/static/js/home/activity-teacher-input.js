$(document).ready(function () {

    $(".hint-trigger").each(function () {
        const $container = $(this);
        const $hintText = $container.find(".hint-text");

        $container.find("input, textarea").on("focus", function () {
            $hintText.stop(true, true).fadeIn(200);
        });

        $container.find("input, textarea").on("blur", function () {
            $hintText.stop(true, true).fadeOut(200);
        });
    });

    const $activityTeacherOtherSpecialize = $('#activityTeacherOtherSpecialize');

    // 初始化頁面時檢查是否需要顯示 "其他" 填寫欄位
    function initializeSpecializeOtherField() {
        let isOtherChecked = false;

        // 檢查是否有 "其他" 選項被選中
        $('input[type="checkbox"][name="specializeIds"]:checked').each(function () {
            const labelText = $(this).closest('.form-check').find('label').text().trim();

            if (labelText === '其他') {
                isOtherChecked = true;
                return false;
            }

        });

        // 初始化 "其他" 填寫欄位的顯示或隱藏狀態
        if (isOtherChecked) {
            $activityTeacherOtherSpecialize.show(); // 顯示輸入框
            $activityTeacherOtherSpecialize.attr('required', true); // 設為必填
        } else {
            $activityTeacherOtherSpecialize.hide().val(''); // 隱藏並清空
            $activityTeacherOtherSpecialize.removeAttr('required'); // 移除必填
        }

    }

    // 綁定多選框的 change 事件
    $('input[type="checkbox"][name="specializeIds"]').on('change', function () {
        let isOtherChecked = false;

        // 遍歷所有選中的 checkbox
        $('input[type="checkbox"][name="specializeIds"]:checked').each(function () {
            // 找到該 checkbox 的相鄰 label
            const labelText = $(this).closest('.form-check').find('label').text().trim();

            if (labelText === '其他') {
                isOtherChecked = true; // 如果有「其他」，標記為 true
                return false; // 跳出循環
            }
        });

        // 顯示或隱藏輸入框並設定必填屬性
        if (isOtherChecked) {
            $activityTeacherOtherSpecialize.show(); // 顯示輸入框
            $activityTeacherOtherSpecialize.attr('required', true); // 設為必填
        } else {
            $activityTeacherOtherSpecialize.hide().val(''); // 隱藏並清空
            $activityTeacherOtherSpecialize.removeAttr('required'); // 移除必填
        }
    });

    // 初始化頁面時檢查狀態
    initializeSpecializeOtherField();

});
