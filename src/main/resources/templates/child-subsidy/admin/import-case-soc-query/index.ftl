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
                                            <@tist.crudButtons prefix="/admin/import-case-soc" actions=["search"] />
                                            <a href="#" onclick="exportSearchFile('<@spring.url '/admin/import-case-soc/export' />', '戶政資料.txt', '#form1')"class="btn btn-purple" title="戶政資料">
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
                                        鄉鎮市區
                                    </th>
                                    <th class="text-center">
                                        村里
                                    </th>
                                    <th class="text-center">
                                        個案編號
                                    </th>
                                    <th class="text-center">
                                        申請日期
                                    </th>
                                    <th class="text-center">
                                        案件狀態
                                    </th>
                                    <th class="text-center">
                                        兒童姓名
                                    </th>
                                    <th class="text-center">
                                        兒童ID
                                    </th>
                                    <th class="text-center">
                                        出生日期
                                    </th>
                                    <th class="text-center">
                                        核定日期
                                    </th>
                                    <th class="text-center">
                                        核定結果
                                    </th>
                                    <th class="text-center">
                                        核定不符合原因
                                    </th>
                                    <th class="text-center">
                                        核定子女 排行序
                                    </th>
                                    <th class="text-center">
                                        申請人1姓名
                                    </th>
                                    <th class="text-center">
                                        申請人1-ID
                                    </th>
                                    <th class="text-center">
                                        申請人1聯絡電話
                                    </th>
                                    <th class="text-center">
                                        申請人2姓名
                                    </th>
                                    <th class="text-center">
                                        申請人2-ID
                                    </th>
                                    <th class="text-center">
                                        申請人2聯絡電話
                                    </th>
                                    <th class="text-center">
                                        金融機構
                                    </th>
                                    <th class="text-center">
                                        局號
                                    </th>
                                    <th class="text-center">
                                        帳號
                                    </th>
                                    <th class="text-center">
                                        領款人姓名
                                    </th>
                                    <th class="text-center">
                                        領款人ID
                                    </th>
                                    <th class="text-center">
                                        核定年月起
                                    </th>
                                    <th class="text-center">
                                        核定年月迄
                                    </th>
                                    <th class="text-center">
                                        核定金額
                                    </th>
                                    <th class="text-center">
                                        核定文號
                                    </th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>
                                            ${(item.yyy)!}<br>
                                            ${(item.month.value)!}
                                        </td>
                                        <td>${(item.city)!}</td>
                                        <td>${(item.village)!}</td>
                                        <td>${(item.number)!}</td>
                                        <td>${(item.applyDate)!}</td>
                                        <td>${(item.status)!}</td>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.idNumber)!}</td>
                                        <td>${(item.birthday)!}</td>
                                        <td>${(item.approvalDate)!}</td>
                                        <td>${(item.approvalResult)!}</td>
                                        <td>${(item.approvalReason)!}</td>
                                        <td>${(item.childrenSort)!}</td>
                                        <td>${(item.name1)!}</td>
                                        <td>${(item.idNumber1)!}</td>
                                        <td>${(item.phone1)!}</td>
                                        <td>${(item.name2)!}</td>
                                        <td>${(item.idNumber2)!}</td>
                                        <td>${(item.phone2)!}</td>
                                        <td>${(item.organization)!}</td>
                                        <td>${(item.postOfficeNumber)!}</td>
                                        <td>${(item.postOfficeAccount)!}</td>
                                        <td>${(item.paymentName)!}</td>
                                        <td>${(item.paymentIdNumber)!}</td>
                                        <td>${(item.approvalDateStart)!}</td>
                                        <td>${(item.approvalDateEnd)!}</td>
                                        <td>${(item.amount)!}</td>
                                        <td>${(item.approvalNumber)!}</td>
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