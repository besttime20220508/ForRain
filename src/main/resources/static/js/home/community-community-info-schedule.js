

var addData = function () {
    index = index + 1;
    var tdHtml = `
        <td>
            <div class="col-sm-10 d-flex flex-wrap pt-0 pt-sm-1" style="width: auto;">
                <div class="form-check form-check-inline">
                    <input type="checkbox" name="schedules[${index}].days" id="schedules[${index}].days_1" value="一" class="form-check-input" required="" aria-required="true">
                    <label for="schedules[${index}].days_1" class="form-check-label">一</label>
                </div>
                
                <div class="form-check form-check-inline">
                    <input type="checkbox" name="schedules[${index}].days" id="schedules[${index}].days_2" value="二" class="form-check-input" required="" aria-required="true">
                    <label for="schedules[${index}].days_2" class="form-check-label">二</label>
                </div>
                
                <div class="form-check form-check-inline">
                    <input type="checkbox" name="schedules[${index}].days" id="schedules[${index}].days_3" value="三" class="form-check-input" required="" aria-required="true">
                    <label for="schedules[${index}].days_3" class="form-check-label">三</label>
                </div>
                
                <div class="form-check form-check-inline">
                    <input type="checkbox" name="schedules[${index}].days" id="schedules[${index}].days_4" value="四" class="form-check-input" required="" aria-required="true">
                    <label for="schedules[${index}].days_4" class="form-check-label">四</label>
                </div>
                
                <div class="form-check form-check-inline">
                    <input type="checkbox" name="schedules[${index}].days" id="schedules[${index}].days_5" value="五" class="form-check-input" required="" aria-required="true">
                    <label for="schedules[${index}].days_5" class="form-check-label">五</label>
                </div>
                
                <div class="form-check form-check-inline">
                    <input type="checkbox" name="schedules[${index}].days" id="schedules[${index}].days_6" value="六" class="form-check-input" required="" aria-required="true">
                    <label for="schedules[${index}].days_6" class="form-check-label">六</label>
                </div>
                
                <div class="form-check form-check-inline">
                    <input type="checkbox" name="schedules[${index}].days" id="schedules[${index}].days_7" value="日" class="form-check-input" required="" aria-required="true">
                    <label for="schedules[${index}].days_7" class="form-check-label">日</label>
                </div>
            
            </div>
        </td>
        <td>
            <input type="text" name="schedules[${index}].startTime" value="" required class="form-control timepicker" placeholder="hh:mm">
        </td>
        <td>
            <input type="text" name="schedules[${index}].endTime" value="" required class="form-control timepicker" placeholder="hh:mm">
        </td>
        <td>
            <button class="btn btn-danger" type="button" onclick="delData(${index})">
                刪除
            </button>
        </td>`;
    var newTR = $(`<tr id="table_${index}">`);
    newTR.html(tdHtml);
    $('#schedulesTbody').append(newTR);
    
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

var delData = function (index) {
    $(`#table_${index}`).remove();
    index = index - 1;
};