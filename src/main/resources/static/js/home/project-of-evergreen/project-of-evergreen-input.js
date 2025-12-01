$(function () {

    init()

    // 課程資訊新增 開啟modal
    $('.session-add').on('click', function () {
        const form = $('#session-form')
        form.validate().resetForm() // 初始化驗證

        const allCards = $('.card .card-body:has(input[name^="plans"])').closest('.card');
        allCards.slice(1).remove();

        // 初始化內容
        if (CKEDITOR.instances['introduction']) {
            CKEDITOR.instances['introduction'].setData('');
        }
        form[0].reset()
        form.find('[name="id"]').val('')

        $('#session-save-button').show()
        $('#session-update-button').hide()
        $('#session-modal').modal({
            backdrop: 'static' // 不允許點旁邊進行關閉
        }).modal('show')
    })

    $(".more-plan").each(function () {
        let card = $(this).prev("div.card").clone(true)

        $(this).click(function () {
            let newPlan = card.clone(true)

            newPlan.find(".delete-plan-div").show()
            $(this).before(newPlan)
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
                    }

                    $("input[name]", this).each(function () {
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

    // 模板刪除每周日期
    $(document).on('click', '.delete-plan', function (event) {
        event.preventDefault()
        $(this).parent().siblings(":hidden[name$='deleted']").val("true");
        $(this).closest("div.card").hide()
    })

    // 變成CKEDITOR文字編輯器
    CKEDITOR.replace("introduction")

    // 新增新課程
    $('#session-save-button').on('click', function (e) {
        e.preventDefault();
        const form = $(this).closest('form')

        CKEDITOR.instances['introduction'].updateElement();
        let formData = form.serialize()
        if (!form.valid()) {
            return false
        }
        const form1 = $('#form1')
        let projectId = form1.find('[name="id"]')
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/session-add/" + projectId.val(),
            type: "POST",
            data: formData,
            success: function (response) {
                const newRow = `
                    <tr>
                        <td>
                            <button type="button" class="btn btn-primary session-edit" data-session-id="${response.id}">
                                <i class="fa-solid fa-pen-to-square fa-fw me-1"></i>
                                編輯
                            </button>
                            <button type="button" class="btn btn-danger session-delete" data-session-id="${response.id}">
                                <i class="fa-solid fa-delete-right fa-fw ms-1"></i>
                                刪除
                            </button>
                        </td>
                        <td>${response.name}</td>
                        <td>${response.category.name}</td>
                        <td>${response.instructor}</td>
                        <td>${changeDate(response.startDate)}~${changeDate(response.endDate)}<br>
                                ${response.timeString}</td>
                        <td>${response.allAddressDetail}</td>
                        <td>${response.enrollmentCap}</td>
                        <td>${response.student}</td>
                        <td>${response.weeks}</td>
                        <td>${response.cost}</td>
                        <td>${response.introduction}</td>
                    </tr>`;
                $('#session-table tbody').append(newRow);
                const newBackgroundRow = `
                    <div class="card" style="margin-bottom: 10px">
                        <div class="card-body">
                        <div class="row g-2">
                            <div class="col-md-6">
                                <div class="row g-2">
                                    <label class="col-sm-4 col-form-label">
                                        課程名稱
                                    </label>
                                    <div class="col-sm-8">
                                        <label class="form-control-plaintext border-bottom text-center session-name">${response.name}</label>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="row g-2">
                                    <label class="col-sm-4 col-form-label">
                                        講師姓名
                                    </label>
                                    <div class="col-sm-8">
                                        <label class="form-control-plaintext border-bottom text-center session-instructor">${response.instructor}</label>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-12">
                                <div class="row g-2">
                                    <label class="col-sm-2 col-form-label">
                                        講師學、經歷
                                    </label>
                                    <div class="col-sm-10">
                                        <label class="form-control-plaintext border-bottom text-center session-experience"></label>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-12">
                                <div class="row g-2">
                                    <label class="col-sm-2 col-form-label">
                                        課程內容教材
                                    </label>
                                    <div class="col-sm-10">
                                        <label class="form-control-plaintext border-bottom text-center session-textbook"></label>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-12">
                                <div class="row g-2">
                                    <label class="col-sm-2 col-form-label">
                                        每周課程主題或大綱
                                    </label>
                                    <div class="col-sm-10">
                                        <table class="table table-rwd table-bordered">
                                            <thead class="table-header-color">
                                            <tr>
                                                <th class="text-center">週次</th>
                                                <th class="text-center">日期</th>
                                                <th class="text-center">主題</th>
                                                <th class="text-center">內容</th>
                                            </tr>
                                            </thead>
                                            <tbody class="background-tbody">
                                            </tbody>
                                        </table>
                                    </div>
                                </div>
                            </div>
                            <div class="col-sm-12 d-flex justify-content-center">
                                    <button type="button" class="btn btn-primary session-background-edit"
                                        data-background-id="${response.background.id}">
                                    <i class="fa-solid fa-pen-to-square fa-fw me-1"></i>
                                    編輯
                                </button>
                            </div>
                        </div>
                        </div>
                    </div>
                `
                $('#session-background-div').append(newBackgroundRow);
                const newReviewRow = `
                    <tr>
                        <td>
                            <button type="button" class="btn btn-primary session-review-edit"
                                        data-background-id="${response.background.id}">
                                <i class="fa-solid fa-pen-to-square fa-fw me-1"></i>
                                編輯
                            </button>
                        </td>
                        <td>${response.name}</td>
                        <td>${response.instructor}</td>
                        <td>${response.enrollmentCap}</td>
                        <td>${response.startDate}~${response.endDate}<br>
                                ${response.timeString}</td>
                        <td>${response.weeks}</td>
                        <td>${response.cost}</td>
                        <td>${response.introduction}</td>
                        <td>
                            <span style="color: red" class="background-app-money">申請金額:</span>
                            <br>
                            <span style="color: red">自籌金額:</span>
                        </td>
                    </tr>
                `
                $('#session-review-table tbody').append(newReviewRow);
                $('#session-modal').modal('hide')
            }
        })
    })

    // 課程資訊 編輯
    let editingRowSession = null;
    let sessionTable = $('#session-table')
    sessionTable.on('click', '.session-edit', function () {
        editingRowSession = $(this).closest('tr')
        const sessionId = $(this).data('session-id');

        const allCards = $('.card .card-body:has(input[name^="plans"])').closest('.card');
        allCards.slice(1).remove();

        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/session-get/" + sessionId,
            type: "GET",
            async: true,
            success: function (response) {
                const form = $('#session-form');
                form.validate().resetForm()

                form.find('[name="id"]').val(response.id);
                form.find('[name="yyy"]').val(response.yyy);
                form.find('[name="name"]').val(response.name);
                form.find('[name="category"]').val(response.category.id); // 假設是下拉選單
                form.find('[name="instructor"]').val(response.instructor);
                form.find('[name="city"]').val(response.city.id).trigger('change');
                setTimeout(() => {
                    form.find('[name="town"]').val(response.town.id).trigger('change');
                }, 100);
                setTimeout(() => {
                    form.find('[name="village"]').val(response.village.id).trigger('change');
                }, 200);
                form.find('[name="address"]').val(response.address);

                if (response.secCity) {
                    form.find('[name="secCity"]').val(response.secCity.id).trigger('change');

                    if (response.secTown) {
                        setTimeout(() => {
                            form.find('[name="secTown"]').val(response.secTown.id).trigger('change');
                        }, 100);

                        if (response.secVillage) {
                            setTimeout(() => {
                                form.find('[name="secVillage"]').val(response.secVillage.id).trigger('change');
                            }, 200);
                        }
                    }
                }

                form.find('[name="secAddress"]').val(response.secAddress);
                form.find('[name="enrollmentCap"]').val(response.enrollmentCap);
                form.find('[name="student"]').val(response.student);
                form.find('[name="weeks"]').val(response.weeks);
                form.find('[name="cost"]').val(response.cost);
                form.find('[name="startDate"]').val(changeDate(response.startDate));
                form.find('[name="endDate"]').val(changeDate(response.endDate));

                // CKEditor 欄位 (課程簡介)
                if (CKEDITOR.instances['introduction']) {
                    CKEDITOR.instances['introduction'].setData(response.introduction || '');
                }
                fillPlans(response.plans);

                $('#session-save-button').hide()
                $('#session-update-button').show()
                $('#session-modal').modal({
                    backdrop: 'static' // 不允許點旁邊進行關閉
                }).modal('show')
            }
        })
    })

    $('#session-update-button').on('click', function (e) {
        e.preventDefault();
        if (!editingRowSession) return
        const form = $('#session-form')
        if (!form.valid()) return false;

        CKEDITOR.instances['introduction'].updateElement();
        let formData = form.serialize()
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/session-update",
            type: "POST",
            data: formData,
            success: function (response) {
                editingRowSession.find('td').eq(1).text(response.name)
                editingRowSession.find('td').eq(2).text(response.category.name)
                editingRowSession.find('td').eq(3).text(response.instructor)
                editingRowSession.find('td').eq(4).html(changeDate(response.startDate) + "~" + changeDate(response.endDate) + "<br>" + response.timeString)
                editingRowSession.find('td').eq(5).html(response.allAddressDetail)
                editingRowSession.find('td').eq(6).text(response.enrollmentCap)
                editingRowSession.find('td').eq(7).text(response.student)
                editingRowSession.find('td').eq(8).text(response.weeks)
                editingRowSession.find('td').eq(9).text(response.cost)
                editingRowSession.find('td').eq(10).html(response.introduction)

                const index = editingRowSession.index()
                // 同步修改背景資料
                const backgroundRow = $('#session-background-div > .card').eq(index)
                backgroundRow.find('.session-name').text(response.name)
                backgroundRow.find('.session-instructor').text(response.instructor)

                // 同步修改審核
                const reviewRow = $('#session-review-table tbody tr').eq(index)
                reviewRow.find('td').eq(1).text(response.name)
                reviewRow.find('td').eq(2).text(response.instructor)
                reviewRow.find('td').eq(3).text(response.enrollmentCap)
                reviewRow.find('td').eq(4).html(changeDate(response.startDate) + "~" + changeDate(response.endDate) + "<br>" + response.timeString)
                reviewRow.find('td').eq(5).text(response.weeks)
                reviewRow.find('td').eq(6).text(response.cost)
                reviewRow.find('td').eq(7).html(response.introduction)

                editingRowSession = null
                form[0].reset()
                form.find('[name="id"]').val('')
                $('#session-modal').modal('hide')
            }
        })
    })

    // 課程資訊 刪除
    sessionTable.on('click', '.session-delete', function () {
        const row = $(this).closest('tr');
        const sessionId = $(this).data('session-id');
        com.tist.util.ModalDialog.confirm("提示訊息", "若欲刪除課程，其講師背景及審查資料也會一併刪除，確定要刪除嗎?", function () {
            $.ajax({
                url: com.tist.BASE_URL + "/admin/project-of-evergreen/session-delete/" + sessionId,
                type: 'GET',
                async: false,
                success: function () {
                    const index = row.index()
                    const backgroundRow = $('#session-background-div .card').eq(index)
                    const reviewRow = $('#session-review-table tbody tr').eq(index)
                    backgroundRow.remove()
                    reviewRow.remove()
                    row.remove();
                    updateTotalMoney()
                }
            })
        })
    })

    // 講師背景資料 編輯
    let editingRowSessionBackground = null;
    $('#session-background-div').on('click', '.session-background-edit', function () {
        editingRowSessionBackground = $(this).closest('.card')
        const backgroundId = $(this).data('background-id');

        const allCards = $('.card .card-body:has(input[name^="themes"])').closest('.card');
        allCards.slice(1).remove();

        let form = $('#session-background-form')
        form.validate().resetForm() // 初始化驗證
        form[0].reset()
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/instructor-get/" + backgroundId,
            type: 'GET',
            success: function (response) {

                form.find('[name="id"]').val(response.id)
                form.find('[name="parent.name"]').val(editingRowSessionBackground.find('.session-name').text().trim())
                form.find('[name="parent.instructor"]').val(editingRowSessionBackground.find('.session-instructor').text().trim())
                form.find('[name="experience"]').val(response.experience)
                form.find('[name="textbook"]').val(response.textbook)
                fillThemes(response.themes)

                $('#session-background-modal').modal('show')
            }
        })
    })
    // 講師背景資料 更新
    $('#session-background-update-button').on('click', function (e) {
        e.preventDefault();
        if (!editingRowSessionBackground) return
        const form = $(this).closest('form')
        if (!form.valid()) return false;

        let formData = form.serialize()
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/instructor-update",
            type: "POST",
            data: formData,
            success: function (response) {

                editingRowSessionBackground.find('.session-experience').text(response.experience)
                editingRowSessionBackground.find('.session-textbook').text(response.textbook)

                let tbodyHtml = "";

                response.themes.forEach(function (theme) {
                    tbodyHtml += `
                        <tr>
                            <td>${theme.weekLabel || ""}</td>
                            <td>${changeDate(theme.date) || ""}</td>
                            <td>${theme.theme || ""}</td>
                            <td>${theme.content || ""}</td>
                        </tr>
                    `;
                });

                editingRowSessionBackground.find('.background-tbody').html(tbodyHtml)

                editingRowSessionBackground = null
                $('#session-background-modal').modal('hide')
            }
        })
    })

    $(".more-theme").each(function () {
        let card = $(this).prev("div.card").clone(true)

        $(this).click(function () {
            let newTheme = card.clone(true)

            initializeDatepickerTW(newTheme.find('input.datepickerTW').removeClass('hasDatepicker'))
            newTheme.find(".delete-theme-div").show()
            $(this).before(newTheme)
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
                    }

                    $("input[name]", this).each(function () {
                        let name = $(this).attr("name")
                        let newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3")
                        $(this).attr({
                            name: newName
                        })
                    })
                    $("textarea[name]", this).each(function () {
                        let name = $(this).attr("name")
                        let newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3")
                        $(this).attr({
                            name: newName
                        })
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

    // 模板刪除每周課程
    $(document).on('click', '.delete-theme', function (event) {
        event.preventDefault()
        $(this).parent().siblings(":hidden[name$='deleted']").val("true");
        $(this).closest("div.card").hide()
    })

    // 審查資料 編輯
    let editingRowSessionReview = null;
    $('#session-review-table').on('click', '.session-review-edit', function () {
        editingRowSessionReview = $(this).closest('tr')
        const backgroundId = $(this).data('background-id');
        let form = $('#session-review-form')
        form.validate().resetForm() // 初始化驗證
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/approved-money-get/" + backgroundId,
            type: "GET",
            success: function (response) {
                form.find('[name="id"]').val(response.id)
                form.find('[name="appMoney"]').val(response.appMoney)
                form.find('[name="selfMoney"]').val(response.selfMoney)
                $('#session-review-warning').text("")
                $('#session-review-modal').modal('show')
            }
        })
    })

    // 審查資料 更新
    $('#session-review-update-button').on('click', function (e) {
        e.preventDefault();
        if (!editingRowSessionReview) return
        const form = $(this).closest('form')
        if (!form.valid()) {
            return false;
        }
        let limit = $('#unit-limit-price').val()

        let appMoney = form.find('[name="appMoney"]').val()
        let selfMoney = form.find('[name="selfMoney"]').val()
        if (appMoney.replace(/,/g, '') > limit.replace(/,/g, '')) {
            $('#session-review-warning').text("經費超過上限" + limit)
            return
        }

        let formData = form.serialize()
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/approved-money-update",
            type: "POST",
            async: true,
            data: formData
        })
        editingRowSessionReview.find('td').eq(8).html("<span style=\"color: red\" class=\"background-app-money\">申請金額:" + appMoney + "</span><br>" +
            "<span style=\"color: red\">自籌金額:" + selfMoney + "</span>")
        editingRowSessionReview = null
        updateTotalMoney()
        $('#session-review-modal').modal('hide')
    })

    // 即時計算收支資料 單價*數量
    $('#amount, #unitPrice').on('input', function () {
        const amount = parseFloat($('#amount').val().replace(/,/g, '')) || 0;
        const unitPrice = parseFloat($('#unitPrice').val().replace(/,/g, '')) || 0;
        const total = amount * unitPrice;

        $('.cost-label').text(total.toLocaleString())
        $('#budget-modal form').find('[name="cost"]').val(total.toLocaleString());
    });

    // 收入資料新增 開啟modal
    $('.income-add').on('click', function () {
        let form = $('#budget-form');
        form.validate().resetForm()

        // 清空欄位
        form.find('[name="id"]').val('');
        form.find('[name="budgetName"]').val('');
        form.find('[name="unit.id"]').val('');
        form.find('[name="amount"]').val('');
        form.find('[name="unitPrice"]').val('');
        form.find('[name="cost"]').val('');
        form.find('[name="note"]').val('');
        $('.cost-label').text('')

        $('#budget-title').text("新增收入資料")
        $('#budget-income-save-button').show()
        $('#budget-income-update-button').hide()
        $('#budget-expenditure-save-button').hide()
        $('#budget-expenditure-update-button').hide()
        $('#budget-modal').modal('show')
    })

    // 收入表 新增並送出
    $('#budget-income-save-button').on('click', function (e) {
        e.preventDefault();
        const form = $('#budget-form')
        if (!form.valid()) {
            return false
        }
        let budgetName = form.find('[name="budgetName"]')
        let unit = form.find('[name="unit.id"]')
        let amount = form.find('[name="amount"]')
        let unitPrice = form.find('[name="unitPrice"]')
        let cost = form.find('[name="cost"]')
        let note = form.find('[name="note"]')
        const form1 = $('#form1')
        let projectId = form1.find('[name="id"]')


        let formData = form.serialize()
        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/add-income/" + projectId.val(),
            type: 'POST',
            async: true,
            data: formData,
            dataType: 'text',
            success: function (response) {
                const newRow = `
                    <tr>
                        <td>
                            <button type="button" class="btn btn-primary income-edit" data-budget-id="${response}">
                            <i class="fa-solid fa-pen-to-square fa-fw me-1"></i>
                            編輯</button>
                            <button type="button" class="btn btn-danger income-delete" data-budget-id="${response}">
                            <i class="fa-solid fa-delete-right fa-fw ms-1"></i>
                            刪除</button>
                        </td>
                        <td>${budgetName.val()}</td>
                        <td>${unit.find('option:selected').text()}</td>
                        <td>${amount.val()}</td>
                        <td>${unitPrice.val()}</td>
                        <td>${cost.val()}</td>
                        <td>${note.val()}</td>
                    </tr>`;
                $('#income-total').before(newRow);
                updateIncomeTotal()

                // 清空欄位
                budgetName.val('');
                unit.prop('selectedIndex', 0);
                amount.val('');
                unitPrice.val('');
                cost.val('');
                note.val('');

                $('#budget-modal').modal('hide');
            }
        })
    })

    let editingRowIncome = null;
    // 收入表 編輯並更新
    let incomeTable = $('#budget-income-table')
    incomeTable.on('click', '.income-edit', function () {
        editingRowIncome = $(this).closest('tr')

        const budgetId = $(this).data('budget-id');
        let form = $('#budget-modal form');

        form.validate().resetForm()
        form.find('[name="id"]').val(budgetId)
        form.find('[name="budgetName"]').val(editingRowIncome.find('td').eq(1).text());
        let unitText = editingRowIncome.find('td').eq(2).text();
        let unitSelect = form.find('[name="unit.id"]');
        let matchedOption = unitSelect.find('option').filter(function () {
            return $(this).text() === unitText;
        }).first();
        unitSelect.val(matchedOption.val());
        form.find('[name="amount"]').val(editingRowIncome.find('td').eq(3).text());
        form.find('[name="unitPrice"]').val(editingRowIncome.find('td').eq(4).text());
        form.find('[name="cost"]').val(editingRowIncome.find('td').eq(5).text());
        form.find('[name="note"]').val(editingRowIncome.find('td').eq(6).text());
        $('.cost-label').text(editingRowIncome.find('td').eq(5).text())

        $('#budget-title').text("編輯收入資料")
        $('#budget-income-save-button').hide()
        $('#budget-income-update-button').show()
        $('#budget-expenditure-save-button').hide()
        $('#budget-expenditure-update-button').hide()
        $('#budget-modal').modal('show')
    })

    $('#budget-income-update-button').on('click', function (e) {
        e.preventDefault();
        if (!editingRowIncome) return;
        const form = $(this).closest('form')
        if (!form.valid()) {
            return false;
        }
        let id = form.find('[name="id"]')
        let budgetName = form.find('[name="budgetName"]')
        let unit = form.find('[name="unit.id"]')
        let amount = form.find('[name="amount"]')
        let unitPrice = form.find('[name="unitPrice"]')
        let cost = form.find('[name="cost"]')
        let note = form.find('[name="note"]')

        let formData = form.serialize()

        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/update-budget",
            type: 'POST',
            async: true,
            data: formData,
        })

        editingRowIncome.find('td').eq(1).text(budgetName.val())
        editingRowIncome.find('td').eq(2).text(unit.find('option:selected').text())
        editingRowIncome.find('td').eq(3).text(amount.val())
        editingRowIncome.find('td').eq(4).text(unitPrice.val())
        editingRowIncome.find('td').eq(5).text(cost.val())
        editingRowIncome.find('td').eq(6).text(note.val())

        editingRowIncome = null
        // 清空欄位
        id.val('')
        budgetName.val('');
        unit.val('');
        amount.val('');
        unitPrice.val('');
        cost.val('');
        note.val('');
        updateIncomeTotal()

        $('#budget-modal').modal('hide');
    })

    // 收入表 刪除資料
    incomeTable.on('click', '.income-delete', function () {
        const row = $(this).closest('tr');
        const budgetId = $(this).data('budget-id');
        com.tist.util.ModalDialog.confirm("提示訊息", "確定要刪除嗎?", function () {
            $.ajax({
                url: com.tist.BASE_URL + "/admin/project-of-evergreen/delete-income/" + budgetId,
                type: 'GET',
                async: true,
                success: function () {
                    row.remove();
                    updateIncomeTotal()
                }
            })
        })
    })

    // 支出資料新增 開啟modal
    $('.expenditure-add').on('click', function () {
        let form = $('#budget-modal form');
        form.validate().resetForm()
        // 清空欄位
        form.find('[name="id"]').val('');
        form.find('[name="budgetName"]').val('');
        form.find('[name="unit.id"]').val('');
        form.find('[name="amount"]').val('');
        form.find('[name="unitPrice"]').val('');
        form.find('[name="cost"]').val('');
        form.find('[name="note"]').val('');
        $('.cost-label').text('')

        $('#budget-title').text("新增支出資料")
        $('#budget-income-save-button').hide()
        $('#budget-income-update-button').hide()
        $('#budget-expenditure-save-button').show()
        $('#budget-expenditure-update-button').hide()
        $('#budget-modal').modal('show')
    })

    // 支出表 新增並送出
    $('#budget-expenditure-save-button').on('click', function (e) {
        e.preventDefault();
        const form = $(this).closest('form')
        if (!form.valid()) {
            return false
        }
        let budgetName = form.find('[name="budgetName"]')
        let unit = form.find('[name="unit.id"]')
        let amount = form.find('[name="amount"]')
        let unitPrice = form.find('[name="unitPrice"]')
        let cost = form.find('[name="cost"]')
        let note = form.find('[name="note"]')
        const form1 = $('#form1')
        let projectId = form1.find('[name="id"]')

        let formData = form.serialize()

        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/add-expenditure/" + projectId.val(),
            type: 'POST',
            async: true,
            data: formData,
            dataType: 'text',
            success: function (response) {
                const newRow = `
                    <tr>
                        <td>
                            <button type="button" class="btn btn-primary expenditure-edit" data-budget-id="${response}">
                            <i class="fa-solid fa-pen-to-square fa-fw me-1"></i>
                            編輯</button>
                            <button type="button" class="btn btn-danger expenditure-delete" data-budget-id="${response}">
                            <i class="fa-solid fa-delete-right fa-fw ms-1"></i>
                            刪除</button>
                        </td>
                        <td>${budgetName.val()}</td>
                        <td>${unit.find('option:selected').text()}</td>
                        <td>${amount.val()}</td>
                        <td>${unitPrice.val()}</td>
                        <td>${cost.val()}</td>
                        <td>${note.val()}</td>
                    </tr>`;
                $('#expenditure-total').before(newRow);
                updateExpenditureTotal()

                // 清空欄位
                budgetName.val('');
                unit.prop('selectedIndex', 0);
                amount.val('');
                unitPrice.val('');
                cost.val('');
                note.val('');

                $('#budget-modal').modal('hide');
            }
        })
    })

    let editingRowExpenditure = null;
    // 支出表 編輯並更新
    let expenditureTable = $('#budget-expenditure-table')
    expenditureTable.on('click', '.expenditure-edit', function () {
        editingRowExpenditure = $(this).closest('tr')

        const budgetId = $(this).data('budget-id');
        let form = $('#budget-modal form');
        form.validate().resetForm()
        form.find('[name="id"]').val(budgetId)
        form.find('[name="budgetName"]').val(editingRowExpenditure.find('td').eq(1).text());
        let unitText = editingRowExpenditure.find('td').eq(2).text();
        let unitSelect = form.find('[name="unit.id"]');
        let matchedOption = unitSelect.find('option').filter(function () {
            return $(this).text() === unitText;
        }).first();
        unitSelect.val(matchedOption.val());
        form.find('[name="amount"]').val(editingRowExpenditure.find('td').eq(3).text());
        form.find('[name="unitPrice"]').val(editingRowExpenditure.find('td').eq(4).text());
        form.find('[name="cost"]').val(editingRowExpenditure.find('td').eq(5).text());
        form.find('[name="note"]').val(editingRowExpenditure.find('td').eq(6).text());
        $('.cost-label').text(editingRowExpenditure.find('td').eq(5).text())

        $('#budget-title').text("編輯支出資料")
        $('#budget-income-save-button').hide()
        $('#budget-income-update-button').hide()
        $('#budget-expenditure-save-button').hide()
        $('#budget-expenditure-update-button').show()
        $('#budget-modal').modal('show')
    })

    $('#budget-expenditure-update-button').on('click', function (e) {
        e.preventDefault();
        if (!editingRowExpenditure) return;
        const form = $(this).closest('form')
        if (!form.valid()) {
            return false;
        }
        let id = form.find('[name="id"]')
        let budgetName = form.find('[name="budgetName"]')
        let unit = form.find('[name="unit.id"]')
        let amount = form.find('[name="amount"]')
        let unitPrice = form.find('[name="unitPrice"]')
        let cost = form.find('[name="cost"]')
        let note = form.find('[name="note"]')

        let formData = form.serialize()

        $.ajax({
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/update-budget",
            type: 'POST',
            async: true,
            data: formData,
        })

        editingRowExpenditure.find('td').eq(1).text(budgetName.val())
        editingRowExpenditure.find('td').eq(2).text(unit.find('option:selected').text())
        editingRowExpenditure.find('td').eq(3).text(amount.val())
        editingRowExpenditure.find('td').eq(4).text(unitPrice.val())
        editingRowExpenditure.find('td').eq(5).text(cost.val())
        editingRowExpenditure.find('td').eq(6).text(note.val())

        editingRowExpenditure = null
        // 清空欄位
        id.val('')
        budgetName.val('');
        unit.val('');
        amount.val('');
        unitPrice.val('');
        cost.val('');
        note.val('');
        updateExpenditureTotal()

        $('#budget-modal').modal('hide');
    })

    // 支出表 刪除資料
    expenditureTable.on('click', '.expenditure-delete', function () {
        const row = $(this).closest('tr');
        const budgetId = $(this).data('budget-id');
        com.tist.util.ModalDialog.confirm("提示訊息", "確定要刪除嗎?", function () {
            $.ajax({
                url: com.tist.BASE_URL + "/admin/project-of-evergreen/delete-expenditure/" + budgetId,
                type: 'GET',
                async: true,
                success: function () {
                    row.remove();
                    updateExpenditureTotal()
                }
            })
        })
    })

    // 暫存按鈕 移除全部必填屬性
    $('#temp-update-button').click(function (event) {
        event.preventDefault();
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-evergreen/temp-update';
        $form.find('[required]').each(function () {
            $(this).removeAttr('required'); // 暫存移除所有必填屬性
        });
        $form.attr('action', url);
        $form.submit();
    });

    // 送出按鈕
    // 檢查至少有一份課程 檢查每個講師背景有無資料 檢查至少有一份附件 檢查至少有一份收入資料 檢查至少有一份支出資料 檢查每個審核有無資料
    $('#update-button').click(function (e) {
        e.preventDefault();
        if ($('#session-table tbody tr').length === 0) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請至少新增一筆課程");
            return
        }
        let flag1 = false
        $('#session-background-div > .card').each(function () {
            const experienceText = $(this).find('.session-experience').text().trim();
            if (!experienceText) {
                flag1 = true
            }
        });
        if (flag1) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請檢查每個講師背景都有填資料");
            return
        }
        if ($('#attaches-tbody tr').length === 0) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請至少新增一筆附件");
            return
        }
        if ($('#budget-income-table tbody tr').length === 1) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請至少新增一筆收入資料");
            return
        }
        if ($('#budget-expenditure-table tbody tr').length === 1) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請至少新增一筆支出資料");
            return
        }
        let flag2 = false
        $('#session-review-table tbody tr').each(function () {
            const lastTd = $(this).find('td').last();
            const spans = lastTd.find('span');
            const applyText = spans.eq(0).text().replace('申請金額:', '').trim();
            if (!applyText) {
                flag2 = true
            }
        })
        if (flag2) {
            com.tist.util.AlertDialog.confirm("提示訊息", "請檢查每個審核資料都有填入金額");
            return
        }
        if ($('#app-money-sum-message').is(':visible')) {
            com.tist.util.AlertDialog.confirm("提示訊息", "經費超過上限，請調整審核資料");
            return
        }
        let $form = $('#form1');
        let url = com.tist.BASE_URL + '/admin/project-of-evergreen/update';
        com.tist.util.ModalDialog.confirm("提示訊息", "是否要送出資料", function () {
            $form.attr('action', url);
            $form.submit();
        });
    })

    // 十分鐘暫存
    let projectStatus = $('input[name="projectStatus"]').val();
    com.tist.util.AutoTempUpdate('form1', projectStatus === "暫存", '/admin/project-of-evergreen/ajax-temp-update');
})

