$(function () {
    initReimburseViewData();
    initRecordViewData();
    initPlusViewData();
});

/**
 * 初始化頁面上方的統計表 - 線上核銷申請
 */
function initReimburseViewData() {
    $('.reimburse-view-data-tbody tr').each(function (index) {
        const $tds = $(this).find('td');
        const totalTds = $tds.length;

        // 若欄位數小於 5，就跳過
        if (totalTds < 5) {
            remainingAmount($tds, totalTds, 0, index);
            return;
        }

        // 計算累計金額
        let sum = 0;
        // 第 3 個到倒數第 3 個 td 加總
        $tds.slice(2, totalTds - 2).each(function () {
            // 申請中跳過
            if ($(this).hasClass('reimburse-funding-applying')) {
                return;
            }
            const text = $(this).text().replace(/,/g, '').trim();
            const num = parseFloat(text) || 0;
            sum += num;
        });

        // 塞入倒數第2個td
        const formattedSum = sum.toLocaleString();
        $tds.eq(totalTds - 2).text(formattedSum);

        remainingAmount($tds, totalTds, sum, index);
    });

    // 計算尚未核銷金額，並塞入倒數第1個td
    function remainingAmount($tds, totalTds, sum, index) {
        const secondText = $tds.eq(1).text().replace(/,/g, '').trim();
        const secondNum = parseFloat(secondText) || 0;
        const diff = secondNum - sum;
        let isFinal = (index === 8 || index === 9); // 實支、轉正不用塞
        $tds.eq(totalTds - 1).text(isFinal ? "" : diff.toLocaleString());
    }
}

/**
 * 初始化頁面上方的統計表 - 預防及延緩失能
 */
function initRecordViewData() {
    $('.record-view-data-tbody tr').each(function (index) {
        const $tds = $(this).find('td');
        const totalTds = $tds.length;

        // 若欄位數小於 5，就跳過
        if (totalTds < 5) {
            remainingAmount($tds, totalTds, 0, index);
            return;
        }

        // 計算累計金額
        let sum = 0;
        // 第 3 個到倒數第 3 個 td 加總
        $tds.slice(2, totalTds - 2).each(function () {
            // 申請中跳過
            if ($(this).hasClass('record-funding-applying')) {
                return;
            }
            const text = $(this).text().replace(/,/g, '').trim();
            const num = parseFloat(text) || 0;
            sum += num;
        });

        // 塞入倒數第2個td
        const formattedSum = sum.toLocaleString();
        $tds.eq(totalTds - 2).text(formattedSum);

        remainingAmount($tds, totalTds, sum, index);
    });

    // 計算尚未核銷金額，並塞入倒數第1個td
    function remainingAmount($tds, totalTds, sum, index) {
        const firstText = $tds.eq(0).text().trim();
        const secondText = $tds.eq(1).text().replace(/,/g, '').trim();
        const secondNum = parseFloat(secondText) || 0;
        const diff = secondNum - sum;
        let isFinal = (index === 5 || firstText === '指導員' || firstText === '協助員' || firstText === '其他費用'); // 不用塞
        $tds.eq(totalTds - 1).text(isFinal ? "" : diff.toLocaleString());
    }
}

/**
 * 初始化頁面上方的統計表 - 加值方案核銷
 */
function initPlusViewData() {
    $('.plus-view-data-tbody tr').each(function (index) {
        const $tds = $(this).find('td');
        const totalTds = $tds.length;

        // 若欄位數小於 5，就跳過
        if (totalTds < 5) {
            remainingAmount($tds, totalTds, 0, index);
            return;
        }

        // 計算累計金額
        let sum = 0;
        // 第 3 個到倒數第 3 個 td 加總
        $tds.slice(2, totalTds - 2).each(function () {
            // 申請中跳過
            if ($(this).hasClass('plus-funding-applying')) {
                return;
            }
            const text = $(this).text().replace(/,/g, '').trim();
            const num = parseFloat(text) || 0;
            sum += num;
        });

        // 塞入倒數第2個td
        const formattedSum = sum.toLocaleString();
        $tds.eq(totalTds - 2).text(formattedSum);

        remainingAmount($tds, totalTds, sum, index);
    });

    // 計算尚未核銷金額，並塞入倒數第1個td
    function remainingAmount($tds, totalTds, sum, index) {
        const secondText = $tds.eq(1).text().replace(/,/g, '').trim();
        const secondNum = parseFloat(secondText) || 0;
        const diff = secondNum - sum;
        let isFinal = (index === 2 || index === 3); // 實支、轉正不用塞
        $tds.eq(totalTds - 1).text(isFinal ? "" : diff.toLocaleString());
    }
}
