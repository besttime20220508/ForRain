$(document).ready(function () {

    // 表單切換相關
    const $applicationTypeSelect = $('[name="socialGroupStationType"]');
    const $communityForm = $('#communityForm');
    const $academyForm = $('#academyForm');

    // 初始化：禁用城市選擇框
    $('select[name="communityCity.id"]').prop("disabled", true);
    $('select[name="communityConCity.id"]').prop("disabled", true);
    $('select[name="elderSiteCity.id"]').prop("disabled", true);
    $('select[name="elderSiteFirCity.id"]').prop("disabled", true);

    // 當下拉選單值改變時，根據選擇顯示對應表單
    $applicationTypeSelect.on('change', function () {
        const selectedName = $(this).find(':selected').text().trim(); // 獲取選中的選項名稱（前端顯示）

        // 隱藏所有表單並移除驗證規則
        $communityForm.hide().find(':input[required]').each(function () {
            $(this).rules('remove'); // 移除驗證規則
            $(this).removeAttr('required'); // 移除HTML必填屬性
        });
        $academyForm.hide().find(':input[required]').each(function () {
            $(this).rules('remove');
            $(this).removeAttr('required');
        });

        // 禁用所有相關城市選擇框
        $('select[name="communityCity.id"]').prop("disabled", true);
        $('select[name="communityConCity.id"]').prop("disabled", true);
        $('select[name="elderSiteCity.id"]').prop("disabled", true);
        $('select[name="elderSiteFirCity.id"]').prop("disabled", true);

        // 根據選擇顯示對應的表單
        if (selectedName === '社區照顧關懷據點') {
            $communityForm.show().find(':input').each(function () {
                if ($(this).attr('aria-required')) {
                    $(this).rules('add', {required: true}); // 添加驗證規則
                    $(this).prop('required', true);  // 添加HTML必填屬性
                }
            });
            // 移除academyForm的必填
            $academyForm.find(':input').each(function () {
                $(this).rules('remove');
                $(this).removeAttr('required'); // 移除HTML必填屬性
            });
        } else if (selectedName === '長青學苑') {
            $academyForm.show().find(':input').each(function () {
                if ($(this).attr('aria-required')) {
                    $(this).rules('add', {required: true}); // 添加驗證規則
                    $(this).prop('required', true);  // 添加HTML必填屬性
                }
            });
            // 移除communityForm的必填
            $communityForm.find(':input').each(function () {
                $(this).rules('remove');
                $(this).removeAttr('required'); // 移除HTML必填屬性
            });
        }
    });

    if ($applicationTypeSelect.find(':selected').text() === "社區照顧關懷據點") {
        $academyForm.find('[name="unitName"], [name="taxId"],[name="kaptchaCode"]').val('');

        $applicationTypeSelect.trigger('change');
    } else if ($applicationTypeSelect.find(':selected').text() === "長青學苑") {
        $communityForm.find('[name="unitName"], [name="taxId"],[name="kaptchaCode"]').val('');
        $applicationTypeSelect.trigger('change');
    }

    // Hint 提示相關
    $(".hint-trigger").each(function () {
        const $container = $(this); // 當前容器
        const $hintText = $container.find(".hint-text"); // 提示文字

        // 當輸入框獲得焦點時顯示提示
        $container.find("input, textarea").on("focus", function () {
            $hintText.stop(true, true).fadeIn(200); // 使用淡入效果顯示提示文字
        });

        // 當輸入框失去焦點時隱藏提示
        $container.find("input, textarea").on("blur", function () {
            $hintText.stop(true, true).fadeOut(200); // 使用淡出效果隱藏提示文字
        });
    });

    // 團體性質選擇 "其他" 顯示輸入框
    const $communityGroupType = $('#communityGroupType'); // 團體性質下拉選單
    const $communityOtherGroupType = $('#communityOtherGroupType'); // 其他團體性質輸入框容器

    $communityGroupType.on('change', function () {
        const selectedName = $(this).find(':selected').text().trim(); // 獲取選中的選項名稱（前端顯示）

        if (selectedName === '其他') {
            $communityOtherGroupType.prop("required", true)
            $communityOtherGroupType.show();
        } else {
            $communityOtherGroupType.prop("required", false)
            $communityOtherGroupType.hide();
        }
    });

    // 設立許可機關選擇 "其他" 顯示輸入框
    const $communityApprovalAgency = $('#communityApprovalAgency'); // 團體性質下拉選單
    const $communityOtherApprovalAgency = $('#communityOtherApprovalAgency'); // 其他團體性質輸入框容器

    $communityApprovalAgency.on('change', function () {
        const selectedName = $(this).find(':selected').text().trim(); // 獲取選中的選項名稱（前端顯示）

        if (selectedName === '其他') {
            $communityOtherApprovalAgency.prop("required", true)
            $communityOtherApprovalAgency.show();
        } else {
            $communityOtherApprovalAgency.prop("required", false)
            $communityOtherApprovalAgency.hide();
        }
    });

    // 驗證相關：僅驗證可見的表單部分
    $("form.tist-validate").validate({
        ignore: ":hidden", // 忽略隱藏欄位
        highlight: function (element) {
            $(element).addClass("error-border"); // 高亮未通過驗證的欄位
        },
        unhighlight: function (element) {
            $(element).removeClass("error-border"); // 恢復通過驗證的欄位
        },
        submitHandler: function (form) {
            form.submit(); // 驗證通過後提交表單
        },
        invalidHandler: function (event, validator) {
            console.log("未通過驗證的欄位：", validator.errorList.map(err => err.element.name));
        }
    });

    // 額外初始化：觸發下拉選單的更新
    $('.tist-city-combo').trigger('change');
});
