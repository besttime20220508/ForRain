$(function () {
    countEverySchedule();
    btnToggle();
});

function countEverySchedule() {
    const timeSlots = ["上午", "下午", "晚上"];

    // 遍歷所有 .schedule-div 元素
    $(".schedule-div").each(function () {
        const $scheduleDiv = $(this);
        let result = {};
        let totalCount = 0; // 總時段數

        // 計算各時段內的 .schedule-box 數量
        timeSlots.forEach(function (slot) {
            let count = 0;

            // 在這個 .schedule-div 中找到對應的 tr[data-label="slot"]，並計算 .schedule-box 數量
            $scheduleDiv.find(`tr[data-label="${slot}"]`).each(function () {
                count += $(this).find(".schedule-box").length;
            });

            result[slot] = count;
            totalCount += count; // 計算總時段數
        });

        // 計算 tbody 中 .schedule-box-lunch 的數量
        const lunchCount = $scheduleDiv.find("tbody .schedule-box-lunch").length;

        // 更新該 scheduleDiv 內的三個 h4
        $scheduleDiv.find("h4").eq(0).text(`上午時段數：${result["上午"]}、下午時段數：${result["下午"]}、晚上時段數：${result["晚上"]}`);
        $scheduleDiv.find("h4").eq(1).text(`總時段數：${totalCount}`);
        $scheduleDiv.find("h4").eq(2).text(`吃飯次數：${lunchCount}`);
    });
}

function btnToggle() {
    $(".content-div").hide();
    $(".toggle-btn").click(function () {
        let targetId = $(this).data('target');
        $("#" + targetId).toggle();
    });
}