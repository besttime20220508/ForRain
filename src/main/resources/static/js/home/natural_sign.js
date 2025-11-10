var postTarget;
var timeoutId;
var tbsData;

$(function () {
    onLoadPage();
});

function getImageInfo(ctx) {
    var output = "";
    for (i = 0; i < 2000; i++) {
        var data = ctx.getImageData(i, 0, 1, 1).data;
        if (data[2] === 0) break;
        output = output + String.fromCharCode(data[2], data[1], data[0]);
    }
    if (output === "") output = '{"ret_code": 1979711501,"message": "執行檔錯誤或逾時"}';
    return output;
}

function onLoadPage() {
    var ua = window.navigator.userAgent;
    if (ua.indexOf("MSIE") != -1 || ua.indexOf("Trident") != -1) //is IE, use ActiveX
    {
        postTarget = window.open("http://localhost:61161/waiting.gif", "Reading", "height=200, width=200, left=100, top=20");
        document.getElementById("httpObject").innerHTML = '<OBJECT id="http" width=1 height=1 style="LEFT: 1px; TOP: 1px" type="application/x-httpcomponent" VIEWASTEXT></OBJECT>';
        var data = postData("http://localhost:61161/pkcs11info?withcert=true", "");
        postTarget.close();
        postTarget = null;
        if (!data) alert("尚未安裝元件");
        else setUserCert(data);
    } else {
        postTarget = window.open("http://localhost:61161/popupForm", "元件測試中", "height=200, width=200, left=100, top=20");
        getTbsPackage("onloadpage");
        timeoutId = setTimeout(checkFinish, 4000);
    }
    if (ua.indexOf("MSIE") === -1 && ua.indexOf("Trident") === -1) //not IE
    {
        img = document.createElement("img");
        img.crossOrigin = "Anonymous";
        img.src = 'http://localhost:61161/p11Image.bmp';
        var canvas = document.createElement("canvas");
        canvas.width = 2000;
        canvas.height = 1;
        ctx = canvas.getContext('2d');

        img.onload = function () {
            ctx.drawImage(img, 0, 0);
            output = getImageInfo(ctx);
            setOutput(output);
        };
        img.onerror = function () {
            alert("未安裝客戶端程式或未啟動服務");
            window.history.back();
            return;
        };
    } else {
        document.getElementById("httpObject").innerHTML = '<OBJECT id="http" width=1 height=1 style="LEFT: 1px; TOP: 1px" type="application/x-httpcomponent" VIEWASTEXT></OBJECT>';
        output = postData("http://localhost:61161/pkcs11info", "");
        if (output == null) {
            alert("未安裝客戶端程式或未啟動服務");
            return;
        } else {
            setOutput(output);
        }
    }
}


function getUserCert() {
    var ua = window.navigator.userAgent;
    if (ua.indexOf("MSIE") !== -1 || ua.indexOf("Trident") !== -1) //is IE, use ActiveX
    {
        //postTarget=window.open("http://localhost:61161/waiting.gif", "Reading","height=200, width=200, left=100, top=20");
        document.getElementById("httpObject").innerHTML = '<OBJECT id="http" width=1 height=1 style="LEFT: 1px; TOP: 1px" type="application/x-httpcomponent" VIEWASTEXT></OBJECT>';
        var data = postData("http://localhost:61161/pkcs11info?withcert=true", "");
        //postTarget.close();
        //postTarget=null;
        if (!data) alert("尚未安裝元件");
        else setUserCert(data);
    } else {
        postTarget = window.open("http://localhost:61161/popupForm", "憑證讀取中", "height=200, width=200, left=100, top=20");
        timeoutId = setTimeout(checkFinish, 3500);
    }
}

function postData(target, data) {
    if (!http.sendRequest) {
        return null;
    }
    http.url = target;
    http.actionMethod = "POST";
    var code = http.sendRequest(data);
    if (code !== 0) return null;
    return http.responseText;

}

function checkFinish() {
    if (postTarget) {
        postTarget.close();
        alert("尚未安裝元件");
    }
}


function setUserCert(certData) {
//	    setOutput(certData);
    //document.getElementById("returndata").innerHTML = certData;
    var ret = JSON.parse(certData);
    //document.getElementById("returnCode").value=ret.ret_code;
    if (ret.ret_code != 0) {
        alert(ret.message);
        if (ret.last_error)
            alert(ret.last_error);
        return;
    }
    //var usage="keyEncipherment|dataEncipherment";
    var slots = ret.slots;
    for (var index in slots) {
        if (slots[index].token == null || slots[index].token === "unknown token") continue;
        var certs = slots[index].token.certs;
        for (var indexCert in certs) {
            if (certs[indexCert].label === "cert1") {
                document.getElementById("oidCode").value = certs[indexCert].signatureAlgorithm;
                document.getElementById("sernum").value = certs[indexCert].sn;
                return;
            }
        }
    }
    alert("找不到可以讀取的憑證!");
}


