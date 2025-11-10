$(function () {
    activitySave();
    activityUpdate();
    initBudgetById('equipment-budget-table');
    initBudgetById('food-budget-table');
    initBudgetById('volunteer-budget-table');
    initButtonAction();
    let projectStatus = $('input[name="projectStatus"]').val();
    com.tist.util.AutoTempUpdate('form1', projectStatus === "暫存", '/admin/project-of-learning/ajax-temp-update');
});

// 新增一筆服務村里，主要 + 其他
let addServiceTownAndVillage = function (tableId, projectId, type) {
    $.ajax({
        url: com.tist.BASE_URL + '/admin/project-of-learning/service-town-and-village-save/' + projectId + '/' + type,
        type: 'GET',
        dataType: 'text',
        success: function (response) {
            let newId = response;
            let lastRow = $(`#${tableId} tbody tr:last-child`);
            let lastIndex = lastRow.find("select[name*='ServiceTownAndVillages']").attr("name").match(/\d+/); // Service S記得大寫
            let newIndex = parseInt(lastIndex[0]) + 1;
            let newRow = lastRow.clone(true);
            let deleteButtonHtml = `
                <button type="button" class="btn btn-danger" onclick="deleteServiceTownAndVillage(this, '${type}')">
                <i class="fa-solid fa-delete-right fa-fw ms-1"></i>刪除
                </button>
                `;
            // 更新 input 和 select 元素
            newRow.find('input, select').each(function () {
                let $this = $(this);
                let name = $this.attr('name');
                let id = $this.attr('id');
                if (name) {
                    $this.attr("name", name.replace(/\d+/, newIndex));
                }
                if (id) {
                    $this.attr("id", id.replace(/\d+/, newIndex));
                }
                if ($this.is('input')) {
                    // 如果是 input，處理其值
                    let name = $this.attr('name');
                    if (name && name.includes(".id")) {
                        $this.val(newId);  // 設置 id 欄位的值
                    } else {
                        $this.val("");  // 清空其他欄位的值
                    }
                    // 假設某些 input 元素需要設定 deleted=false
                    if (name && name.includes("deleted")) {
                        $this.val("false");  // 設定 deleted 欄位為 false
                    }
                } else {
                    // 清空 select 欄位的值
                    $this.val("");
                    $this.prop("required", true); // 上一筆如果是刪除，需要恢復必填
                }
            });
            // 第一列沒有刪除要加上按鈕
            if (parseInt(lastIndex[0]) === 0) {
                newRow.find('td:last-child').html(deleteButtonHtml);
            }
            // 將新行插入表格
            newRow.show(); // 上一筆如果是刪除，需要恢復顯示
            $(`#${tableId}`).append(newRow);
        }
    });
}

// 刪除一筆服務村里
let deleteServiceTownAndVillage = function (button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        row.find("input[name*='.deleted']").val('true');
        row.find("select").each(function () {
            $(this).prop("required", false);
        });
        row.hide();
    });
}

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
                url: com.tist.BASE_URL + '/admin/project-of-learning/activity-save/' + projectId,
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
        url: com.tist.BASE_URL + "/admin/project-of-learning/activity-edit/" + activityId,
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
                url: com.tist.BASE_URL + '/admin/project-of-learning/activity-update',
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

// 活動-上年度【活動資料】帶入
let importPreYearActivities = function (projectId) {
    com.tist.util.ModalDialog.confirm("提示訊息", "確定要帶入上年度【活動資料】嗎?", function () {
        let activityTable = $('#activity-table tbody');
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-learning/import-pre-year-activity/" + projectId,
            type: "GET",
            success: function (activities) {
                if (activities && activities.length > 0) {
                    activities.forEach(activity => {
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
                    });
                    $('#activity-modal').modal('hide');
                    com.tist.util.AlertDialog.confirm('提示訊息', '帶入成功');
                } else {
                    com.tist.util.AlertDialog.confirm('提示訊息', '無資料可帶入');
                }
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
        let url = com.tist.BASE_URL + '/admin/project-of-time-period/activity-delete/' + id;
        $.getJSON(url, function (result) {
            if (result) {
                $(button).closest("tr").remove();
                com.tist.util.AlertDialog.confirm("提示訊息", "刪除成功");
            }
        });
    });
}

// 經費概算-設施設備費-新增一筆
let addEquipmentPrice = function (projectId) {
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-of-learning/equipment-budget-save/" + projectId,
        method: "GET",
        dataType: 'text',
        success: function (budgetId) {
            addBudgetRow(budgetId);
        }
    });

    function addBudgetRow(budgetId) {
        let $budgetTemplate = $('#budget-template').prop('content');
        let $budgetCopy = $($budgetTemplate).find('tr').clone();
        let currentIndex = $('#equipment-budget-table tbody tr').length;
        let $equipmentBudgeTable = $('#equipment-budget-table');
        $budgetCopy.find('[name]').each(function () {
            let name = $(this).attr('name');
            if (name) {
                name = name
                    .replace(/^budgetTemps/, 'equipmentBudgets') // 更換模板中的名稱
                    .replace(/\d+/, currentIndex); // 取代index
                $(this).attr('name', name)
            }
            if (name.includes("].id")) { // 必須有"]"，不然會連equipmentPrice.id也算進去
                $(this).val(budgetId);
            }
        });
        $equipmentBudgeTable.find('tbody').append($budgetCopy);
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
        calBudget("equipment-budget-table");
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

// 各預算的核心計算邏輯
let calBudget = function (tableId) {
    let subTotal = 0;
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
        subTotal += applyFunding;
    });
    calAllBudgetsTotal(subTotal);
    $(`#${tableId}-sum`).text(subTotal.toLocaleString());
}

