$('body').on('click', '.btn-menu', function () {
    $('.wrapper').toggleClass('sidenav-toggled');
})

$(document).ready(function () {
    var $window = $(window);

    function checkWidth() {
        var windowsize = $window.width();
        if (windowsize < 575.98) {
            $('.inquire-main').removeClass('show');
        }
    }

    checkWidth();
    $(window).resize(checkWidth);
});

$(document).ready(function () {
    //檢查視窗是否在最上方，如果不是則顯示按鈕
    $(window).scroll(function () {
        if ($(this).scrollTop() > 80) {
            $('.scroll-to-top').fadeIn();
        } else {
            $('.scroll-to-top').fadeOut();
        }
    });

    //Click event to scroll to top
    $('.scroll-to-top').click(function () {
        $('html, body').scrollTop(0);
        return false;
    });
    // scrollTop() > 100
    // 設定捲動多少顯示Top按鈕
    // animate({scrollTop : 0},4000);
    // 設定捲動到哪個位置&捲動速度
    $('.scrollspy-nav').on('click', 'a', function (e) {
        e.preventDefault();
        const anchor = $(this).attr('href');
        const linkScroll = $(anchor).offset().top;
        $('html,body').stop().scrollTop(linkScroll - 60);
    });
});
$(function () {
    $('body').keydown(function (e) {
        if (e.keyCode === 9) {
            $("[type='radio'],[type='checkbox']").removeClass('d-none');
        }
    });
});
$(function () {
    var tabBtn = $('.tabBtn');
    //-------主要區塊功能      
    tabBtn.click(function (e) {
        window.scrollTo(0, 0);
        var tabCntnt = $(this).attr('href');
        $(this).addClass('active');
        $(this).siblings('.tabBtn').removeClass('active');
        $(tabCntnt).removeClass('hide');
        $(tabCntnt).siblings('.tab-cntnt').addClass('hide');
        e.preventDefault();
    });
    //無障礙--摺疊頁籤
    tabBtn.keydown(function (e) {
        if (e.keyCode === 9) {
            var tabCntnt = $(this).attr('href');
            //tab 區塊
            $(this).addClass('active');
            $(this).siblings('.tabBtn').removeClass('active');
            $(tabCntnt).removeClass('hide');
            $(tabCntnt).siblings('.tab-cntnt').addClass('hide');
        }
    });

});

// 日期時間選擇
$(function () {
    initializeDatepickerTW('.datepickerTW');
})

let dateNative = new Date(),
    dateTW = new Date(
        dateNative.getFullYear() - 1911,
        dateNative.getMonth(),
        dateNative.getDate()
    );

let twSettings = {
    closeText: '關閉',
    prevText: '上個月',
    nextText: '下個月',
    currentText: '返回今天',
    monthNames: ['1月', '2月', '3月', '4月', '5月', '6月',
        '7月', '8月', '9月', '10月', '11月', '12月'],
    monthNamesShort: ['1月', '2月', '3月', '4月', '5月', '6月',
        '7月', '8月', '9月', '10月', '11月', '12月'],
    dayNames: ['星期日', '星期一', '星期二', '星期三', '星期四', '星期五', '星期六'],
    dayNamesShort: ['周日', '周一', '周二', '周三', '周四', '周五', '周六'],
    dayNamesMin: ['日', '一', '二', '三', '四', '五', '六'],
    weekHeader: '周',
    dateFormat: 'yy/mm/dd',
    firstDay: 0,
    isRTL: false,
    showMonthAfterYear: true,
    yearSuffix: '年 ',
    onSelect: function (dateText, inst) {
        $(this).val(funcColle.onSelect.basic(dateText, inst));
        if (typeof funcColle.onSelect.newFunc === 'function') {
            funcColle.onSelect.newFunc(dateText, inst);
        }
    }
};

// 把yearText下拉年份換成民國
let replaceYearText = function () {
    let $yearText = $('.ui-datepicker-year');
    if (twSettings.changeYear !== true) {
        $yearText.text('民國' + dateTW.getFullYear());
    } else {
        // 下拉選單
        if ($yearText.prev('span.datepickerTW-yearPrefix').length === 0) {
            $yearText.before("<span class='datepickerTW-yearPrefix'>民國 </span>");
        }
        $yearText.children().each(function () {
            if (parseInt($(this).text()) > 1911) {
                $(this).text(parseInt($(this).text()) - 1911);
            }
        });
    }
};

// 點擊日期時方法
let funcColle = {
    onSelect: {
        basic: function (dateText, inst) {
            dateNative = new Date(inst.selectedYear, inst.selectedMonth, inst.selectedDay);
            // 年分小於100會被補成19**, 要做例外處理
            let yearTW = inst.selectedYear > 1911
                ? leftPad(inst.selectedYear - 1911, 3)
                : inst.selectedYear;
            let monthTW = leftPad(inst.selectedMonth + 1, 2);
            let dayTW = leftPad(inst.selectedDay, 2);
            return yearTW + "/" + monthTW + "/" + dayTW;
        }
    }
};

// 補0
function leftPad(val, length) {
    let str = '' + val;
    while (str.length < length) {
        str = '0' + str;
    }
    return str;
}

