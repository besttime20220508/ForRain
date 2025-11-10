$(function () {
    $('input[name=isCityOwnedPlace]').change(changeCityOwnedPlace).change();
    $('select[name=groupKind]').change(changeGroupKind).change();
    $('select[name=establishLicenseAgency]').change(changeEstablishLicenseAgency).change();
    $('select[name=pointProperty]').change(changePointProperty).change();
    changeServiceProjects(true);
    $('input[name=serviceProjects]').change(function () {
        changeServiceProjects(false);
    });
    activitySave();
    activityUpdate();
    initMonthTypesChange();
    initBudgetById('equipment-budget-table', false, false);
    initBusinessBudgetById('business-budget-table', true, true);
    initBudgetById('employer-budget-table', true, false);
    initBudgetById('house-budget-table', true, true);
    initPersonBudgetById('person-budget-table');
    initDisabilityBudget();
    initButtonAction();
    let projectStatus = $('input[name="projectStatus"]').val();
    com.tist.util.AutoTempUpdate('form1', projectStatus === "暫存", '/admin/project-of-time-period/ajax-temp-update');

    $('input[name="serviceProjects"]').on('change', function () {
        calBusinessTotal('business-budget-table', true, true);
    });
});

// 是否為市有房地
let changeCityOwnedPlace = function () {
    calBusinessTotal('business-budget-table', true, true);
    calTotal('house-budget-table', true, true);
}

// 團體性質
let changeGroupKind = function () {
    let selectValue = $('select[name=groupKind] option:selected').text();
    let otherDescDom = $('input[name=groupKindOtherDesc]');
    let establishRegisterDateDom = $('input[name=establishRegisterDate]');
    let establishRegisterDateLabelDom = $('label[for=establishRegisterDate]');
    if (selectValue === '其他' || selectValue === '其它') {
        otherDescDom.val('');
        otherDescDom.show();
    } else {
        otherDescDom.val('');
        otherDescDom.hide();
    }
    if (selectValue === '村里辦公處') {
        establishRegisterDateDom.prop('required', false);
        establishRegisterDateLabelDom.removeClass('required');
    } else {
        establishRegisterDateDom.prop('required', true);
        establishRegisterDateLabelDom.addClass('required');
    }
}

// 設立許可機關
let changeEstablishLicenseAgency = function () {
    let selectValue = $('select[name=establishLicenseAgency] option:selected').text();
    let otherDescDom = $('input[name=establishLicenseAgencyOtherDesc]');
    if (selectValue === '其他' || selectValue === '其它') {
        otherDescDom.val('');
        otherDescDom.show();
    } else {
        otherDescDom.val('');
        otherDescDom.hide();
    }
}

// 新增一筆執行日
let addExecutionDay = function (projectId) {
    $.ajax({
        url: com.tist.BASE_URL + '/admin/project-of-time-period/execution-day-save/' + projectId,
        type: 'GET',
        dataType: 'text',
        success: function (response) {
            let executionDayId = response;
            let lastRow = $("#execution-days-table tbody tr:last-child");
            let lastIndex = lastRow.find("input[name*='executionDays']").attr("name").match(/\d+/);
            let newIndex = parseInt(lastIndex[0]) + 1;
            let newRow = lastRow.clone();
            let deleteButtonHtml = '' +
                '<button type="button" class="btn btn-outline-danger btn-sm" onclick="deleteExecutionDay(this)">' +
                '<i class="fa-solid fa-ban fa-fw me-1"></i>刪除' +
                '</button>';
            newRow.find('input').each(function () {
                let name = $(this).attr('name');
                if (name) {
                    $(this).attr("name", name.replace(/\d+/, newIndex));
                }
                let id = $(this).attr('id');
                if (id) {
                    $(this).attr("id", name.replace(/\d+/, newIndex));
                }
                // 如果是隱藏欄位 id，設定回傳的新 id
                if (name && name.includes(".id")) {
                    $(this).val(executionDayId);
                } else if (name && !name.includes("project")) { // 除project外都清空
                    $(this).val("");
                }
                // 假設某些 input 元素需要設定 deleted=false
                if (name && name.includes("deleted")) {
                    $(this).val("false");  // 設定 deleted 欄位為 false
                }
            });
            // 第一列沒有刪除要加上按鈕
            if (parseInt(lastIndex[0]) === 0) {
                newRow.find('td:last-child').html(deleteButtonHtml);
            }
            // 上一筆如果是刪除，需要恢復必填
            newRow.find("input:not([type='hidden'])").each(function () {
                $(this).prop("required", true);
            })
            // 將新行插入表格
            newRow.show(); // 上一筆如果是刪除，需要恢復顯示
            $("#execution-days-table").append(newRow);
            // 新元素日曆初始化
            initializeDatepickerTW(newRow.find('input.datepickerTW').removeClass('hasDatepicker'));
        }
    });
}

