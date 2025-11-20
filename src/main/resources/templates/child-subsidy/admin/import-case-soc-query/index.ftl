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
            <form action="<@spring.url "/admin/import-case-soc-query" />" method="POST">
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
                                                    <label for="conditionsyyy"
                                                           class="col-sm-4 col-form-label">
                                                        匯入年分
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text path="queryContext.conditions[yyy]" attributes='placeholder="請輸入..." ' />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsmonth"
                                                           class="col-sm-4 col-form-label">
                                                        匯入月份
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.singleSelect path="queryContext.conditions[month]" options=monthTypeMap />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inquire-footer">
                                            <@tist.crudButtons prefix="/admin/import-case-soc-query" actions=["search"] />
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
                                        匯入年月
                                    </th>
                                    <th class="text-center">
                                        鄉鎮市區村里
                                    </th>
                                    <th class="text-center">
                                        個案編號
                                    </th>
                                    <th class="text-center">
                                        姓名
                                    </th>
                                    <th class="text-center">
                                        身分證字號
                                    </th>
                                    <th class="text-center">
                                        出生日期
                                    </th>
                                    <th class="text-center">
                                        補助年月
                                    </th>
                                    <th class="text-center">
                                        金流狀況
                                    </th>
                                    <th class="text-center">
                                        補助金額
                                    </th>
                                    <th class="text-center">
                                        帳戶姓名
                                    </th>
                                    <th class="text-center">
                                        帳戶身分證號
                                    </th>
                                    <th class="text-center">
                                        局號
                                    </th>
                                    <th class="text-center">
                                        帳號
                                    </th>
                                    <th class="text-center">
                                        備註
                                    </th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>
                                            ${(item.yyy)!}<br>
                                            ${(item.month.code)!}
                                        </td>
                                        <td>${(item.cityVillage)!}</td>
                                        <td>${(item.number)!}</td>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.idNumber)!}</td>
                                        <td>${(item.birthday)!}</td>
                                        <td>${(item.subsidyYyyMonth)!}</td>
                                        <td>${(item.status)!}</td>
                                        <td>${(item.amount)!}</td>
                                        <td>${(item.accountName)!}</td>
                                        <td>${(item.accountIdNumber)!}</td>
                                        <td>${(item.postOfficeNumber)!}</td>
                                        <td>${(item.postOfficeAccount)!}</td>
                                        <td>${(item.remark)!}</td>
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