var websocket;

$(function () {
    if (typeof websocket === 'undefined') {
        connectWS();
    }
    if (!(websocket.status === WebSocket.CONNECTING || websocket.status === WebSocket.OPEN)) {
        connectWS();
    }
    var naturalContainer = $('.natural-id');
    var healthContainer = $('.health-card');
    var naturalNav = $('.natural');
    var healthNav = $('.health');

    naturalNav.click(function () {
        naturalContainer.removeClass('hidden');
        healthContainer.addClass('hidden');
        naturalNav.addClass('active');
        healthNav.removeClass('active');
    });

    healthNav.click(function () {
        healthContainer.removeClass('hidden');
        naturalContainer.addClass('hidden');
        naturalNav.removeClass('active');
        healthNav.addClass('active');
    });
});

var errorMap = {
    '0000': '',
    '4061': '[4061] 無法連接服務網站 (Cannot connect to the service website)',
    '7001': '[7001] pcsc環境異常 (pcsc environment exception)',
    '7002': '[7002] 無法存取讀卡機 (Card reader connection failure)',
    '7003': '[7003] 無法存取讀卡機 (Card reader connection failure)',
    '7004': '[7004] 未置入健保卡 (Please insert the NHI Card)',
    '8001': '[8001] 讀卡異常 (Card reader exception)',
    '8002': '[8002] 讀卡異常 (Card reader exception)',
    '8003': '[8003] 認卡傳輸異常 (Transmission exception)',
    '8004': '[8004] 認卡傳輸異常 (Transmission exception)',
    '8005': '[8005] 認卡傳輸異常 (Transmission exception)',
    '8006': '[8006] 卡片回傳無法認卡 (Card unrecognized)',
    '8007': '[8007] 認卡傳輸異常 (Transmission exception)',
    '8008': '[8008] 認卡傳輸異常 (Transmission exception)',
    '8010': '[8010] 讀取基本資料失敗 (Failed to read information)',
    '8011': '[8011] 讀取基本資料失敗 (Failed to read information)',
    '8013': '[8013] 無法存取健保卡，請查明讀卡機是否已插好或是否已置入健保卡 (Unable to read the NHI card, please check the reader and NHI card)',
    '8201': '[8201] 服務異常 (Service exception)',
    '8202': '[8202] 服務異常 (Service exception)',
    '8302': '[8302] PKCS#11異常 (PKCS#11 exception)',
    '8303': '[8303] PKCS#11異常 (PKCS#11 exception)',
    '8304': '[8304] Session 建立異常 (Session exception)',
    '8305': '[8305] Session 建立異常 (Session exception)',
    '8306': '[8306] PKCS#11異常 (PKCS#11 exception)',
    '9001': '[9001] 驗簽失敗 (Verification failure)',
    '9002': '[9002] 驗簽失敗 (Verification failure)'
};

var websocket;

function checkHealthCard() {
    getBasic();
}

function getErrorMessage(errorCode) {
    if (errorMap[errorCode]) {
        return errorMap[errorCode];
    } else {
        return 'A001元件安裝問題，請下載元件安裝檔執行安裝[' + errorCode + ']' +
            '(A001 component installation problem, please download the installation file to execute)';
    }
}

function connectWS() {
    var wsUri = 'wss://localhost:7777/echo';
    websocket = new WebSocket(wsUri);
    websocket.onopen = function (evt) {
        onOpen(evt)
    };
    websocket.onclose = function (evt) {
        onClose(evt)
    };
    websocket.onmessage = function (evt) {
        onMessage(evt)
    };
    websocket.onerror = function (evt) {
        onError(evt)
    };
}

function onError(evt) {
    console.log('健保卡元件/失敗' + evt.data);
}

function getBasic() {
    websocket.send("GetBasic");
}

function onOpen(evt) {
    console.log('健保卡元件/正常');
}

function onClose(evt) {
    console.log('Not connected');
}


function onMessage(evt) {
    var message = evt.data;
    if (message.substring(0, 9) === 'GetBasic:') {
        let res = message.split(",", 5);
        if (res.length >= 2) {
            // 第一位取「:」後面的
            let nhiId = res[0].split(":")[1];
            let idNum = res[1];

            // 指定給輸入欄位
            $("#nhiId").val(nhiId);
            $("#idNum").val(idNum);
        }
    } else {
        $("#nhiId").val('');
        $("#idNum").val('');
        alert(getErrorMessage(message));
    }
}

