var addCommunityPersonWorkLogTimeIndex = 0;

var addCommunityPersonWorkLogTime = function () {
    addCommunityPersonWorkLogTimeIndex = addCommunityPersonWorkLogTimeIndex + 1;
    var tdHtml = `
        <td>
            <input type="text" name="communityPersonWorkLogTimes[${addCommunityPersonWorkLogTimeIndex}].startTime" value="" required class="form-control timepicker" placeholder="hh:mm">
        </td>
        <td>
            <input type="text" name="communityPersonWorkLogTimes[${addCommunityPersonWorkLogTimeIndex}].endTime" value="" required class="form-control timepicker" placeholder="hh:mm">
        </td>
        <td>
            <textarea name="communityPersonWorkLogTimes[${addCommunityPersonWorkLogTimeIndex}].content" required value="" class="form-control"></textarea>
        </td>
        <td>
            <button class="btn btn-danger" type="button" onclick="delCommunityPersonWorkLogTime(${addCommunityPersonWorkLogTimeIndex})">
                刪除
            </button>
        </td>`;
    var newTR = $(`<tr id="table_${addCommunityPersonWorkLogTimeIndex}">`);
    newTR.html(tdHtml);
    $('#communityPersonWorkLogTimes').append(newTR);
    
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

    $('.timepicker').timepicker({
        controlType: 'select',
        timeFormat: 'HH:mm',
        hour: 7,
        minute: 0
    });
};

var delCommunityPersonWorkLogTime = function (index) {
    addCommunityPersonWorkLogTimeIndex = addCommunityPersonWorkLogTimeIndex - 1;
    $(`#table_${index}`).remove();
};