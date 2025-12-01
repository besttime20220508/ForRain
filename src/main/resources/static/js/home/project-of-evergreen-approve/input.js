$(function () {

    initButtonAction();

    $(document).on('input', 'input[name*=".certificateAmount"], input[name*=".reimburseAmount"]', function () {
        calculateCertificateTotal(this);
    });

    $('tbody tr').each(function () { // 初始化要帶入的資料
        calculateCertificateTotal(this);
    });
})

/**
 * 新增憑證資訊
 * @param button 當前按鈕
 * @param index
 */
function addCertificateInfo(button, index) {
    const $btn = $(button);
    const $td = $btn.closest('td');
    const infoIndex = $td.find('.schedule-box').length;

    const $box = $(`
        <div class="schedule-box">
            <input type="hidden" name="courses[${index}].infos[${infoIndex}].id">
            <input type="hidden" name="courses[${index}].infos[${infoIndex}].deleted">
            <button type="button" class="btn btn-danger" onclick="deleteCertificateInfo(this)">
                <i class="fa-solid fa-delete-right fa-fw ms-1"></i> 刪除
            </button>
            <div class="certificate-div">
                <label class="required">憑證金額</label>
                <input type="text" name="courses[${index}].infos[${infoIndex}].certificateAmount" class="form-control money-field" required>
            </div>
            <div class="certificate-div">
                <label class="required">核銷金額</label>
                <input type="text" name="courses[${index}].infos[${infoIndex}].reimburseAmount" class="form-control money-field" required>
            </div>
        </div>
    `)

    $btn.before($box)
}

/**
 * 刪除憑證資訊
 * @param button 當前按鈕
 */
function deleteCertificateInfo(button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        const $box = $(button).closest('.schedule-box');

        // 設定 deleted = true
        $box.find('input[type="hidden"][name*=".deleted"]').val("true");

        // 將憑證金額與核銷金額的 required 移除
        $box.find('input[name*=".certificateAmount"], input[name*=".reimburseAmount"]').prop('required', false).val(0);

        // 隱藏整個 box
        $box.hide();
        calculateCertificateTotal(button)
    })
}

function calculateCertificateTotal(button) {
    const $tr = $(button).closest('tr');

    let certificateTotal = 0;
    let reimburseTotal = 0;

    // 只加總未被隱藏的 schedule-box（代表未刪除）
    $tr.find('.schedule-box:visible').each(function () {
        const cert = parseFloat($(this).find('input[name*=".certificateAmount"]').val().replace(/,/g, '')) || 0;
        const reimburse = parseFloat($(this).find('input[name*=".reimburseAmount"]').val().replace(/,/g, '')) || 0;

        certificateTotal += cert;
        reimburseTotal += reimburse;
    });

    const selfFund = certificateTotal - reimburseTotal;

    // 顯示結果
    $tr.find('.certificateAmount-total').text(`憑證金額：${certificateTotal.toLocaleString()}`);
    $tr.find('.reimburseAmount-total').text(`核銷金額：${reimburseTotal.toLocaleString()}`);
    $tr.find('.cal-total').text(`自籌金額：${selfFund.toLocaleString()}`);
}

function validateCertificateAndReimburseAmounts() {
    let isValid = true;

    $('.schedule-box').each(function () {
        // 忽略 display: none 的元素
        if ($(this).css('display') === 'none') {
            return true; // continue
        }

        const certificateInput = $(this).find('input[name$=".certificateAmount"]');
        const reimburseInput = $(this).find('input[name$=".reimburseAmount"]');

        const certificateValue = parseFloat(certificateInput.val().replace(/,/g, '')) || 0;
        const reimburseValue = parseFloat(reimburseInput.val().replace(/,/g, '')) || 0;

        if (certificateValue < reimburseValue) {
            isValid = false;
            return false; // break each loop
        }
    });

    return isValid;
}

/**
 * 驗證各類型預算總和與【尚未核銷金額】
 * @param fieldName 要驗證的名稱
 */
function totalMoneyValid(fieldName) {
    switch (fieldName) {
        case "lecturers":
            return lecturerMoneyValidCore(fieldName, "講師費");
    }
}

/**
 * 講師費限制邏輯核心
 */
