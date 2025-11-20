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
            <form id="form1" action="<@spring.url "/admin/import-case-edu-query" />" method="POST">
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
                                            <@tist.crudButtons prefix="/admin/import-case-edu-query" actions=["search"] />
                                            <a href="#" onclick="exportSearchFile('<@spring.url '/admin/import-case-edu-query/export' />', '戶政資料.txt', '#form1')"class="btn btn-purple" title="戶政資料">
                                                戶政資料匯出
                                            </a>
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
                                        行政區
                                    </th>
                                    <th class="text-center">
                                        幼兒姓名
                                    </th>
                                    <th class="text-center">
                                        幼兒身分證字號
                                    </th>
                                    <th class="text-center">
                                        幼兒出生日期
                                    </th>
                                    <th class="text-center">
                                        撥款日期
                                    </th>
                                    <th class="text-center">
                                        金融機構名稱
                                    </th>
                                    <th class="text-center">
                                        金融機構代碼
                                    </th>
                                    <th class="text-center">
                                        帳號
                                    </th>
                                    <th class="text-center">
                                        受款人ID
                                    </th>
                                    <th class="text-center">
                                        戶名(受款人)
                                    </th>
                                    <th class="text-center">
                                        申請案號
                                    </th>
                                    <th class="text-center">
                                        申請日
                                    </th>
                                    <th class="text-center">
                                        類型
                                    </th>
                                    <th class="text-center">
                                        幼兒身分屬性
                                    </th>
                                    <th class="text-center">
                                        本次發放月份
                                    </th>
                                    <th class="text-center">
                                        發放金額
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
                                        <td>${(item.village)!}</td>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.idNumber)!}</td>
                                        <td>${(item.birthday)!}</td>
                                        <td>${(item.releaseDate)!}</td>
                                        <td>${(item.organization)!}</td>
                                        <td>${(item.organizationCode)!}</td>
                                        <td>${(item.postOfficeAccount)!}</td>
                                        <td>${(item.paymentIdNumber)!}</td>
                                        <td>${(item.paymentName)!}</td>
                                        <td>${(item.number)!}</td>
                                        <td>${(item.applyDate)!}</td>
                                        <td>${(item.type)!}</td>
                                        <td>${(item.identity)!}</td>
                                        <td>${(item.releaseYM)!}</td>
                                        <td>${(item.amount)!}</td>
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