// 將datepicker包裝成datepickerTW
(function () {

    $.fn.datepickerTW = function (options) {
        // setting on init,
        if (typeof options === 'object') {
            //onSelect例外處理, 避免覆蓋
            if (typeof options.onSelect === 'function') {
                funcColle.onSelect.newFunc = options.onSelect;
                options.onSelect = twSettings.onSelect;
            }
            // year range正規化成西元, 小於1911的數字都會被當成民國年
            if (options.yearRange) {
                let temp = options.yearRange.split(':');
                for (let i = 0; i < temp.length; i += 1) {
                    //民國前處理
                    if (parseInt(temp[i]) < 1) {
                        temp[i] = parseInt(temp[i]) + 1911;
                    } else {
                        temp[i] = parseInt(temp[i]) < 1911
                            ? parseInt(temp[i]) + 1911
                            : temp[i];
                    }
                }
                options.yearRange = temp[0] + ':' + temp[1];
            }
            // if input val not empty
            if ($(this).val() !== '') {
                options.defaultDate = $(this).val();
            }
        }

        // setting after init
        if (arguments.length > 1) {
            // 目前還沒想到正常的解法, 先用轉換成init setting obj的形式
            if (arguments[0] === 'option') {
                options = {};
                options[arguments[1]] = arguments[2];
            }
        }

        // override settings
        $.extend(twSettings, options);

        // init
        $(this).datepicker(twSettings);

        // beforeRender 點擊input欄位瞬間
        $(this).click(function () {
            let inputValue = $(this).val();
            let convertToTwDate;
            if (inputValue !== '') {
                $(this).datepicker('setDate', convertTWStringPlus1911ToDate(inputValue)); // datepicker setDate 只吃西元
                convertToTwDate = inputValue;
            } else {
                convertToTwDate = '';
            }
            $(this).val(convertToTwDate);
        });

        // afterRender
        $(this).focus(function () {
            replaceYearText();
        });

        return this;
    };
})();

jQuery(function ($) {
    $.datepicker.regional['zh-TW'] = {
        closeText: '關閉',
        prevText: '&#x3C;上月',
        nextText: '下月&#x3E;',
        currentText: '返回今天',
        monthNames: ['1月', '2月', '3月', '4月', '5月', '6月',
            '7月', '8月', '9月', '10月', '11月', '12月'],
        monthNamesShort: ['1月', '2月', '3月', '4月', '5月', '3月',
            '7月', '8月', '9月', '10月', '11月', '12月'],
        dayNames: ['星期日', '星期一', '星期二', '星期三', '星期四', '星期五', '星期六'],
        dayNamesShort: ['周日', '周一', '周二', '周三', '周四', '周五', '周六'],
        dayNamesMin: ['日', '一', '二', '三', '四', '五', '六'],
        weekHeader: '周',
        dateFormat: 'yy/mm/dd',
        firstDay: 1,
        isRTL: false,
        showMonthAfterYear: true,
        yearSuffix: '年 '
    };
    $.datepicker.setDefaults($.datepicker.regional['zh-TW']);
});

(function ($) {
    $.timepicker.regional['zh-TW'] = {
        timeOnlyTitle: '選擇時間',
        timeText: '時間',
        hourText: '時',
        minuteText: '分',
        secondText: '秒',
        millisecText: '毫秒',
        microsecText: '微秒',
        timezoneText: '時區',
        currentText: '現在時間',
        closeText: '確定',
        timeFormat: 'HH:mm',
        timeSuffix: '',
        amNames: ['上午', 'AM', 'A'],
        pmNames: ['下午', 'PM', 'P'],
        isRTL: false
    };
    $.timepicker.setDefaults($.timepicker.regional['zh-TW']);
})(jQuery);

function initializeDatepickerTW(selector) {
    $(selector).each(function () {
        let $this = $(this);
        $this.datepickerTW({
            changeYear: true,
            changeMonth: true,
            dateFormat: 'yy/mm/dd',
            showSecond: true,
            showButtonPanel: true,
            defaultDate: $this.val(),
            beforeShow: function (input, inst) {
                let $input = $(input);
                let offset = $input.offset();
                let inputHeight = $input.outerHeight();
                let dpHeight = inst.dpDiv.outerHeight();
                let windowHeight = $(window).height();
                let scrollTop = $(window).scrollTop();
                let topHeight = $('header').outerHeight() || 0; // 頁首高度
                setTimeout(function () {
                    let topPosition, adjusted = false;
                    // 預設顯示在下方
                    topPosition = offset.top + inputHeight;
                    // 如果下方空間不足，嘗試顯示在上方
                    if (topPosition + dpHeight > windowHeight + scrollTop) {
                        let potentialTopPosition = offset.top - dpHeight;
                        if (potentialTopPosition >= scrollTop + topHeight) {
                            topPosition = potentialTopPosition;
                            adjusted = true;
                        }
                    }
                    if (!adjusted) {
                        topPosition = offset.top + inputHeight + 2; // 留 2px 間距
                    }
                    inst.dpDiv.css({
                        top: topPosition + 'px',
                        left: offset.left + 'px',
                        zIndex: 1050 // 確保顯示在最前
                    });
                }, 0);
            },
            yearRange: '1:150',
            // defaultDate: '86-11-01',
        });
    });
}

$('.datepicker').datepicker({
    changeYear: true,
    changeMonth: true,
    dateFormat: 'yy/mm/dd',
    showSecond: true,
    showButtonPanel: true
    // yearRange: '1911:2018',
    // defaultDate: '2016-11-01'
});

$('.timepicker').timepicker({
    controlType: 'select',
    timeFormat: 'HH:mm',
    hour: 7,
    minute: 0
});

function convertTWStringPlus1911ToDate(twStringDate) {
    // 將民國日期字串以 '/' 分割
    const [twYear, month, day] = twStringDate.split("/").map(Number);
    // 將民國年轉為數字
    const year = twYear + 1911;
    // 使用西元年、月份（需減 1，因為 JavaScript 的月份從 0 開始）、日建立 Date 物件
    return new Date(year, month - 1, day);
}