// 申請經費總額 設施設備 + 食材 + 志工
let calAllBudgetsTotal = function () {
    let total = 0;
    $('.sub-total').each(function () {
        let isDeleted = $(this).parent().parent().find("[name*='deleted']").val();
        if (isDeleted === "true") {
            return; // 跳過
        }
        total += convertToNumberWithCommas($(this).val());
    });
    $('#all-budget-table-sum').text(total.toLocaleString());
}

// 去除字串中的千分位逗號，並將其轉換為數字
function convertToNumberWithCommas(str) {
    return str ? parseFloat(str.replace(/,/g, '')) : 0;
}

// 選擇附件
let getFiles = function (departmentId) {
    let $fileModal = $('#fileModal');
    let $fileTbody = $fileModal.find('#file-tbody');
    $fileTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-of-learning/get-files/" + departmentId,
        type: "GET",
        success: function (response) {
            if (response && response.length > 0) {
                let rows = "";
                response.forEach(file => {
                    rows += `
                    <tr>
                        <td>
                            <input type="checkbox" class="form-check-input file-checkbox" value="${file.id}">
                        </td>
                        <td>${file.fileTitle}</td>
                        <td>${file.file.name}</td>
                    </tr>
                    `;
                });
                $fileTbody.html(rows);
                $fileModal.modal('show');
            } else {
                com.tist.util.AlertDialog.confirm('提示訊息', '目前無任何附件，請點擊旁邊跳轉至附件管理新增附件');
            }
        }
    })
}

// 勾選附件後，點擊確定
let checkFiles = function (projectId) {
    let $fileModal = $('#fileModal');
    let $fileAttachesTbody = $('#attaches-tbody');
    let selectedIds = [];
    $('.file-checkbox:checked').each(function () {
        selectedIds.push($(this).val());
    });
    if (selectedIds.length > 0) {
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-learning/check-files",
            type: "POST",
            data: {
                selectedIds: selectedIds,
                projectId: projectId
            },
            traditional: true,
            success: function (response) {
                if (response) {
                    let rows = "";
                    let baseUrl = com.tist.BASE_URL;
                    response.forEach(attach => {
                        rows += `
                        <tr>
                            <td>${attach.note}</td>
                            <td>${attach.name}</td>
                            <td>
                                <a type="button" class="btn btn-purple btn-sm"
                                   href="${baseUrl}/admin/attach/${attach.id}"
                                   download="${attach.name}">
                                    <i class="fa-solid fa-download fa-fw me-1"></i>
                                    下載
                                </a>
                                <button type="button" class="btn btn-danger" onclick="deletedFile(this, '${projectId}', '${attach.id}')">
                                    <i class="fa-solid fa-delete-right fa-fw ms-1"></i>刪除
                                </button>
                            </td>
                        </tr>
                    `;
                    });
                    $fileAttachesTbody.append(rows);
                    $fileModal.modal('hide');
                }
            }
        });
    } else {
        $fileModal.modal('hide');
    }
}

// 刪除附件
let deletedFile = function (button, projectId, fileAttachId) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-learning/delete-file/" + projectId + "/" + fileAttachId,
            type: "GET",
            success: function () {
                row.remove();
                com.tist.util.AlertDialog.confirm("提示訊息", "刪除成功");
            }
        });
    });
}

let initButtonAction = function () {
    // 暫存
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-learning/temp-update';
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
        let url = com.tist.BASE_URL + '/admin/project-of-learning/update';
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            $form.attr('action', url);
            $form.submit();
        });
    });
}