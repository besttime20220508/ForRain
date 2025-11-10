function getSettingId(settingId = "") {
    let $settingModal = $('#settingModal');
    $('input[name="id"]').val("")
    $('input[name="yyy"]').val("")
    $('input[name="startDate"]').val("")
    $('input[name="endDate"]').val("")

    if (settingId === "") {
        $('#save-button').show()
        $('#update-button').hide()
    } else {
        $('#save-button').hide()
        $('#update-button').show()
        $.ajax({
            url: com.tist.BASE_URL + "/admin/coaching-evaluation-setting/update/" + settingId,
            type: "GET",
            success: function (response) {
                console.log(response)
                $('input[name="id"]').val(response.id)
                $('input[name="yyy"]').val(response.yyy)
                $('input[name="startDate"]').val(formatDate(response.startDate))
                $('input[name="endDate"]').val(formatDate(response.endDate))
            }
        })
    }
    $settingModal.modal('show');
}

function formatDate(dateString) {
    // 解析字串為日期物件
    const date = new Date(dateString);

    // 取得年份、月份和日期
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    // 返回所需格式
    return `${year - 1911}/${month}/${day}`;
}