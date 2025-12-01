$(function () {

    $(".subType").find("option").each(function () {
        let optionText = $(this).text();
        if (optionText !== "請選擇...") {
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

        if (text === "請選擇...") {
            toggleOptions([0]);
        } else if (text === "共餐") {
            toggleOptions([1, 2]);
        } else if (text === "開放時段") {
            toggleOptions([3]);
        } else if (text === "活動") {
            toggleOptions([...Array(subType.find("option").length).keys()].slice(4));
        }
    })

    $(".more-schedule").each(function () {
        let card = $(this).prev("div.card").clone(true)


        $(this).click(function () {
            let newSchedule = card.clone(true)
            newSchedule.find(".addressSelect").find("option").each(function () {
                let optionText = $(this).text();
                if (optionText !== "請選擇") {
                    $(this).hide();
                }
            })
            newSchedule.find(".delete-schedule-div").show()
            $(this).before(newSchedule)
            if ($(this).prev("div.card").length > 0) {
                $(this).parent().find("div.card").each(function (index) {
                    if ($(this).is($(this).parent().find("div.card:last"))) {
                        $("input[name]", this).each(function () {
                            if ($(this).attr("type") !== "checkbox") {
                                let name = $(this).attr("name")
                                if (name && name.endsWith("deleted")) {
                                } else {
                                    $(this).val("");
                                }
                            }
                            if ($(this).attr("type") === "checkbox" || $(this).attr("type") === "radio") {
                                $(this).prop("checked", false);
                            }
                        });

                        $("select[name]", this).each(function () {

                            $(this).prop("selectedIndex", 0);
                        })
                    }

                    $("select[name], input[name]", this).each(function () {
                        let name = $(this).attr("name")
                        let newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3")
                        $(this).attr({
                            name: newName
                        })
                        let id = $(this).attr("id")
                        if (id.indexOf('[') !== -1) {
                            let newId = id.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3")
                            $(this).attr({
                                id: newId
                            })
                        }
                    })
                    $("label[for]", this).each(function () {
                        let name = $(this).attr("for")
                        let newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3")
                        $(this).attr({
                            for: newName
                        })
                    })
                })
            }
        })
    })

    $(document).on('click', '.delete-schedule', function (event) {
        event.preventDefault()
        $(this).parent().siblings(":hidden[name$='deleted']").val("true");
        $(this).closest("div.card").hide()
    })

    $(".addressSelect").find("option").each(function () {
        let optionText = $(this).text();
        if (optionText !== "請選擇") {
            $(this).hide();
        }
    });

    $(document).on('change', '.townSelect', function (event) {
        let townName = $(event.target).val();
        let addressSelect = $(event.target).closest(".town-div").siblings(".address-div").find(".addressSelect");
        addressSelect.val("")
        addressSelect.find("option").each(function () {
            let optionText = $(this).text();
            if (optionText.substring(0, 3) === townName) {
                $(this).show();
            } else {
                $(this).hide();
            }
        })
    })


    CKEDITOR.replace("introduction")
    CKEDITOR.replace("introductionDetail")

    $('.approved-data-button').on('click', function () {
        const selectedIds = [];

        $('.approved-data:checked').each(function () {
            selectedIds.push($(this).val());
        });

        if (selectedIds.length > 0) {
            com.tist.util.ModalDialog.confirm("提示訊息", "確定要送出嗎?", function () {
                $.ajax({
                    url: com.tist.BASE_URL + "/admin/activity-information/pass-approved-data",
                    method: "POST",
                    contentType: "application/json",
                    data: JSON.stringify(selectedIds),
                    success() {
                        location.reload();
                    }
                })
            })
        } else {
            com.tist.util.AlertDialog.confirm("提示訊息", "請至少選擇一筆活動");
        }
    })
})