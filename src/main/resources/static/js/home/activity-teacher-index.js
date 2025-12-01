$(document).ready(function () {
    // 解析 URL 中的 tab 參數
    function getUrlParameter(name) {
        const regex = new RegExp('[?&]' + name + '=([^&#]*)');
        const results = regex.exec(window.location.href);
        return results ? decodeURIComponent(results[1]) : null;
    }

    // 根據 URL 參數切換頁籤
    function initializeTabSwitching() {
        const tabParam = getUrlParameter('tab');
        if (tabParam === 'modify') {
            const modifyTabButton = $('[data-bs-target="#nav-02"]');
            if (modifyTabButton.length) {
                modifyTabButton.click(); // 切換到「師資異動列表」頁籤
            }
        }
    }

    // 初始化提示文字功能
    function initializeHintText() {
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
    }

    // 初始化「其他」專精的顯示或隱藏
    function initializeSpecializeOtherField() {
        const $activityTeacherOtherSpecialize = $('#activityTeacherOtherSpecialize');

        function toggleOtherField() {
            let isOtherChecked = false;

            $('input[type="checkbox"][name="specializeIds"]:checked').each(function () {
                const labelText = $(this).closest('.form-check').find('label').text().trim();
                if (labelText === '其他') {
                    isOtherChecked = true;
                    return false; // 跳出迴圈
                }
            });

            if (isOtherChecked) {
                $activityTeacherOtherSpecialize.show().attr('required', true); // 顯示並設為必填
            } else {
                $activityTeacherOtherSpecialize.hide().val('').removeAttr('required'); // 隱藏並清空
            }
        }

        // 綁定變更事件
        $('input[type="checkbox"][name="specializeIds"]').on('change', toggleOtherField);

        // 初始化時檢查狀態
        toggleOtherField();
    }

    // 檔案類型和大小限制
    function initializeFileUploadRestrictions() {
        $('input[type="file"]').on('change', function (event) {
            const files = event.target.files;
            const validTypes = [
                "application/pdf", // pdf
                "application/msword", // doc
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document", // docx
                "application/vnd.ms-excel", // xls
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", // xlsx
                "image/jpeg", // jpg, jpeg
                "image/png" // png
            ];
            const maxFileSize = 10 * 1024 * 1024; // 10MB

            for (let i = 0; i < files.length; i++) {
                const file = files[i];

                // 檢查檔案類型
                if (!validTypes.includes(file.type)) {
                    com.tist.util.AlertDialog.confirm('提示訊息', '請上傳 pdf、doc、docx、xls、xlsx、jpeg、jpg 或 png 格式的附件檔案');
                    $(this).val(''); // 清空選擇的檔案
                    break;
                }

                // 檢查檔案大小
                if (file.size > maxFileSize) {
                    com.tist.util.AlertDialog.confirm(
                        '提示訊息',
                        `檔案大小不可超過 10MB，檔案 "${file.name}" 大小為 ${(file.size / 1024 / 1024).toFixed(2)}MB`
                    );
                    $(this).val(''); // 清空選擇的檔案
                    break;
                }
            }
        });
    }

    // 初始化退回原檔功能
    function initializeReturnOriginalButton() {
        $(".return-original").on("click", function () {
            const id = $(this).data("id");
            const csrfToken = $("input[name='_csrf']").val();

            $.post({
                url: com.tist.BASE_URL + `/admin/activity-teacher/return-original/${id}`,
                headers: {"X-CSRF-TOKEN": csrfToken},
                success: function (response) {
                    if (response.success) {
                        window.location.href = com.tist.BASE_URL + "/admin/activity-teacher/index";
                    }
                },
                error: function (xhr) {
                    console.error("退回原檔失敗", xhr);
                    com.tist.util.AlertDialog.confirm("提示訊息", "退回原檔失敗，請稍後再試！");
                },
            });
        });
    }

    // 初始化所有功能
    function initialize() {
        initializeTabSwitching();
        initializeHintText();
        initializeSpecializeOtherField();
        initializeFileUploadRestrictions();
        initializeReturnOriginalButton(); // 初始化退回原檔按鈕功能
    }

    // 執行初始化
    initialize();
});
