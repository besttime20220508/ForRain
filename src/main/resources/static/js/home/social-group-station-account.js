$(document).ready(function () {
    // 獲取隱藏欄位的值
    const socialGroupStationTypeNo = $('#socialGroupStationTypeNo').val();

    // 確認值是否正確
    if (!socialGroupStationTypeNo) {
        console.error('socialGroupStationType is undefined or null');
    } else {

        // 隱藏所有區塊
        $('.form-section').hide();

        // 根據值顯示對應的區塊
        if (socialGroupStationTypeNo === '1') {
            $('#communityInputSection').show(); // 顯示社區照顧關懷據點
        } else if (socialGroupStationTypeNo === '2') {
            $('#academyInputSection').show(); // 顯示長青學苑
        }
    }

    // 取得審核狀態的相關欄位
    const $reviewStatus = $('input[name="reviewStatus"]'); // 審核狀態單選按鈕
    const $accountInput = $('input[name="account"]'); // 帳號輸入框
    const $reviewNote = $('textarea[name="reviewNote"]'); // 審核說明輸入框
    const $accountLabel = $('label[for="account"]'); // 帳號標籤
    const $reviewNoteLabel = $('label[for="reviewNote"]'); // 審核說明標籤
    const $accountError = $('#accountError'); // 錯誤訊息區域

    // 檢查帳號是否重複
    function checkAccountDuplicate(account) {
        $.ajax({
            url: com.tist.BASE_URL + '/admin/social-group-station-account/check-account', // 後端檢查帳號的 API URL
            type: 'GET',
            data: {account: account},
            success: function (response) {
                if (response.exists) {
                    com.tist.util.AlertDialog.confirm('錯誤訊息', '該帳號已存在，請更換帳號');
                }
            },
        });
    }

    // 綁定帳號輸入框的輸入事件
    $accountInput.on('blur', function () {
        const accountValue = $accountInput.val().trim();
        checkAccountDuplicate(accountValue);
    });

    // 根據審核狀態更新相關欄位的狀態
    function updateFields() {
        const $selectedRadio = $('input[name="reviewStatus"]:checked'); // 獲取選中的 radio
        const selectedText = $selectedRadio.next('label').text().trim(); // 獲取對應的 label 文字

        if (selectedText === "不同意") { // 當審核狀態為「不同意」
            $accountLabel.removeClass('required'); // 移除必填樣式
            $accountInput.prop('disabled', true).removeAttr('required').val(''); // 禁用帳號並清空
            $reviewNoteLabel.addClass('required'); // 添加必填樣式
            $reviewNote.prop('required', true).val(''); // 審核說明設置為必填
        } else if (selectedText === "同意") { // 當審核狀態為「同意」
            $accountLabel.addClass('required'); // 添加必填樣式
            $accountInput.prop('disabled', false).attr('required', 'true'); // 啟用帳號並設置為必填
            $reviewNoteLabel.removeClass('required'); // 移除必填樣式
            $reviewNote.prop('required', false).val(''); // 審核說明移除必填
        }
    }

    // 綁定審核狀態單選按鈕的變更事件
    $reviewStatus.on('change', updateFields);

    // 頁面加載時初始化相關欄位狀態
    updateFields();

});