// 刪除一筆執行日
let deleteExecutionDay = function (button) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        row.find("input[name*='.deleted']").val('true');
        row.find("input:not([type='hidden'])").each(function () {
            $(this).prop("required", false);
        });
        row.hide();
    });
}

// 據點空間屬性
let changePointProperty = function () {
    let selectValue = $('select[name=pointProperty] option:selected').text();
    let otherDescDom = $('input[name=pointPropertyOtherDesc]');
    otherDescDom.val('').toggle(selectValue === '其他' || selectValue === '其它');
}

// 新增一筆服務村里
let addServiceTownAndVillage = function (projectId) {
    $.ajax({
        url: com.tist.BASE_URL + '/admin/project-of-time-period/service-town-and-village-save/' + projectId,
        type: 'GET',
        dataType: 'text',
        success: function (response) {
            let newId = response;
            let lastRow = $("#stv-table tbody tr:last-child");
            let lastIndex = lastRow.find("select[name*='serviceTownAndVillages']").attr("name").match(/\d+/);
            let newIndex = parseInt(lastIndex[0]) + 1;
            let newRow = lastRow.clone(true);
            let deleteButtonHtml = '' +
                '<button type="button" class="btn btn-danger" onclick="deleteServiceTownAndVillage(this)">' +
                '<i class="fa-solid fa-delete-right fa-fw ms-1"></i>刪除' +
                '</button>';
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
            $("#stv-table").append(newRow);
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

// 服務項目 與 餐飲服務提供方式、餐飲提供類型、餐飲服務收費方式、餐飲來源邏輯
let changeServiceProjects = function (firstInit) {
    let valueToCheck = "餐飲服務";
    let $mealAndDrinkSupplyWays = $('input[name="mealAndDrinkSupplyWays"]'); // 餐飲提供方式
    let $mealAndDrinkSupplyTypes = $('input[name="mealAndDrinkSupplyTypes"]'); // 餐飲提供類型
    let mealServiceChargeWay = $('input[name="mealServiceChargeWay"]'); // 餐飲服務收費方式
    let mealSource = $('textarea[name="mealSource"]'); // 餐飲來源
    if ($('input[name="serviceProjects"][value="' + valueToCheck + '"]').is(':checked')) {
        $mealAndDrinkSupplyWays.each(function () {
            if ($(this).val() === "未提供餐飲服務") {
                $(this).prop('checked', false).prop('disabled', true);
            } else {
                if (!firstInit) {
                    $(this).prop('checked', false).prop('disabled', false);
                }
            }
        });
        $mealAndDrinkSupplyTypes.each(function () {
            if ($(this).val() === "未提供餐飲服務") {
                $(this).prop('checked', false).prop('disabled', true);
            } else {
                if (!firstInit) {
                    $(this).prop('checked', false).prop('disabled', false);
                }
            }
        });
        if (!firstInit) {
            mealServiceChargeWay.val('');
            mealSource.val('');
        }
    } else {
        $mealAndDrinkSupplyWays.each(function () {
            if ($(this).val() !== "未提供餐飲服務") {
                $(this).prop('checked', false).prop('disabled', true);
            } else {
                $(this).prop('checked', true).prop('disabled', false);
            }
        });
        $mealAndDrinkSupplyTypes.each(function () {
            if ($(this).val() !== "未提供餐飲服務") {
                $(this).prop('checked', false).prop('disabled', true);
            } else {
                $(this).prop('checked', true).prop('disabled', false);
            }
        });
        mealServiceChargeWay.val('未提供餐飲服務');
        mealSource.val('未提供餐飲服務');
    }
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
                url: com.tist.BASE_URL + '/admin/project-of-time-period/activity-save/' + projectId,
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
        url: com.tist.BASE_URL + "/admin/project-of-time-period/activity-edit/" + activityId,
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
                url: com.tist.BASE_URL + '/admin/project-of-time-period/activity-update',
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
            url: com.tist.BASE_URL + "/admin/project-of-time-period/import-pre-year-activity/" + projectId,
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

// 辦理月份勾選，重新計算經費
let initMonthTypesChange = function () {
    $('input[name="monthTypes"]').on('change', function () {
        calBusinessTotal('business-budget-table', true, true);
        calTotal('employer-budget-table', true, false);
        calTotal('house-budget-table', true, true);
        calPersonTotal('person-budget-table');
    })
}

// 經費概算-初始化通用模板，除人事費
let initBudgetById = function (tableId, isCalMonth, isCalCityOwnedPlace) {
    calTotal(tableId, isCalMonth, isCalCityOwnedPlace);
    $(document).on("input",
        `#${tableId} [name*='amount'], ` +
        `#${tableId} [name*='unitPrice'], ` +
        `#${tableId} [name*='applyFunding']`,
        function () {
            calTotal(tableId, isCalMonth, isCalCityOwnedPlace);
        });
}

let initBusinessBudgetById = function (tableId, isCalMonth, isCalCityOwnedPlace) {
    calBusinessTotal(tableId, isCalMonth, isCalCityOwnedPlace);
    $(document).on("input",
        `#${tableId} [name*='amount'], ` +
        `#${tableId} [name*='unitPrice'], ` +
        `#${tableId} [name*='applyFunding']`,
        function () {
            calBusinessTotal(tableId, isCalMonth, isCalCityOwnedPlace);
        });
}

// 經費概算-初始化人事經費
let initPersonBudgetById = function (tableId) {
    calPersonTotal(tableId);
    $(document).on("input",
        `#${tableId} [name*='amount'], ` +
        `#${tableId} [name*='unitPrice'], ` +
        `#${tableId} [name*='applyFunding']`,
        function () {
            calPersonTotal(tableId);
        });
}

// 計算經費通用邏輯核心，除人事費
function calTotal(tableId, isCalMonth, isCalCityOwnedPlace) {
    let total = 0;
    let $limit = $(`#${tableId}-limit`); // 頁面上顯示的上限，可能要經過月份數處理
    let $realLimit = $(`#${tableId}-real-limit`); // 資料庫提供的上限，隱藏欄位
    let isCityOwnedPlace = $('input[name="isCityOwnedPlace"]:checked').val(); // 是否為市有房地
    let tempLimit;

    // 雇主應負擔保費，因為時段關係可能會被移除，提早判斷結束
    // 設備費不用判斷
    if ($realLimit.length === 0 && tableId !== 'equipment-budget-table') {
        return;
    }

    if (isCalMonth) { // 有加入計算月份數
        let countMonthNumber = $('input[name="monthTypes"]:checked').length;
        let realLimit = parseInt($realLimit.val().replace(/,/g, ""));
        tempLimit = realLimit * (countMonthNumber / 12); // 計算月份數比例
        $limit.text(Math.floor(tempLimit).toLocaleString(undefined)); // 無條件捨去小數，比例計算完後，設定回上限位置
    } else {
        tempLimit = convertToNumberWithCommas($limit.text());
    }

    let $message = $(`#${tableId}-message`);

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
        $tr.find("td:nth-of-type(5)").text(budgetNumber.toLocaleString(undefined));
        $tr.find("td:nth-of-type(7)").text(selfFunding.toLocaleString(undefined));
        total += applyFunding;
    });

    $(`#${tableId}-sum`).text(total.toLocaleString(undefined));

    if (isCalCityOwnedPlace && isCityOwnedPlace === "true") { // 是否為市有房地邏輯
        $message.hide();
        $(`#${tableId}-limit-tr`).hide();
    } else {
        total > tempLimit ? $message.show() : $message.hide();
        $(`#${tableId}-limit-tr`).show();
    }
}

// 計算經費邏輯 計算業務費
function calBusinessTotal(tableId, isCalMonth, isCalCityOwnedPlace) {
    let total = 0;
    let $limit = $(`#${tableId}-limit`); // 頁面上顯示的上限，可能要經過月份數處理
    let $realLimit = $(`#${tableId}-real-limit`); // 資料庫提供的上限，隱藏欄位
    let $realLimitNoFood = $(`#${tableId}-real-limit-no-food`); // 資料庫提供的上限，隱藏欄位
    let isCityOwnedPlace = $('input[name="isCityOwnedPlace"]:checked').val(); // 是否為市有房地
    let tempLimit;

    if ($('input[name="serviceProjects"][value="餐飲服務"]').is(':checked') || $realLimitNoFood.val() === "0") {
    } else {
        $realLimit = $realLimitNoFood
    }

    if (isCalMonth) { // 有加入計算月份數
        let countMonthNumber = $('input[name="monthTypes"]:checked').length;
        let realLimit = parseInt($realLimit.val().replace(/,/g, ""));
        tempLimit = realLimit * (countMonthNumber / 12); // 計算月份數比例
        $limit.text(Math.floor(tempLimit).toLocaleString(undefined)); // 無條件捨去小數，比例計算完後，設定回上限位置
    } else {
        tempLimit = convertToNumberWithCommas($limit.text());
    }

    let $message = $(`#${tableId}-message`);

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
        $tr.find("td:nth-of-type(5)").text(budgetNumber.toLocaleString(undefined));
        $tr.find("td:nth-of-type(7)").text(selfFunding.toLocaleString(undefined));
        total += applyFunding;
    });

    $(`#${tableId}-sum`).text(total.toLocaleString(undefined));

    if (isCalCityOwnedPlace && isCityOwnedPlace === "true") { // 是否為市有房地邏輯
        $message.hide();
        $(`#${tableId}-limit-tr`).hide();
    } else {
        total > tempLimit ? $message.show() : $message.hide();
        $(`#${tableId}-limit-tr`).show();
    }
}

// 計算人事經費邏輯核心
function calPersonTotal(tableId) {
    let totalFull;
    let totalPart;
    let countMonthNumber = $('input[name="monthTypes"]:checked').length;
    let $limitRealFull = $(`#${tableId}-real-limit-full`); // "專職" 上限
    let $limitRealPartPart = $(`#${tableId}-real-limit-part-part`); // 只有 "兼職" 的 "兼職上限"
    let $limitRealPartFull = $(`#${tableId}-real-limit-part-full`); // 有存在 "專職" 的 "兼職上限"
    let $messageFull = $(`#${tableId}-message-full`); // "專職" 上限訊息
    let $messagePart = $(`#${tableId}-message-part`); // "兼職" 上限訊息

    // 因為時段關係可能會被移除，提早判斷結束
    if ($limitRealFull.length === 0 &&
        $limitRealPartPart.length === 0 &&
        $limitRealPartFull.length === 0) {
        return;
    }

    let $limitFull = $(`#${tableId}-limit-full`); // 頁面上 "專職經費上限" 數值
    let $limitPart = $(`#${tableId}-limit-part`); // 頁面上 "兼職經費上限" 數值

    let limitFull = convertToNumberWithCommas($limitRealFull.val().replace(/,/g, "")) * (countMonthNumber / 12);
    let limitPartPartValue = $limitRealPartPart.val().replace(/,/g, "");
    let limitPartPart = convertToNumberWithCommas(limitPartPartValue) * (countMonthNumber / 12);
    let limitPartFullValue = $limitRealPartFull.val().replace(/,/g, "");
    if (limitPartFullValue === '' || limitPartFullValue === '0') {
        limitPartFullValue = limitPartPartValue; // 如果設定檔沒有填寫"已申請專職人事費者"，甚至是該時段沒有該欄位，上限要同PartPart
    }
    let limitPartFull = convertToNumberWithCommas(limitPartFullValue) * (countMonthNumber / 12);

    let $personTable = $('#person-table tbody tr');
    let isNoPerson = $personTable.length === 0;
    let $fullTr = $(`.${tableId}-full-tr`);
    let $partTr = $(`.${tableId}-part-tr`);
    let haveBothPersonType = false; // 預設兩種職都沒有
    let haveFullPerson = false; // 預設無 "專職"
    let havePartPerson = false; // 預設無 "兼職"
    if (isNoPerson) { // 根本沒選人
        fullTrHide(true);
        partTrHide(true);
    } else {
        let onlyFullPerson = true; // 人員申請表只有專職
        let onlyPartPerson = true; // 人員申請表只有兼職
        $personTable.each(function () {
            const cellText = $(this).find("td:nth-of-type(2)").text().trim();
            if (cellText !== "專職") {
                onlyFullPerson = false; // 一旦有不是 "專職" 的資料
            }
            if (cellText !== "兼職") {
                onlyPartPerson = false; // 一旦有不是 "兼職" 的資料
            }
        });

        if (onlyFullPerson) {
            haveFullPerson = true;
            fullTrHide(false);
            partTrHide(true);
        } else if (onlyPartPerson) {
            havePartPerson = true;
            fullTrHide(true);
            partTrHide(false);
        } else if (!onlyFullPerson && !onlyPartPerson) { // 同時存在 "專職" + "兼職"
            haveBothPersonType = true;
            haveFullPerson = true;
            havePartPerson = true;
            fullTrHide(false);
            partTrHide(false);
        }
    }

    function fullTrHide(setHide) {
        $fullTr.each(function () {
            if (setHide) {
                $(this).hide();
                $(this).find('td input').removeAttr('required');
            } else {
                $(this).show();
                $(this).find('td input:not([name*=".note"])').attr('required', 'required');
            }
        });
    }

    function partTrHide(setHide) {
        $partTr.each(function () {
            if (setHide) {
                $(this).hide();
                $(this).find('td input').removeAttr('required');
            } else {
                $(this).show();
                $(this).find('td input:not([name*=".note"])').attr('required', 'required');
            }
        });
    }

    $limitFull.text(Math.floor(limitFull).toLocaleString(undefined));
    $limitPart.text(Math.floor((haveBothPersonType ? limitPartFull : limitPartPart)).toLocaleString(undefined));

    const $trFull = $(`#${tableId} tbody tr:nth-of-type(1)`); // 第一列 "專職"
    const amountFull = parseInt($trFull.find("[name*='amount']").val().replace(/,/g, "")) || 0;
    const unitPriceFull = parseInt($trFull.find("[name*='unitPrice']").val().replace(/,/g, "")) || 0;
    const applyFundingFull = parseInt($trFull.find("[name*='applyFunding']").val().replace(/,/g, "")) || 0;
    const budgetNumberFull = amountFull * unitPriceFull;
    const selfFundingFull = budgetNumberFull - applyFundingFull;
    $trFull.find("td:nth-of-type(5)").text(budgetNumberFull.toLocaleString(undefined));
    $trFull.find("td:nth-of-type(7)").text(selfFundingFull.toLocaleString(undefined));
    totalFull = applyFundingFull;
    $(`#${tableId}-sum-full`).text(totalFull.toLocaleString(undefined));
    if (totalFull > limitFull && haveFullPerson) {
        $messageFull.show();
    } else {
        $messageFull.hide();
    }

    const $trPart = $(`#${tableId} tbody tr:nth-of-type(2)`); // 第二列 "兼職"
    const amountPart = parseInt($trPart.find("[name*='amount']").val().replace(/,/g, "")) || 0;
    const unitPricePart = parseInt($trPart.find("[name*='unitPrice']").val().replace(/,/g, "")) || 0;
    const applyFundingPart = parseInt($trPart.find("[name*='applyFunding']").val().replace(/,/g, "")) || 0;
    const budgetNumberPart = amountPart * unitPricePart;
    const selfFundingPart = budgetNumberPart - applyFundingPart;
    $trPart.find("td:nth-of-type(5)").text(budgetNumberPart.toLocaleString(undefined));
    $trPart.find("td:nth-of-type(7)").text(selfFundingPart.toLocaleString(undefined));
    totalPart = applyFundingPart;
    $(`#${tableId}-sum-part`).text(totalPart.toLocaleString(undefined));
    if (totalPart > (haveBothPersonType ? limitPartFull : limitPartPart) && havePartPerson) {
        $messagePart.show();
    } else {
        $messagePart.hide();
    }
}

// 去除字串中的千分位逗號，並將其轉換為數字
function convertToNumberWithCommas(str) {
    return str ? parseFloat(str.replace(/,/g, '')) : 0;
}

// 初始化 經費概算-預防延緩失能
let initDisabilityBudget = function () {
    $('select[name="expectedIssueNumber"]').on('change', function () {
        let selectExpectedIssueNumber = $(this).find('option:selected').index() - 1; // 選擇的期數
        let issueNumber = selectExpectedIssueNumber > 0 ? selectExpectedIssueNumber : 0; // 最終期數
        $('#expectedIssueNumberTemp').text(issueNumber);
        let disabilityPrice = convertToNumberWithCommas($('#disabilityPrice').val()); // 每期金額
        $('#disabilityAmount').text((issueNumber * disabilityPrice).toLocaleString(undefined));
    }).change();
}

// 經費概算-設施設備費-新增一筆
let addEquipmentPrice = function (projectId) {

    let $selectOption = $('.equipment-price-select option:selected');
    let equipmentId = $selectOption.val();
    let equipmentName = $selectOption.text();
    let $errorMsg = $('#equipment-price-error');
    if (equipmentId && equipmentId !== "") {
        $errorMsg.text("");
    } else {
        $errorMsg.text("請選擇一個項目，再次點擊新增一筆");
        return;
    }

    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-of-time-period/equipment-budget-save/" + projectId + "/" + equipmentId,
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
            if (name.includes(".id")) {
                $(this).val(budgetId);
            }
            if (name.includes(".equipmentPrice.id")) {
                $(this).val(equipmentId);
            }
            if (name.includes(".budgetName")) {
                if (equipmentName !== "其他") {
                    $(this).attr("type", "hidden");
                    $(this).val(equipmentName);
                    $(this).parent().append(equipmentName);
                }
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
        calTotal("equipment-budget-table", false, false);
    });
}

