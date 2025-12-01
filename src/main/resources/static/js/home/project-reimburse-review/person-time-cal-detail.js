$(function () {
    let calendarIndex = 0;
    $('.calendar').each(function () {
        let activitySum = 0;
        let mealSum = 0;
        let $resultTarget = $(`.result-times-${calendarIndex}`);

        $(this).find('table .cal-activity-person-times').each(function () {
            const text = $(this).text().replace(/,/g, '').trim();
            const value = parseFloat(text);
            if (!isNaN(value)) {
                activitySum += value;
            }
        });

        $(this).find('table .cal-meal-person-times').each(function () {
            const text = $(this).text().replace(/,/g, '').trim();
            const value = parseFloat(text);
            if (!isNaN(value)) {
                mealSum += value;
            }
        });

        const activitySumFormatted = activitySum.toLocaleString('en-US');
        const mealSumFormatted = mealSum.toLocaleString('en-US');

        $resultTarget.each(function () {
            $(this).text(`活動人次：${activitySumFormatted}、共餐人次：${mealSumFormatted}`);
        });
        calendarIndex++;
    });
});