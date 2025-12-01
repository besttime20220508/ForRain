$(function () {
    activitySave();
    activityUpdate();
    initBudgetById('business-plus-budget-table');
    initButtonAction();
    let projectStatus = $('input[name="projectStatus"]').val();
    com.tist.util.AutoTempUpdate(
        'form1',
        projectStatus === "暫存",
        '/admin/project-plus-base/learning-ajax-temp-update');
});

// 活動-開始新增
let copyActivityFromToModal = function () {
    let $modal = $('#activity-modal');
    $modal.find('#activity-update-button').hide();
    $modal.find('#activity-save-button').show();
    initActivityModal($modal);
    $modal.modal({
        backdrop: 'static' // 不允許點旁邊進行關閉
    }).modal('show');
}

// 活動-執行儲存
let activitySave = function () {
    $("#activity-save-button").click(function (event) {
        event.preventDefault(); // 停止submit預設動作
        let $activityForm = $('#activity-form');
        if (!$activityForm.valid()) { // 驗證表單
            return false;
        } else {
            CKEDITOR.instances[preCKEDITOR_InstanceId].updateElement(); // 手動將CKEDITOR的值塞進textarea
            let formData = $activityForm.serialize();
            let projectId = $('#id').val();
            let activityTable = $('#activity-table tbody');
            $.ajax({
                url: com.tist.BASE_URL + '/admin/project-plus-base/activity-save/' + projectId,
                type: 'POST',
                data: formData,
                success:
                    function (activity) {
                        if (activity) {
                            let row = `<tr data-id="${activity.id}">`;
                            row += '' +
                                '<td>' +
                                '   <button type="button" class="btn btn-info" ' +
                                '       onclick="activityEdit(\'' + activity.id + '\')">' +
                                '       <i class="fa-solid fa-edit fa-fw ms-1"></i>編輯' +
                                '   </button>' +
                                '   <button type="button" class="btn btn-danger" ' +
                                '       onclick="activityDelete(event, \'' + activity.id + '\')">' +
                                '       <i class="fa-solid fa-delete-right fa-fw ms-1"></i>刪除' +
                                '   </button>' +
                                '</td>';
                            row += '<td class="tdName">' + activity.name + '</td>';
                            row += '<td class="tdStartDate">' + convertToROCDate(activity.startDate) + '</td>';
                            row += '<td class="tdEndDate">' + convertToROCDate(activity.endDate) + '</td>';
                            row += '<td class="tdTimeString">' + activity.activityTimeString + '</td>';
                            row += '<td class="tdType">' + activity.mainType.name + '(' + activity.subType.name + ')' + '</td>';
                            row += '<td class="tdInstructor">' + activity.instructor + '</td>';
                            row += '<td class="tdCapacity">' + activity.capacity + '</td>';
                            row += '<td class="tdIntroduction">' + activity.introduction + '</td>';
                            row += '</tr>';
                            activityTable.append(row);
                            $('#activity-modal').modal('hide');
                            com.tist.util.AlertDialog.confirm('提示訊息', '儲存成功');
                        }
                    },
                error: function () {
                    $('#activity-modal').modal('hide');
                }
            });
        }
    });
}

