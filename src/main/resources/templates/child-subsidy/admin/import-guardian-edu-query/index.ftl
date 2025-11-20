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
            <form action="<@spring.url "/admin/import-guardian-edu-query" />" method="POST">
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
                                            <@tist.crudButtons prefix="/admin/import-guardian-edu-query" actions=["search"] />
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
                                        鄉鎮市區
                                    </th>
                                    <th class="text-center">
                                        統號
                                    </th>
                                    <th class="text-center">
                                        身分證字號
                                    </th>
                                    <th class="text-center">
                                        姓名
                                    </th>
                                    <th class="text-center">
                                        出生日期
                                    </th>
                                    <th class="text-center">
                                        父身分證字號
                                    </th>
                                    <th class="text-center">
                                        父姓名
                                    </th>
                                    <th class="text-center">
                                        母身分證字號
                                    </th>
                                    <th class="text-center">
                                        母姓名
                                    </th>
                                    <th class="text-center" colspan="5">
                                        戶籍地址
                                    </th>
                                    <th class="text-center">
                                        遷入日期
                                    </th>
                                    <th class="text-center">
                                        父遷入本市縣日期
                                    </th>
                                    <th class="text-center">
                                        母遷入本市縣日期
                                    </th>
                                    <th class="text-center">
                                        監護人身分證字號
                                    </th>
                                    <th class="text-center">
                                        監護人姓名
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
                                        <td>${(item.number)!}</td>
                                        <td>${(item.idNumber)!}</td>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.birthday)!}</td>
                                        <td>${(item.idNumber1)!}</td>
                                        <td>${(item.name1)!}</td>
                                        <td>${(item.idNumber2)!}</td>
                                        <td>${(item.name2)!}</td>
                                        <td>${(item.villageCode)!}</td>
                                        <td>${(item.village)!}</td>
                                        <td>${(item.lin)!}</td>
                                        <td>${(item.linDesc)!}</td>
                                        <td>${(item.addr)!}</td>
                                        <td>${(item.moveInDate)!}</td>
                                        <td>${(item.moveInCityDate1)!}</td>
                                        <td>${(item.moveInCityDate2)!}</td>
                                        <td>${(item.idNumber3)!}</td>
                                        <td>${(item.name3)!}</td>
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