function setOutput(output) {
    var ret = JSON.parse(output);
    if (ret.ret_code === 0x76000031) {
        alert(window.location.hostname + "非信任網站，請先加入信任網站");
        return;
    }
    var slots = ret.slots;
    var selectSlot = document.getElementById('slotDescription');
    //selectSlot.innerHTML="";
    if (slots.length === 0) {
        $('#noPinHint').modal();
    } else {
        for (var index in slots) {
            if (slots[index].token instanceof Object) {
                var opt = document.createElement('option');
                opt.value = slots[index].slotDescription;
                opt.innerHTML = " 卡號:[" + slots[index].token.serialNumber + "]";
            } else {
                if (index !== 'getUnique') {
                    $('#noPinHint').modal();
                }
            }
        }
    }
}

function makeSignature() {
    var ua = window.navigator.userAgent;
    var tbsPackage = getTbsPackage("makeSignature");
    if (ua.indexOf("MSIE") !== -1 || ua.indexOf("Trident") !== -1) //is IE, use ActiveX
    {
        postTarget = window.open("http://localhost:61161/waiting.gif", "Signing", "height=200, width=200, left=100, top=20");
        document.getElementById("httpObject").innerHTML = '<OBJECT id="http" width=1 height=1 style="LEFT: 1px; TOP: 1px" type="application/x-httpcomponent" VIEWASTEXT></OBJECT>';
        var data = postData("http://localhost:61161/sign", "tbsPackage=" + tbsPackage);
        postTarget.close();
        postTarget = null;
        if (!data) alert("尚未安裝元件");
        else setSignature(data);
    } else {
        postTarget = window.open("http://localhost:61161/popupForm", "簽章中", "height=200, width=200, left=100, top=20");
        //getTbsPackage("makeSignature");
        timeoutId = setTimeout(checkFinish, 4000);
    }
}

function getTbsPackage(chkstr) {
    tbsData = {};
    if (chkstr === "makeSignature") {
        tbsData["tbs"] = "TBS";
        tbsData["tbsEncoding"] = "NONE";
        tbsData["hashAlgorithm"] = "SHA256";
        tbsData["withCardSN"] = "false";
        tbsData["slotDescription"] = document.getElementById("slotDescription").value;
        tbsData["pin"] = encodeURIComponent(document.getElementById("pinCode").value);
        if (tbsData["pin"].length < 6) {
            alert("PIN碼至少需6碼");
            return;
        }

        tbsData["signatureType"] = "PKCS1";
        tbsData["func"] = "MakeSignature";
    } else {
        tbsData["func"] = "GetUserCert";
    }
    return JSON.stringify(tbsData);
}

function setSignature(signature) {
    var ret = JSON.parse(signature);
    if (ret.ret_code !== 0) {
        alert(ret.message);
        if (ret.message2)
            alert(ret.message2 + "   請洽內政部管理中心");
//		if(ret.last_error)
//			alert(ret.last_error);
    } else {
        if ((document.getElementById("sernum").value !== "") && (document.getElementById("oidcode").value !== "")) {
//			cert_msg("none","");
            document.main.submit();
        }
    }
}


function receiveMessage(event) {
    if (console) console.debug(event);

    //安全起見，這邊應填入網站位址檢查
    if (event.origin !== "http://localhost:61161")
        return;
    try {
        var ret = JSON.parse(event.data);
        //(ret.func);
        if (ret.func) {
            if (ret.func === "getTbs") {
                clearTimeout(timeoutId);
                var tbsData = {"func": "GetUserCert"};
//				alert(tbsData);
                var json = JSON.stringify(tbsData);
                postTarget.postMessage(json, "*");
            } else if (ret.func === "pkcs11info") {
                setUserCert(event.data);
            } else if (ret.func === "sign") {
                setSignature(event.data);
            }
        } else {
            if (console) console.error("no func");
        }
    } catch (e) {
        //errorhandle
        if (console) console.error(e);
    }
}

if (window.addEventListener) {
    window.addEventListener("message", receiveMessage, false);
} else {
    //for IE8
    window.attachEvent("onmessage", receiveMessage);
}
//for IE8
var console = console || {
    "log": function () {
    }, "debug": function () {
    }, "error": function () {
    }
};

function chk_data() {
    var objfrm = document.forms[0];
    var msg = "";


    if (objfrm.pinCode.value === "") {
        msg += "\n 請輸入PIN CODE！";
    }

    if (msg !== "") {
        alert(msg);
        return;
    }
    makeSignature();
}