// 活動-開始編輯
let activityEdit = function (activityId) {
    let $modal = $('#activity-modal');
    initActivityModal($modal);
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-plus-base/activity-edit/" + activityId,
        type: "GET",
        success: function (activity) {
            let activityFormContainer = $modal.find('#activity-form-container');
            $modal.find('#activity-update-button').show();
            $modal.find('#activity-save-button').hide();
            let $id = activityFormContainer.find('[name="id"]');
            let $yyy = activityFormContainer.find('[name="yyy"]');
            let $name = activityFormContainer.find('[name="name"]');
            let $mainType = activityFormContainer.find('select[name="mainType"]');
            let $subType = activityFormContainer.find('select[name="subType"]');
            let $city = activityFormContainer.find('[name="city"]');
            let $town = activityFormContainer.find('[name="town"]');
            let $village = activityFormContainer.find('[name="village"]');
            let $address = activityFormContainer.find('[name="address"]');
            let $capacity = activityFormContainer.find('[name="capacity"]');
            let $instructor = activityFormContainer.find('[name="instructor"]');
            let $cost = activityFormContainer.find('[name="cost"]');
            let $register = activityFormContainer.find('[name="register"]');
            let $disabilityModule = activityFormContainer.find('[name="disabilityModule"]');
            let $startDate = activityFormContainer.find('[name="startDate"]');
            let $endDate = activityFormContainer.find('[name="endDate"]');
            let $introduction = activityFormContainer.find('[name="introduction"]');
            let $introductionDetail = activityFormContainer.find('[name="introductionDetail"]');
            let $schedulesDiv = activityFormContainer.find('#copy-card');
            if (activity) {
                $id.val(activity.id);
                $yyy.val(activity.yyy);
                $name.val(activity.name);
                $mainType.val(activity.mainType.id).change();
                $subType.val(activity.subType.id);
                // 地址動態設置，可能要想辦法調整，如果網路差可能會失效
                $city.val(activity.city.id).change();
                setTimeout(function () {
                    $town.val(activity.town.id).change();
                    setTimeout(function () {
                        $village.val(activity.village.id);
                    }, 200);
                }, 200);
                $address.val(activity.address);
                $capacity.val(activity.capacity);
                $instructor.val(activity.instructor);
                $cost.val(activity.cost);
                $register.filter(`[value="${activity.register}"]`).prop("checked", true);
                $disabilityModule.filter(`[value="${activity.disabilityModule}"]`).prop("checked", true);
                $startDate.val(convertToROCDate(activity.startDate));
                $endDate.val(convertToROCDate(activity.endDate));
                $introduction.val(activity.introduction);
                $introductionDetail.val(activity.introductionDetail);
                CKEDITOR.instances[preCKEDITOR_InstanceId].setData(activity.introductionDetail); // 設定回去CKEDITOR

                if (activity.schedules.length > 1) {
                    activity.schedules.forEach(function (schedule, index) {
                        if (index === 0) {
                            let $id = $schedulesDiv.find('[name="schedules[0].id"]');
                            let $days = $schedulesDiv.find('[name="schedules[0].days"]');
                            let $startTime = $schedulesDiv.find('[name="schedules[0].startTime"]');
                            let $endTime = $schedulesDiv.find('[name="schedules[0].endTime"]');
                            let $town = $schedulesDiv.find('[name="schedules[0].town"]');
                            let $address = $schedulesDiv.find('[name="schedules[0].address"]');

                            $id.val(schedule.id);
                            schedule.days.forEach(function (day) {
                                $days.filter(`[value="${day}"]`).prop('checked', true);
                            });
                            $startTime.val(schedule.startTime);
                            $endTime.val(schedule.endTime);
                            $town.val(schedule.town).change();
                            $address.val(schedule.address);
                        } else {
                            let $copiedCard = $schedulesDiv.clone(true);
                            // 更新 clone 的 index
                            $copiedCard.find('[name]').each(function () {
                                let newName = $(this).attr('name').replace('schedules[0]', `schedules[${index}]`);
                                $(this).attr('name', newName);
                            });
                            // 第二筆後要加入刪除按鈕
                            $copiedCard.find('.delete-schedule-div').show();

                            // 設置值
                            let $id = $copiedCard.find(`[name="schedules[${index}].id"]`);
                            let $days = $copiedCard.find(`[name="schedules[${index}].days"]`);
                            $days.prop('checked', false); // 清空
                            let $startTime = $copiedCard.find(`[name="schedules[${index}].startTime"]`);
                            let $endTime = $copiedCard.find(`[name="schedules[${index}].endTime"]`);
                            let $town = $copiedCard.find(`[name="schedules[${index}].town"]`);
                            let $address = $copiedCard.find(`[name="schedules[${index}].address"]`);

                            $id.val(schedule.id);
                            schedule.days.forEach(function (day) {
                                $days.filter(`[value="${day}"]`).prop('checked', true);
                            });
                            $startTime.val(schedule.startTime);
                            $endTime.val(schedule.endTime);
                            $town.val(schedule.town).change();
                            $address.val(schedule.address);

                            // 將新的卡片附加到容器中
                            $schedulesDiv.parent().find('.more-schedule').before($copiedCard);
                        }
                    });
                } else {
                    let $id = $schedulesDiv.find('[name="schedules[0].id"]');
                    let $days = $schedulesDiv.find('[name="schedules[0].days"]');
                    let $startTime = $schedulesDiv.find('[name="schedules[0].startTime"]');
                    let $endTime = $schedulesDiv.find('[name="schedules[0].endTime"]');
                    let $town = $schedulesDiv.find('[name="schedules[0].town"]');
                    let $address = $schedulesDiv.find('[name="schedules[0].address"]');
                    $id.val(activity.schedules[0].id);
                    activity.schedules[0].days.forEach(function (day) {
                        $days.filter(`[value="${day}"]`).prop('checked', true);
                    });
                    $startTime.val(activity.schedules[0].startTime);
                    $endTime.val(activity.schedules[0].endTime);
                    $town.val(activity.schedules[0].town).change();
                    $address.val(activity.schedules[0].address);
                }
            }
        }
    })
    $modal.modal({
        backdrop: 'static' // 不允許點旁邊進行關閉
    }).modal('show');
}

