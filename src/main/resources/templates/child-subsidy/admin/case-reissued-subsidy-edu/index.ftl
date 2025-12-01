<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script>
        $(function () {
            $("#select-all").on("change", function () {
                $(".checkbox-group").prop("checked", $(this).prop("checked"));
            });

            // 當 .checkbox-group 內的 checkbox 變化時，更新主控制 checkbox 狀態
            $(".checkbox-group").on("change", function () {
                $("#select-all").prop("checked", $(".checkbox-group:checked").length === $(".checkbox-group").length);
            });
        });

        function send(message) {
            let selectedIds = [];
            $(".checkbox-group:checked").each(function () {
                selectedIds.push($(this).val());
            });
            const checked = $("#select-all").is(":checked");
            let yyy = $("input[name='subsidyYyy']").val();
            let month = $("select[name='subsidyMonth']").val();
            if (selectedIds.length === 0) {
                com.tist.util.AlertDialog.confirm("提示訊息", "您未勾選任何案件!");
                return;
            }
            com.tist.util.ModalDialog.confirm("提示訊息", message, function () {
                $.ajax({
                    url: com.tist.BASE_URL + "/admin/case-reissued-subsidy-edu/send",
                    type: "POST",
                    contentType: "application/json",
                    data: JSON.stringify({
                        yyy: yyy,
                        month: month,
                        ids: selectedIds,
                        all: checked
                    }),
                    success: function (response) {
                        location.href = com.tist.BASE_URL + "/admin/case-reissued-subsidy-edu/index";
                    }
                });
            });
        }

    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form action="<@spring.url "/admin/case-reissued-subsidy-edu" />" method="POST">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <section class="container-fluid">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                        <ul class="list-inline">
                            <li class="list-inline-item">
                            </li>
                        </ul>
                    </div>
                </section>
                <section class="container">
                    <div class="inquire-body">
                        <div class="accordion" id="accordionInquire">
                            <div class="accordion-item">
                                <div class="accordion-header" id="headingOne">
                                    <button class="accordion-button" type="button" data-bs-toggle="collapse"
                                            data-bs-target="#collapseOne" aria-label="查詢條件收合">
                                        查詢條件
                                    </button>
                                </div>
                                <div id="collapseOne" class="accordion-collapse inquire-main collapse show"
                                     data-bs-parent="#accordionInquire">
                                    <div class="accordion-body">
                                        <div class="row g-2">
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsidNumber" class="col-sm-4 col-form-label required">
                                                        幼兒身分證
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text path="queryContext.conditions[idNumber]" attributes='placeholder=請輸入... required'/>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsname" class="col-sm-4 col-form-label">
                                                        幼兒姓名
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text path="queryContext.conditions[like-name]" attributes='placeholder=請輸入... '/>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="row g-2">
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsyyy"
                                                           class="col-sm-4 col-form-label">
                                                        補助月份
                                                    </label>
                                                    <div class="col-sm-8">
                                                         <div class="row g-2">
                                                            <div class="col-lg-6">
                                                                <div class="input-group" style="align-items: center;">
                                                                    <@tist.text path="queryContext.conditions[yyy]" />年
                                                                </div>
                                                            </div>
                                                            <div class="col-lg-4">
                                                                <div class="input-group" style="align-items: center;">
                                                                    <@tist.singleSelect path="queryContext.conditions[month]" options={"":"請選擇"}+monthTypeMap />
                                                                </div>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                             <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionssubsidyStatus" class="col-sm-4 col-form-label">
                                                        補助狀態
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.singleSelect path="queryContext.conditions[subsidyStatus]" options={"":"全部"}+caseSubsidyType />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inquire-footer">
                                            <@tist.crudButtons prefix="/admin/case-reissued-subsidy-edu" actions=["search"] />
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
                <section class="container-fluid">
                    <div class="page-main">
                        <div class="table-header">
                            <@tist.pageSize />
                            <div class="col-auto text-end">
                            </div>
                        </div>
                        <#if (page?? && page.totalElements> 0 ) >
                            <table class="table table-rwd table-bordered table-striped">
                                <thead>
                                <tr>
                                    <th class="text-center">
                                        <input type="checkbox" class="form-check-input"
                                            id="select-all">
                                        全選
                                    </th>
                                    <th class="text-center">
                                        戶籍鄉鎮
                                    </th>
                                    <th class="text-center">
                                        幼兒姓名
                                    </th>
                                    <th class="text-center">
                                        幼兒身分證
                                    </th>
                                    <th class="text-center">
                                        補助狀態
                                    </th>
                                    <th class="text-center">
                                        發放月份
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "admin.index.function" />
                                    </th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>
                                            <input type="checkbox" class="form-check-input checkbox-group"
                                                value="${item.id}" id="${item.id}">
                                        </td>
                                        <td>${(item.registrationTown.name)!}</td>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.idNumber)!}</td>
                                        <td>${(item.subsidyStatus)!}</td>
                                        <td>${(item.subsidyYyy)!}年${(item.subsidyMonth.code)!}</td>
                                        <td>
                                            <#if (item.subsidyStatus != '未發放') >
                                                <button type="button" class="btn btn-outline-danger btn-sm delete-item">
                                                    <i class="fa-solid fa-pen-to-square fa-fw me-1"></i>
                                                    註銷
                                                </button>
                                            </#if>
                                        </td>
                                    </tr>
                                </#list>
                                </tbody>
                            </table>
                            <@tist.pagination page=page />
                        <#else>
                            <@tist.noResult />
                        </#if>
                    </div>
                </section>
                <section class="container-fluid">
                    <div class="page-main">
                        <div class="row g-2">
                            <div class="col-md-6 col-lg-4">
                                <div class="row g-2">
                                    <label for="conditionsyyy"
                                            class="col-sm-4 col-form-label">
                                        設定發放月份
                                    </label>
                                    <div class="col-sm-8">
                                            <div class="row g-2">
                                            <div class="col-lg-4">
                                                <div class="input-group" style="align-items: center;">
                                                    <@tist.text path="main.subsidyYyy" />年
                                                </div>
                                            </div>
                                            <div class="col-lg-4">
                                                <div class="input-group" style="align-items: center;">
                                                    <@tist.singleSelect path="main.subsidyMonth" options={"":"請選擇"}+monthTypeMap />
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-md-6 col-lg-4">
                                <div class="row g-2">
                                    <div class="form-button-center mt-3">
                                        <button type="button" class="btn btn-success"
                                            onclick="send('確定發放嗎?')">
                                            <i class="fa-solid fa-fw me-1 fa-check"></i>
                                            全部發放
                                        </button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
            </form>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>
</body>
</html>