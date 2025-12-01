$(function () {

    $(".subType").find("option").each(function () {
        let optionText = $(this).text();
        if (optionText !== "全部") {
            $(this).hide();
        }
    });

    $(".mainType").on("change", function () {
        let text = $(this).find("option:selected").text();
        let subType = $(".subType");
        subType.val("");

        function toggleOptions(visibleIndexes) {
            subType.find("option").each(function (index) {
                if (visibleIndexes.includes(index)) {
                    $(this).show();
                } else {
                    $(this).hide();
                }
            });
        }

        if (text === "全部") {
            toggleOptions([0]);
        } else if (text === "共餐") {
            toggleOptions([1, 2]);
        } else if (text === "開放時段") {
            toggleOptions([3]);
        } else if (text === "活動") {
            toggleOptions([...Array(subType.find("option").length).keys()].slice(4));
        }
    })


})