// 活動-執行編輯
let activityUpdate = function () {
    $("#activity-update-button").click(function (event) {
        event.preventDefault(); // 停止submit預設動作
        let $activityForm = $('#activity-form');
        let $activityId = $activityForm.find('[name="id"]').val();
        if (!$activityForm.valid()) { // 驗證表單
            return false;
        } else {
            CKEDITOR.instances[preCKEDITOR_InstanceId].updateElement(); // 手動將CKEDITOR的值塞進textarea
            let formData = $activityForm.serialize();
            let activityRow = $('#activity-table tbody').find(`[data-id="${$activityId}"]`);
            $.ajax({
                url: com.tist.BASE_URL + '/admin/project-plus-base/activity-update',
                type: 'POST',
                data: formData,
                success:
                    function (activity) {
                        if (activity) {
                            activityRow.find('.taName').text(activity.name);
                            activityRow.find('.tdStartDate').text(convertToROCDate(activity.startDate));
                            activityRow.find('.tdEndDate').text(convertToROCDate(activity.endDate));
                            activityRow.find('.tdTimeString').html(activity.activityTimeString);
                            activityRow.find('.tdType').text(activity.mainType.name + '(' + activity.subType.name + ')');
                            activityRow.find('.tdInstructor').text(activity.instructor);
                            activityRow.find('.tdCapacity').text(activity.capacity);
                            activityRow.find('.tdIntroduction').text(activity.introduction);
                            $('#activity-modal').modal('hide');
                            com.tist.util.AlertDialog.confirm('提示訊息', '編輯成功');
                        }
                    },
                error: function () {
                    $('#activity-modal').modal('hide');
                }
            });
        }
    });
}

// 初始化活動表單
let preCKEDITOR_InstanceId;
let initActivityModal = function ($modal) {
    if (preCKEDITOR_InstanceId) {
        CKEDITOR.instances[preCKEDITOR_InstanceId].destroy(); // 點擊第二次新增後的前一個CKEDITOR實例刪除
    }
    let activityFormContainer = $modal.find('#activity-form-container');
    activityFormContainer.empty(); // 先清空
    let $formTemplate = $('#activity-form-template');
    let $clonedForm = $formTemplate.clone(true); // 需先清空，再進行複製，因為複製前會存在兩個同id元素

    // CKEDITOR
    $clonedForm.find('[name="introductionDetail"]').each(function (index, element) {
        let $textarea = $(element);
        let newId = 'editor-' + Date.now() + '-' + index;
        $textarea.attr('id', newId);
        setTimeout(() => {
            CKEDITOR.replace(newId);
        }, 0);
        preCKEDITOR_InstanceId = newId;
    })

    // 在還沒放進html前進行初始化
    activityInitType($clonedForm); // 主次類型
    communityCenterSetting($clonedForm); // 區民活動中心
    moreSchedule($clonedForm); // 新增一筆
    initializeDatepickerTW($clonedForm.find('input.datepickerTW').removeClass('hasDatepicker')); // 日期欄位

    activityFormContainer.append($clonedForm.show());

    // 放進html後初始化
    deleteSchedule($clonedForm); // 刪除一筆
    com.tist.util.CrudHelper.initValidator('#activity-form'); // 表單驗證初始化
    let dynamicAddressHelper = new com.tist.util.AddressHelper({
        city: {
            target: ".tist-city-combo-1",
            tip: "請選擇縣市",
            next: ".tist-town-combo-1",
            search: "parentId"
        },
        town: {
            target: ".tist-town-combo-1",
            tip: "請選擇鄉鎮",
            next: ".tist-village-combo-1",
            search: "parentId"
        },
        village: {
            target: ".tist-village-combo-1",
            tip: "請選擇村里",
            search: "parentId"
        }
    }); // 地址
    dynamicAddressHelper.init();
}

