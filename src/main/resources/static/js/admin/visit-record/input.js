
/**
 * 表單發送
 * @param visitRecordStatus
 * @param stationId
 * @param message
 */
function sendAddForm(visitRecordStatus, stationId, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/visit-record/visit-record/add/' + stationId + '/' + visitRecordStatus;
    $form.attr('action', url);
    if (visitRecordStatus === 'temp') {
        $form.submit();
    } else {
        com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
            $form.submit();
        });
    }
}

/**
 * 表單發送
 * @param visitRecordStatus
 * @param stationId
 * @param message
 */
function sendForm(visitRecordStatus, stationId, message) {
    let $form = $('#form1');
    let url = com.tist.BASE_URL + '/admin/visit-record/visit-record/update/' + stationId + '/' + visitRecordStatus;
    $form.attr('action', url);
    if (visitRecordStatus === 'temp') {
        $form.submit();
    } else {
        com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
            $form.submit();
        });
    }
}