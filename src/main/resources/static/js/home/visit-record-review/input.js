/**
 * 表單發送
 * @param visitRecordStatus
 * @param message
 */
function sendForm(visitRecordStatus, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/visit-record-review/update/' + visitRecordStatus;
    $form.attr('action', url);
    if (visitRecordStatus === 'temp') {
        $form.submit();
    } else {
        com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
            $form.submit();
        });
    }
}