// 活動主子類型初始化
let activityInitType = function ($clonedForm) {
    let $subType = $clonedForm.find('.subType');
    let $mainType = $clonedForm.find('.mainType');
    $subType.find("option").each(function () {
        let optionText = $(this).text();
        if (optionText !== "請選擇") {
            $(this).hide();
        }
    });
    $mainType.on("change", function () {
        let text = $(this).find("option:selected").text();
        $subType.val("");

        function toggleOptions(visibleIndexes) {
            $subType.find("option").each(function (index) {
                if (visibleIndexes.includes(index)) {
                    $(this).show();
                } else {
                    $(this).hide();
                }
            });
        }

        if (text === "請選擇") {
            toggleOptions([0]);
        } else if (text === "共餐") {
            toggleOptions([1, 2]);
        } else if (text === "開放時段") {
            toggleOptions([3]);
        } else if (text === "活動") {
            toggleOptions([...Array($subType.find("option").length).keys()].slice(4));
        }
    })
}

// 活動社區初始化
let communityCenterSetting = function ($clonedForm) {
    $clonedForm.find(".addressSelect").find("option").each(function () {
        let optionText = $(this).text();
        if (optionText !== "請選擇") {
            $(this).hide();
        }
    });
    $clonedForm.find(".townSelect").on('change', function (event) {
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
    });
}

// 活動-新增一筆"每周時間"
let moreSchedule = function ($clonedForm) {
    $clonedForm.find(".more-schedule").each(function () {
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
    });
}

// 活動-刪除一筆"每周時間"
let deleteSchedule = function () {
    $(document).on('click', '.delete-schedule', function (event) {
        event.preventDefault();
        let $this = $(this);
        // 移除已經綁定的事件處理器，防止重複綁定
        $(document).off('click', '.delete-schedule');
        com.tist.util.ModalDialog.confirmDelete(function () {
            $this.parent().siblings(":hidden[name$='deleted']").val("true");
            let requiredElements = $this.closest(".row").find("[required]");
            requiredElements.each(function () {
                $(this).prop("required", false);
            });
            $this.closest("div.card").hide();
        });
    });
}

// 活動-執行刪除
let activityDelete = function (event, id) {
    event.preventDefault();
    let button = event.target;
    com.tist.util.ModalDialog.confirmDelete(function () {
        let url = com.tist.BASE_URL + '/admin/project-plus-base/activity-delete/' + id;
        $.getJSON(url, function (result) {
            if (result) {
                $(button).closest("tr").remove();
                com.tist.util.AlertDialog.confirm("提示訊息", "刪除成功");
            }
        });
    });
}

// ISO日期轉換成民國
function convertToROCDate(isoDate) {
    if (!isoDate) { // 上年度帶入的活動預設是null
        return '';
    }
    // 將 ISO 格式的日期轉換為 Date 物件
    const date = new Date(isoDate);
    // 計算民國年
    const rocYear = date.getFullYear() - 1911;
    // 取得月份和日期，月份需加 1 (JavaScript 的月份從 0 開始)
    const month = String(date.getMonth() + 1).padStart(2, '0');
    const day = String(date.getDate()).padStart(2, '0');
    // 組合成 "民國年/月/日" 格式
    return `${rocYear}/${month}/${day}`;
}

// 新增人員
let addPerson = function (projectId) {
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-plus-base/learning-person-save/" + projectId,
        method: "GET",
        dataType: 'text',
        success: function (personId) {
            addPersonRow(personId);
        }
    });

    function addPersonRow(personId) {
        let $personTemplate = $('#person-template').prop('content');
        let $personCopy = $($personTemplate).find('tr').clone();
        let currentIndex = $('#person-table tbody tr').length;
        let $personTable = $('#person-table');
        $personCopy.find('[name]').each(function () {
            let name = $(this).attr('name');
            if (name) {
                name = name
                    .replace(/^personsTemp/, 'persons') // 更換模板中的名稱
                    .replace(/\d+/, currentIndex); // 取代index
                $(this).attr('name', name)
            }
            if (name.includes("].id")) {
                $(this).val(personId);
            }
        });
        $personTable.find('tbody').append($personCopy);
    }
}

// 刪除人員
let deletedPerson = function (button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        row.find("input[name*='.deleted']").val('true');
        row.hide();
    });
}