// 初始化該做的事
function init() {
    updateIncomeTotal()
    updateExpenditureTotal()
    updateTotalMoney()
    com.tist.util.CrudHelper.initValidator('#budget-form'); // 初始化
    com.tist.util.CrudHelper.initValidator('#session-form'); // 初始化
    com.tist.util.CrudHelper.initValidator('#session-background-form'); // 初始化
    com.tist.util.CrudHelper.initValidator('#session-review-form'); // 初始化
}

// 選擇附件
let getFiles = function (departmentId) {
    let $fileModal = $('#fileModal');
    let $fileTbody = $fileModal.find('#file-tbody');
    $fileTbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + "/admin/project-of-evergreen/get-files/" + departmentId,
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
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/check-files",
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
            url: com.tist.BASE_URL + "/admin/project-of-evergreen/delete-file/" + projectId + "/" + fileAttachId,
            type: "GET",
            success: function () {
                row.remove();
                com.tist.util.AlertDialog.confirm("提示訊息", "刪除成功");
            }
        });
    });
}

// 計算收入的總和
function updateIncomeTotal() {
    let total = 0;

    $('#budget-income-table tbody tr:not(#income-total)').each(function () {
        const rawText = $(this).find('td').eq(5).text().replace(/,/g, '');
        const value = parseFloat(rawText);
        if (!isNaN(value)) {
            total += value;
        }
    });

    $('#income-total td').eq(5).text(total.toLocaleString());
}

