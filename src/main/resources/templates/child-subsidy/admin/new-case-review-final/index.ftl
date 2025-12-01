<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form action="<@spring.url "/admin/new-case-review-final" />" method="POST">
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
                                                    <label for="conditionslike-name"
                                                           class="col-sm-4 col-form-label">
                                                        幼兒/監護人身分證姓名
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text path="queryContext.conditions[like-name]" attributes='placeholder="請輸入..." ' />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                </div>
                                            </div>
                                        </div>
                                        <div class="row g-2">
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsregistrationTown" class="col-sm-4 col-form-label">
                                                        幼兒鄉鎮
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.singleSelect path="queryContext.conditions[registrationTown.id]" options={"":"全部"}+townMap />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsbirthday" class="col-sm-4 col-form-label">
                                                        幼兒生日
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.dateText path="queryContext.conditions[birthday]" attributes='placeholder=請輸入... '/>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="row g-2">
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionslike-name"
                                                           class="col-sm-4 col-form-label">
                                                        審核狀態
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.singleSelect path="queryContext.conditions[status]" options={"":"全部"}+newCaseStatusType />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inquire-footer">
                                            <@tist.crudButtons prefix="/admin/new-case-review-final" actions=["search"] />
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
                                        監護人1姓名<br>
                                        監護人2姓名
                                    </th>
                                    <th class="text-center">
                                        監護人1身分證<br>
                                        監護人2身分證
                                    </th>
                                    <th class="text-center">
                                        幼兒姓名
                                    </th>
                                    <th class="text-center">
                                        幼兒身分證
                                    </th>
                                    <th class="text-center">
                                        幼兒出生日期
                                    </th>
                                    <th class="text-center">
                                        幼兒縣市
                                    </th>
                                    <th class="text-center">
                                        幼兒鄉鎮
                                    </th>
                                    <th class="text-center">
                                        案件類別
                                    </th>
                                    <th class="text-center">
                                        審核狀態
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "admin.index.function" />
                                    </th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.name1)!}<br>${(item.name2)!}</td>
                                        <td>${(item.idNumber1)!}<br>${(item.idNumber2)!}</td>
                                        <td>${item.name}</td>
                                        <td>${item.idNumber}</td>
                                        <td>${item.birthday}</td>
                                        <td>${item.registrationCity.name}</td>
                                        <td>${item.registrationTown.name}</td>
                                        <td>${item.type}</td>
                                        <td>${item.status}</td>
                                        <td>
                                            <#if item.status == '完成初審' && (item.type == '線上申請' || item.subType == '專案案件')>
                                                <@tist.baseRowButtons approveUrl="/admin/new-case-review-final/update/${item.id}" />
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
            </form>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>
</body>
</html>