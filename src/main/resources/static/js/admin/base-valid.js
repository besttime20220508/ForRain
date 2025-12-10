// 台灣手機號碼09開頭
$.validator.addMethod('twPhone', function (value) {
    return /^(09+[0-9]{8})$/.test(value);
}, '請輸入正確手機號碼格式.');

// 台灣固話號碼
$.validator.addMethod('twTelephone', function (value) {
    return /^((^$)|((0\d{8,11})))$/.test(value);
}, '請輸入電話號碼格式.');

// 台灣身分證字號
$.validator.addMethod('twId', function (value, element) {
    return this.optional(element) || taiwanIdCheck(value);
}, '請輸入正確格式');

// 郵局局號
$.validator.addMethod('postOfficeNumber', function (value, element) {
    return this.optional(element) || postOfficeNumberCheck(value);
}, '郵局局號請輸入正確格式');

// 郵局帳號
$.validator.addMethod('postOfficeAccount', function (value, element) {
    return this.optional(element) || postOfficeAccountCheck(value);
}, '郵局帳號請輸入正確格式');

// 台灣居留證統一證號
$.validator.addMethod('oldResidentId', function (value, element) {
    return this.optional(element) || oldResidentIdCheck(value);
}, '請輸入正確格式');

// 台灣外來人口統一證號
$.validator.addMethod('newResidentId', function (value, element) {
    return this.optional(element) || newResidentIdCheck(value);
}, '請輸入正確格式');

// 郵遞區號|年度
$.validator.addMethod('twYyy', function (value) {
    return /^((^$)|([0-9]{3}))$/.test(value);
}, '請輸入3碼數字');

// 限制大小寫英文字母+數字
$.validator.addMethod('alphanumeric', function (value) {
    return !value || /^[A-Z0-9]+$/.test(value);
}, '請輸入大寫英文字母或數字');

// 最少100字
$.validator.addMethod('minCount', function (value) {
    return !value || value.length >= 100;
}, '請輸入最少100字');

// 必填
$.validator.addMethod('note', function (value) {
    return !value || value.length > 0;
}, '必填');

$(function () {
    numericInput();
    $('.valid-tw-id').each(function () { 
        $(this).rules("add", { 
            twId: true
        });
    });
    $('.valid-post-office-number').each(function () { 
        $(this).rules("add", { 
            postOfficeNumber: true
        });
    });
    $('.valid-post-office-account').each(function () { 
        $(this).rules("add", { 
            postOfficeAccount: true
        });
    });
    $('.valid-old-resident-id').each(function () { 
        $(this).rules("add", { 
            oldResidentId: true
        });
    });
    $('.valid-new-resident-id').each(function () { 
        $(this).rules("add", { 
            newResidentId: true
        });
    });
    $('.valid-tw-yyy').each(function () { 
        $(this).rules("add", { 
            twYyy: true
        });
    });
    $('.valid-email').each(function () { 
            $(this).rules("add", { 
            regex: "^\\w+((-\\w+)|(\\.\\w+))*\\@[A-Za-z0-9]+((\\.|-)[A-Za-z0-9]+)*\\.[A-Za-z]+$",
            messages: {
                regex: "請輸入正確格式"
            }
        });
    });
    $('.valid-min-count').each(function () { 
        $(this).rules("add", { 
            minCount: true
        });
    });
    $('.valid-note').each(function () { 
        $(this).rules("add", { 
            note: true
        });
    });
});

// input type="text" 限制輸入數字用
let numericInput = function () {
    $('.numeric-input').on('input', function () {
        this.value = this.value.replace(/[^0-9]/g, '');
    });
}

let taiwanIdCheck = function (value) {
    // 1. 身分證字號長度為 10 個字元
    if (value.length !== 10) {
        return false;
    }
    // 2. 第一個字元必須為大寫字母 A-Z
    let firstChar = value.charAt(0);
    if (!/[A-Z]/.test(firstChar)) {
        return false;
    }
    // 3. 第二至第九個字元必須為數字
    let digits = value.slice(1, 9); // 取得第二至第九個字元
    if (!/^\d{8}$/.test(digits)) {
        return false;
    }
    // 4. 最後一個字元必須為數字
    let lastChar = value.charAt(9);
    if (!/\d/.test(lastChar)) {
        return false;
    }
    // 5. 身分證字號的檢查碼驗證 (使用台灣的驗證算法)
    let letterMap = {
        "A": 10, "B": 11, "C": 12, "D": 13, "E": 14, "F": 15, "G": 16, "H": 17, "I": 34, "J": 18, "K": 19,
        "L": 20, "M": 21, "N": 22, "O": 35, "P": 23, "Q": 24, "R": 25, "S": 26, "T": 27, "U": 28, "V": 29, "W": 32,
        "X": 30, "Y": 31, "Z": 33
    };
    // 6. 檢查字母對應的數字
    let letterNum = letterMap[firstChar];
    let firstDigit = Math.floor(letterNum / 10); // 英文字母對應的數字的十位數
    let secondDigit = letterNum % 10;           // 英文字母對應的數字的個位數
    // 7. 計算檢查碼
    let sum = firstDigit + secondDigit * 9; // 第一個字母的數值處理
    for (let i = 0; i < 8; i++) {
        sum += parseInt(digits.charAt(i)) * (8 - i); // 計算其餘 8 個數字的加權總和
    }
    sum += parseInt(lastChar); // 加上檢查碼
    return sum % 10 === 0;  // 若結果為 0，則是有效的身分證字號
}