// 計算支出的總和
function updateExpenditureTotal() {
    let total = 0;

    $('#budget-expenditure-table tbody tr:not(#expenditure-total)').each(function () {
        const rawText = $(this).find('td').eq(5).text().replace(/,/g, '');
        const value = parseFloat(rawText);
        if (!isNaN(value)) {
            total += value;
        }
    });

    $('#expenditure-total td').eq(5).text(total.toLocaleString());
}

// 日期轉換
function changeDate(date) {
    const [year, month, day] = date.split('-');
    const rocYear = parseInt(year, 10) - 1911;
    return `${rocYear}/${month}/${day}`;
}

// 每周排程塞值
function fillPlans(plans) {
    const container = $('#session-form');
    const addBtn = $('.more-plan');

    plans.forEach((plan, index) => {
        // 第 0 筆是預設存在的，其他要新增
        if (index > 0 && addBtn.length) {
            addBtn.click(); // 點擊新增按鈕產出新卡片
        }

        const prefix = `plans${index}`;
        const card = $(`[name="plans[${index}].startTime"]`).closest('.card');

        // 塞 hidden 欄位
        card.find(`[name="plans[${index}].id"]`).val(plan.id || '');
        card.find(`[name="plans[${index}].deleted"]`).val(plan.deleted || '');

        // 塞時間
        card.find(`[name="plans[${index}].startTime"]`).val(plan.startTime || '');
        card.find(`[name="plans[${index}].endTime"]`).val(plan.endTime || '');

        // 清空 checkbox，然後重新勾選
        const checkboxes = card.find(`[name="plans[${index}].days"]`);
        checkboxes.prop('checked', false);

        if (Array.isArray(plan.days)) {
            plan.days.forEach(day => {
                checkboxes.filter(`[value="${day}"]`).prop('checked', true);
            });
        }
    });
}