// 選擇人員
let getPersons = function (departmentId, projectId) {
    let $personModal = $('#personModal');
    let $personTbody = $personModal.find('#person-tbody');
    $personTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-of-time-period/get-persons/" + departmentId + "/" + projectId,
        type: "GET",
        success: function (response) {
            if (response && response.length > 0) {
                let rows = "";
                response.forEach(person => {
                    rows += `
                    <tr>
                        <td>
                    `;
                    if (person.isChoice) {
                        rows += '已選擇';
                    } else {
                        rows += `<input type="checkbox" class="form-check-input person-checkbox" value="${person.id}">`;
                    }
                    rows += `
                        </td>
                        <td>${person.communityPersonType.name}</td>
                        <td>${person.name}</td>
                        <td>${person.totalHours}</td>
                    </tr>
                    `;
                });
                $personTbody.html(rows);
                $personModal.modal('show');
            } else {
                com.tist.util.AlertDialog.confirm('提示訊息', '目前無任何人員可帶出，請至人事管理 > 人員列表新增')
            }
        }
    })
}

// 勾選人員後，點擊確定
let checkPersons = function (projectId) {
    let $personModal = $('#personModal');
    let $personTbody = $('#person-table-tbody');
    let selectedIds = [];
    $('.person-checkbox:checked').each(function () {
        selectedIds.push($(this).val());
    });
    if (selectedIds.length > 0) {
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-time-period/check-persons",
            type: "POST",
            data: {
                selectedIds: selectedIds,
                projectId: projectId
            },
            traditional: true,
            success: function (response) {
                if (response) {
                    let rows = "";
                    response.forEach(person => {
                        rows += `
                        <tr>
                            <td>
                                <button type="button" class="btn btn-danger" onclick="deletedPerson(this, '${projectId}', '${person.id}')">
                                    <i class="fa-solid fa-delete-right fa-fw ms-1"></i>刪除
                                </button>
                            </td>
                            <td>${person.typeName}</td>
                            <td>${person.name}</td>
                            <td>${person.totalHours}</td>
                        </tr>
                    `;
                    });
                    $personTbody.html(rows); // 先清空 tbody，再放新資料
                    calPersonTotal('person-budget-table'); // 需要重新計算Budget
                    $personModal.modal('hide');
                }
            }
        });
    } else {
        $personModal.modal('hide');
    }
}

