$(function () {
    updateTotals()
})

function updateTotals() {
    $('tbody tr').each(function () {
        let certificateTotal = 0;
        let reimburseTotal = 0;

        // 1. 遍歷這一列的所有 .schedule-box
        $(this).find('.schedule-box').each(function () {
            const certText = $(this).find('.certificate-div label:contains("憑證金額")').text();
            const reimburseText = $(this).find('.certificate-div label:contains("核銷金額")').text();

            const certAmount = parseFloat(certText.replace(/[^\d.]/g, '')) || 0;
            const reimburseAmount = parseFloat(reimburseText.replace(/[^\d.]/g, '')) || 0;

            certificateTotal += certAmount;
            reimburseTotal += reimburseAmount;
        });

        const selfFund = certificateTotal - reimburseTotal;

        // 2. 更新下方統計欄位
        $(this).find('.certificateAmount-total').text(`憑證金額：${certificateTotal.toLocaleString()}`);
        $(this).find('.reimburseAmount-total').text(`核銷金額：${reimburseTotal.toLocaleString()}`);
        $(this).find('.cal-total').text(`自籌金額：${selfFund.toLocaleString()}`);
    });
}

function sendForm(projectStatus, currentTab, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/project-evergreen-reimburse-review/update/' + projectStatus + '/' + currentTab;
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