let postOfficeNumberCheck = function (v) {
    if (v.length !== 7) return;

    let A = +v[0], B = +v[1], C = +v[2];
    let D = +v[3], E = +v[4], F = +v[5], G = +v[6];

    let sum = 2*A + 3*B + 4*C + 5*D + 6*E + 7*F + G;

    return sum % 11 === 0;
}

let postOfficeAccountCheck = function (v) {
    if (v.length !== 7) return;

    let H = +v[0], I = +v[1], J = +v[2];
    let K = +v[3], L = +v[4], M = +v[5], N = +v[6];

    let sum = 2*H + 3*I + 4*J + 5*K + 6*L + 7*M + N;

    return v.length === 7;
}

let oldResidentIdCheck = function (value) {
    // 1. 居留證統一證號長度為 10 個字元
    if (value.length !== 10) {
        return false;
    }
    // 2. 第一個字元必須為大寫字母 A-Z
    let firstChar = value.charAt(0);
    if (!/[A-Z]/.test(firstChar)) {
        return false;
    }
    // 3. 第二個字元必須為大寫字母 A-D
    let secondChar = value.charAt(1);
    if (!/[A-D]/.test(secondChar)) {
        return false;
    }
    // 4. 第三至第九個字元必須為數字
    let digits = value.slice(2, 9); // 取得第三至第九個字元
    if (!/^\d{8}$/.test(digits)) {
        return false;
    }
    // 5. 最後一個字元必須為數字
    let lastChar = value.charAt(9);
    if (!/\d/.test(lastChar)) {
        return false;
    }
    // 6. 居留證統一證號的檢查碼驗證 (使用台灣的驗證算法)
    let letterMap = {
        "A": 10, "B": 11, "C": 12, "D": 13, "E": 14, "F": 15, "G": 16, "H": 17, "I": 34, "J": 18, "K": 19,
        "L": 20, "M": 21, "N": 22, "O": 35, "P": 23, "Q": 24, "R": 25, "S": 26, "T": 27, "U": 28, "V": 29, "W": 32,
        "X": 30, "Y": 31, "Z": 33
    };
    // 7. 檢查字母對應的數字
    let letterNum = letterMap[firstChar];
    let letterSecondNum = letterMap[secondChar];
    let firstDigit = Math.floor(letterNum / 10); // 英文字母對應的數字的十位數
    let secondDigit = letterNum % 10;           // 英文字母對應的數字的個位數
    // 8. 計算檢查碼
    let sum = firstDigit + secondDigit * 9; // 第一個字母的數值處理
    sum += letterSecondNum * 8;
    for (let i = 0; i < 7; i++) {
        sum += parseInt(digits.charAt(i)) * (7 - i); // 計算其餘 7 個數字的加權總和
    }
    sum += parseInt(lastChar); // 加上檢查碼
    return sum % 10 === 0;  // 若結果為 0，則是有效的居留證統一證號
}

let newResidentIdCheck = function (value) {
    // 1. 外來人口統一證號長度為 10 個字元
    if (value.length !== 10) {
        return false;
    }
    // 2. 第一個字元必須為大寫字母 A-Z
    let firstChar = value.charAt(0);
    if (!/[A-Z]/.test(firstChar)) {
        return false;
    }
    // 3. 第二至第九個字元必須為數字
    let digits = value.slice(1, 9); // 取得第二至第九個字元
    if (!/^\d{8}$/.test(digits)) {
        return false;
    }
    // 4. 最後一個字元必須為數字
    let lastChar = value.charAt(9);
    if (!/\d/.test(lastChar)) {
        return false;
    }
    // 5. 外來人口統一證號的檢查碼驗證 (使用台灣的驗證算法)
    let letterMap = {
        "A": 10, "B": 11, "C": 12, "D": 13, "E": 14, "F": 15, "G": 16, "H": 17, "I": 34, "J": 18, "K": 19,
        "L": 20, "M": 21, "N": 22, "O": 35, "P": 23, "Q": 24, "R": 25, "S": 26, "T": 27, "U": 28, "V": 29, "W": 32,
        "X": 30, "Y": 31, "Z": 33
    };
    // 6. 檢查字母對應的數字
    let letterNum = letterMap[firstChar];
    let firstDigit = Math.floor(letterNum / 10); // 英文字母對應的數字的十位數
    let secondDigit = letterNum % 10;           // 英文字母對應的數字的個位數
    // 7. 計算檢查碼
    let sum = firstDigit + secondDigit * 9; // 第一個字母的數值處理
    for (let i = 0; i < 8; i++) {
        sum += parseInt(digits.charAt(i)) * (8 - i); // 計算其餘 8 個數字的加權總和
    }
    sum += parseInt(lastChar); // 加上檢查碼
    return sum % 10 === 0;  // 若結果為 0，則是有效的外來人口統一證號
}