// 刪除人員
let deletedPerson = function (button, projectId, personId) {
    com.tist.util.ModalDialog.confirmDelete(function () {
        let row = $(button).closest('tr');
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-time-period/delete-person/" + projectId + "/" + personId,
            type: "GET",
            success: function () {
                row.remove();
                calPersonTotal('person-budget-table'); // 需要重新計算Budget
                com.tist.util.AlertDialog.confirm("提示訊息", "刪除成功");
            }
        });
    });
}

// 選擇附件
let getFiles = function (departmentId) {
    let $fileModal = $('#fileModal');
    let $fileTbody = $fileModal.find('#file-tbody');
    $fileTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-of-time-period/get-files/" + departmentId,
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
            url: com.tist.BASE_URL + "/admin/project-of-time-period/check-files",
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
            url: com.tist.BASE_URL + "/admin/project-of-time-period/delete-file/" + projectId + "/" + fileAttachId,
            type: "GET",
            success: function () {
                row.remove();
                com.tist.util.AlertDialog.confirm("提示訊息", "刪除成功");
            }
        });
    });
}

let initButtonAction = function () {
    // 防呆如果超過預算上限邏輯
    function validateBudgetMessage() {
        let errorMessages = [];
        let $equipmentBudgetMsg = $('#equipment-budget-table-message');
        let $businessBudgetMsg = $('#business-budget-table-message');
        let $employerBudgetMsg = $('#employer-budget-table-message');
        let $houseBudgetMsg = $('#house-budget-table-message');
        let $personFullBudgetMsg = $('#person-budget-table-message-full');
        let $personPartBudgetMsg = $('#person-budget-table-message-part');
        if ($equipmentBudgetMsg && $equipmentBudgetMsg.is(":visible")) {
            errorMessages.push("經費概算-設施設備費")
        }
        if ($businessBudgetMsg && $businessBudgetMsg.is(":visible")) {
            errorMessages.push("經費概算-業務費")
        }
        if ($employerBudgetMsg && $employerBudgetMsg.is(":visible")) {
            errorMessages.push("經費概算-雇主應負擔保費")
        }
        if ($houseBudgetMsg && $houseBudgetMsg.is(":visible")) {
            errorMessages.push("經費概算-房屋租金")
        }
        if ($personFullBudgetMsg && $personFullBudgetMsg.is(":visible")) {
            errorMessages.push("經費概算-專職人事費")
        }
        if ($personPartBudgetMsg && $personPartBudgetMsg.is(":visible")) {
            errorMessages.push("經費概算-兼職人事費")
        }
        if (errorMessages.length > 0) {
            com.tist.util.AlertDialog.confirm('提示訊息',
                "以下經費超過上限，請調整後再送出申請！<br>" + errorMessages.join("<br>"));
            return false;
        }
        return true;
    }

    // 暫存
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-time-period/temp-update';
        $form.find('[required]').each(function () {
            $(this).removeAttr('required'); // 暫存移除所有必填屬性
        });
        $form.attr('action', url);
        $form.submit();
    });

    // 送出申請
    $('#update-button').click(function (event) {
        event.preventDefault();

        const $form = $('#form1');
        const url = com.tist.BASE_URL + '/admin/project-of-time-period/update';

        if (!validateBudgetMessage()) return;

        const equipment = calcBudgetFromInput('equipment-budget-table');
        const business = calcBudgetFromInput('business-budget-table');
        const noEmployerBudget = $('#employer-budget-table tbody .text-red').length > 0;
        const house = calcBudgetFromInput('house-budget-table');
        const noPersonBudget = $('#person-budget-table tbody .text-red').length > 0;

        let employer;
        if (noEmployerBudget) {
            employer = {
                label: '雇主應負擔保費<span style="color: red">（2–3與4–5時段，無法申請）</span>',
                budget: '-',
                apply: '-',
                self: '-',
                excludeFromTotal: true
            };
        } else {
            employer = calcBudgetFromInput('employer-budget-table');
            employer.label = '雇主應負擔保費';
        }

        let person;
        if (noPersonBudget) {
            person = {
                label: '人事費<span style="color: red">（2–3與4–5時段，無法申請）</span>',
                budget: '-',
                apply: '-',
                self: '-',
                excludeFromTotal: true
            };
        } else {
            const full = calcPersonByRow(1);
            const part = calcPersonByRow(2);
            person = {
                label: '人事費',
                budget: addStrNumber(full.budget, part.budget),
                apply: addStrNumber(full.apply, part.apply),
                self: addStrNumber(full.self, part.self)
            };
        }

        const items = [
            {label: '設施設備費', ...equipment},
            {label: '業務費', ...business},
            employer,
            {label: '房屋租金', ...house},
            person
        ];

        let totalBudget = 0;
        let totalApply = 0;
        let totalSelf = 0;

        // 表格 HTML 套樣式
        let html = '';

        // 外框開始
        html += '<div class="border rounded">';

        // 經費概算標題（黃底）
        html += '<div style="background-color: #F3792080; padding: 8px 12px; font-weight: bold;">經費概算</div>';

        // 表格區域（白底）
        html += '<div style="padding: 12px;">';
        html += '<div class="table-responsive">';
        html += '<table class="table table-bordered table-sm text-sm mb-0 bg-white">';
        html += '<thead style="background-color: #F3792080;">';
        html += '<tr>';
        html += '<th class="text-center">項目</th>';
        html += '<th class="text-center">預算數</th>';
        html += '<th class="text-center">申請經費</th>';
        html += '<th class="text-center">自籌經費</th>';
        html += '</tr>';
        html += '</thead>';
        html += '<tbody>';

        // 每一筆項目
        items.forEach(item => {
            html += `<tr>
        <td class="text-start">${item.label}</td>
        <td class="text-end">${item.budget}</td>
        <td class="text-end">${item.apply}</td>
        <td class="text-end">${item.self}</td>
    </tr>`;

            if (!item.excludeFromTotal) {
                totalBudget += parseInt(item.budget.replace(/,/g, '')) || 0;
                totalApply += parseInt(item.apply.replace(/,/g, '')) || 0;
                totalSelf += parseInt(item.self.replace(/,/g, '')) || 0;
            }
        });

        // 合計列（底色稍淡）
        html += `<tr style="background-color: #F3792080; font-weight: bold;">
    <td class="text-start">合計</td>
    <td class="text-end">${totalBudget.toLocaleString()}</td>
    <td class="text-end">${totalApply.toLocaleString()}</td>
    <td class="text-end">${totalSelf.toLocaleString()}</td>
</tr>`;

        html += '</tbody></table>';
        html += '</div>'; // end of table-responsive
        html += '</div>'; // end of border rounded 區塊

        $('#confirm-budget-content').html(html);
        $('#confirmBudgetModal').modal('show');
    });

    $('#confirmSubmitBtn').click(function () {
        const $form = $('#form1');
        const url = com.tist.BASE_URL + '/admin/project-of-time-period/update';
        $form.attr('action', url);
        $form.submit();
    });

    // 通用：從表格 input 抓資料
    function calcBudgetFromInput(tableId) {
        let budget = 0, apply = 0, self = 0;

        $(`#${tableId} tbody tr`).each(function () {
            const $tr = $(this);
            if ($tr.find("[name*='deleted']").val() === "true") return;

            const amount = parseInt($tr.find("[name*='amount']").val().replace(/,/g, '')) || 0;
            const unitPrice = parseInt($tr.find("[name*='unitPrice']").val().replace(/,/g, '')) || 0;
            const applyFunding = parseInt($tr.find("[name*='applyFunding']").val().replace(/,/g, '')) || 0;

            const rowBudget = amount * unitPrice;
            const rowSelf = rowBudget - applyFunding;

            budget += rowBudget;
            apply += applyFunding;
            self += rowSelf;
        });

        return {
            budget: budget.toLocaleString(),
            apply: apply.toLocaleString(),
            self: self.toLocaleString()
        };
    }

    // 專處理人事費：第 n 列
    function calcPersonByRow(rowIndex) {
        const $tr = $(`#person-budget-table tbody tr:nth-child(${rowIndex})`);
        if ($tr.length === 0 || $tr.find("[name*='deleted']").val() === "true") {
            return {budget: '0', apply: '0', self: '0'};
        }

        const amount = parseInt($tr.find("[name*='amount']").val().replace(/,/g, '')) || 0;
        const unitPrice = parseInt($tr.find("[name*='unitPrice']").val().replace(/,/g, '')) || 0;
        const applyFunding = parseInt($tr.find("[name*='applyFunding']").val().replace(/,/g, '')) || 0;

        const rowBudget = amount * unitPrice;
        const rowSelf = rowBudget - applyFunding;

        return {
            budget: rowBudget.toLocaleString(),
            apply: applyFunding.toLocaleString(),
            self: rowSelf.toLocaleString()
        };
    }

    // 字串加總（含千分位）
    function addStrNumber(a, b) {
        const n1 = parseInt((a || '0').replace(/,/g, '')) || 0;
        const n2 = parseInt((b || '0').replace(/,/g, '')) || 0;
        return (n1 + n2).toLocaleString();
    }

}