// 經費概算-加值一般業務費-新增一筆
let addBusinessPlusPrice = function (projectId) {
    let $selectOption = $('.business-plus-price-select option:selected');
    let businessVal = $selectOption.val();
    let businessName = $selectOption.text();
    let $errorMsg = $('#business-plus-price-error');
    if (businessVal && businessVal !== "") {
        $errorMsg.text("");
    } else {
        $errorMsg.text("請選擇一個項目，再次點擊新增一筆");
        return;
    }

    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-plus-base/learning-budget-save/" + projectId + "/" + businessName + "/" + businessVal,
        method: "GET",
        success: function (budget) {
            addBudgetRow(budget);
        }
    });

    function addBudgetRow(budget) {
        let $budgetTemplate = $('#budget-template').prop('content');
        let $budgetCopy = $($budgetTemplate).find('tr').clone();
        let currentIndex = $('#business-plus-budget-table tbody tr').length;
        let $businessPlusBudgeTable = $('#business-plus-budget-table');
        $budgetCopy.find('[name]').each(function () {
            let name = $(this).attr('name');
            if (name) {
                name = name
                    .replace(/^budgetTemps/, 'projectBudgets') // 更換模板中的名稱
                    .replace(/\d+/, currentIndex); // 取代index
                $(this).attr('name', name)
            }
            if (name.includes("].id")) { // 必須有"]"，不然會連equipmentPrice.id也算進去
                $(this).val(budget.id);
            }
            // .unit .unitPrice
            if (name.includes(".unit") && !name.includes("Price")) {
                $(this).val(budget.unit.id);
            }
            if (name.includes(".budgetName")) {
                $(this).attr("type", "hidden");
                $(this).val(businessName);
                $(this).parent().append(businessName);
            }
            if (name.includes(".note")) {
                $(this).attr('required', false);
            }
        });
        $businessPlusBudgeTable.find('tbody').append($budgetCopy);
    }
}

// 經費概算-設施設備費-刪除一筆
let budgetDelete = function (button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        row.find("input[name*='.deleted']").val('true');
        row.find("input").each(function () {
            $(this).prop("required", false);
        });
        row.hide();
        calBudget('business-plus-budget-table');
    });
}

// 申請經費總額初始化
let initBudgetById = function (tableId) {
    calBudget(tableId);
    $(document).on("input",
        `#${tableId} [name*='amount'], ` +
        `#${tableId} [name*='unitPrice'], ` +
        `#${tableId} [name*='applyFunding']`,
        function () {
            calBudget(tableId);
        });
}

// 預算的核心計算邏輯
let calBudget = function (tableId) {
    let total = 0;
    $(`#${tableId} tbody tr`).each(function () {
        const $tr = $(this);
        const isDeleted = $tr.find("[name*='deleted']").val();
        if (isDeleted === "true") {
            return; // 跳過
        }
        const amount = parseInt($tr.find("[name*='amount']").val().replace(/,/g, "")) || 0; // 數量
        const unitPrice = parseInt($tr.find("[name*='unitPrice']").val().replace(/,/g, "")) || 0; // 單價
        const applyFunding = parseInt($tr.find("[name*='applyFunding']").val().replace(/,/g, "")) || 0; // 申請經費
        const budgetNumber = amount * unitPrice; // 預算數
        const selfFunding = budgetNumber - applyFunding; // 自籌經費
        $tr.find("td:nth-of-type(5)").text(budgetNumber.toLocaleString());
        $tr.find("td:nth-of-type(7)").text(selfFunding.toLocaleString());
        total += applyFunding;
    });
    $(`#${tableId}-sum`).text(total.toLocaleString());
}

let initButtonAction = function () {
    let comeFrom = $('#come-from').val();
    // 暫存
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-plus-base/learning-temp-update/' + comeFrom;
        $form.find('[required]').each(function () {
            $(this).removeAttr('required'); // 暫存移除所有必填屬性
        })
        $form.attr('action', url);
        $form.submit();
    });

    // 送出申請
    $('#update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        $form.find("input[name*='.file']").each(function () {
            let $input = $(this);
            let $fileSpan = $input.siblings(".fileupload-new"); // 找到同一層的 "選擇檔案"
            if ($fileSpan.attr('style')) { // 有style屬性則移除
                $input.removeAttr('required'); // 移除檔案必填屬性
            }
        });
        let url = com.tist.BASE_URL + '/admin/project-plus-base/learning-update/' + comeFrom;
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            $form.attr('action', url);
            $form.submit();
        });
    });
}