function lecturerMoneyValidCore(fieldName, message) {
    let errorMsg = '';

    $('table tbody tr').each(function () {
        let $tr = $(this);

        let courseName = $tr.find('td').eq(0).text();

        // 核定金額
        let courseMoney = parseInt(($tr.find('td:eq(1)').text().replace(/\D/g, "")) || "0", 10);

        // 已通過金額 (從隱藏欄位取)
        let approvedTotal = parseInt(($tr.find(".course-approved").val() || "0").replace(/,/g, ""), 10);

        // 核定金額-已通過金額
        let remaining = courseMoney - approvedTotal;

        // 憑證金額合計
        let certificateTotal = 0;
        $tr.find("input[name*='.certificateAmount']").each(function () {
            let val = parseInt($(this).val().replace(/,/g, "") || "0", 10);
            certificateTotal += val;
        });

        // 核銷金額合計
        let reimburseTotal = 0;
        $tr.find("input[name*='.reimburseAmount']").each(function () {
            let val = parseInt($(this).val().replace(/,/g, "") || "0", 10);
            reimburseTotal += val;
        });

        // 驗證規則
        if (reimburseTotal > remaining) {
            let diffSum = reimburseTotal - remaining;
            // errorMsg += `【項目名稱】為${courseName}，<br>
            //              【項目剩餘核定金額】為${courseMoney.toLocaleString()}元，您填寫的金額為${reimburseTotal.toLocaleString()}元，
            //              您超出 ${diffSum.toLocaleString()}元<br>`;
            errorMsg += `【${courseName}】核銷金額超過已核定金額剩餘額度！<br>
                         已核定金額：${courseMoney.toLocaleString()}元，已通過：${approvedTotal.toLocaleString()}元，<br>
                         剩餘可核銷：${remaining.toLocaleString()}元，實際填寫：${reimburseTotal.toLocaleString()}元，<br>
                         超出 ${diffSum.toLocaleString()} 元<br>`;
        }
        if (certificateTotal < reimburseTotal) {
            errorMsg += `【${courseName}】憑證金額(${certificateTotal}) 不得小於核銷金額(${reimburseTotal})<br>`;
        }
    });

    return errorMsg;
}

/**
 * 申請、暫存按鈕送出邏輯
 */
function initButtonAction() {

    // 驗證訊息
    function validateMessage(strict) {
        let errorMessages = [];

        // 嚴格模式 (送出申請)
        if (strict) {
            // 每個課程至少要有一筆憑證
            $('tbody tr').each(function () {
                const $thirdTd = $(this).find('td').eq(2);
                const $visibleBoxes = $thirdTd.find('.schedule-box:visible');
                if ($visibleBoxes.length === 0) {
                    let courseName = $(this).find('td').eq(0).text();
                    errorMessages.push(`【${courseName}】至少需有一筆憑證資訊`);
                }
            });

            // 憑證金額/核銷金額檢查
            if (!validateCertificateAndReimburseAmounts()) {
                errorMessages.push("您有一筆憑證資訊『核銷金額』大於『憑證金額』");
            }

            // 核銷金額不得超過核定金額
            const msg = totalMoneyValid('lecturers');
            if (msg) errorMessages.push(msg);

        } else {
            // 暫存模式：只檢查有填憑證的課程
            $('tbody tr').each(function () {
                const $thirdTd = $(this).find('td').eq(2);
                const $visibleBoxes = $thirdTd.find('.schedule-box:visible');
                if ($visibleBoxes.length > 0) {
                    // 如果有填憑證，就檢查金額
                    if (!validateCertificateAndReimburseAmounts()) {
                        errorMessages.push("您有一筆憑證資訊『核銷金額』大於『憑證金額』");
                        return false; // break loop
                    }

                    // 檢查核銷金額是否超過核定金額
                    const msg = totalMoneyValid('lecturers');
                    if (msg) errorMessages.push(msg);
                }
            });
        }

        return errorMessages.filter(msg => msg !== '');
    }

    // 暫存
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-evergreen-approve/temp-update';
        $form.find('[required]').removeAttr('required');
        $form.attr('action', url);

        let errorMessages = validateMessage(false); // 寬鬆模式
        if (errorMessages.length > 0) {
            com.tist.util.ModalDialog.confirm(
                "提示訊息",
                "以下金額有誤，請確認是否繼續暫存？<br><br>" + errorMessages.join("<br>"),
                function () {
                    $form.get(0).submit();
                }
            );
        } else {
            $form.get(0).submit();
        }
    });

    // 送出申請
    $('#update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-evergreen-approve/update';

        let errorMessages = validateMessage(true);
        if (errorMessages.length > 0) {
            hideLoading();
            com.tist.util.AlertDialog.confirm(
                "提示訊息",
                "以下經費超過上限，請調整後再送出申請！<br><br>" + errorMessages.join("<br>")
            );
            return;
        }

        $form.attr('action', url);
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            $form.get(0).submit();
        });
    });
}

