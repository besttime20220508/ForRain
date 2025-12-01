$(function () {
    calApproveFunding();
    $('.cal-approve-funding').on('input', function () {
        calApproveFunding();
    });
})

/**
 * 計算總核定經費
 */
function calApproveFunding() {
    let total = 0;
    $('.cal-approve-funding').each(function () {
        total += parseNumber($(this).is('input') ? $(this).val() : $(this).text());
    });
    let formatted = total.toLocaleString();
    $('#total-approve-funding').text(formatted);
}

function parseNumber(str) {
    return parseFloat(str.replace(/,/g, '')) || 0;
}

/**
 * 表單送出統一核心
 * @param projectStatus 送出狀態
 * @param currentTab 首頁Tab訊息
 * @param message 提示訊息
 */
function sendForm(projectStatus, currentTab, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/project-reimburse-review/learning-update/' + projectStatus + '/' + currentTab;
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