// 每周主題塞值
function fillThemes(themes) {
    const addBtn = $('.more-theme');

    themes.forEach((theme, index) => {
        // 第 0 筆是預設存在的，其他要新增
        if (index > 0 && addBtn.length) {
            addBtn.click(); // 點擊新增按鈕產出新卡片
        }

        const card = $(`[name="themes[${index}].weekLabel"]`).closest('.card');

        // 塞 hidden 欄位
        card.find(`[name="themes[${index}].id"]`).val(theme.id || '');
        card.find(`[name="themes[${index}].deleted"]`).val(theme.deleted || '');

        // 塞資料
        card.find(`[name="themes[${index}].weekLabel"]`).val(theme.weekLabel || '');
        card.find(`[name="themes[${index}].date"]`).val(changeDate(theme.date) || '');
        card.find(`[name="themes[${index}].theme"]`).val(theme.theme || '');
        card.find(`[name="themes[${index}].content"]`).val(theme.content || '');
    });
}

// 初始化日期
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

// 計算經費總額
function updateTotalMoney() {
    let total = 0
    $('.background-app-money').each(function () {
        const text = $(this).text().trim();
        const match = text.match(/申請金額:([\d,]+)/);
        if (match && match[1]) {
            const amount = parseInt(match[1].replace(/,/g, ''), 10);
            total += amount;
        }
    })
    $('#app-money-sum').text(total.toLocaleString())
    let limit = $('#project-limit-total-money').text().trim().replace(/,/g, '')
    if (total > limit) {
        $('#app-money-sum-message').show()
    } else {
        $('#app-money-sum-message').hide()
    }
}