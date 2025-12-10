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
            <form id="form1" action="<@spring.url "/admin/import-household-registration-edu/import" />" method="POST" enctype="multipart/form-data">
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
                                        <div class="row g-2">
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="file"
                                                           class="col-sm-4 col-form-label">
                                                        選擇檔案
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.singleFile path="file" attributes="required" />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inquire-footer">
                                            <button type="submit" class="btn btn-primary">匯入</button>
                                            <a href="#" onclick="exportSearchFile('<@spring.url '/admin/import-household-registration-edu/export' />', '請求檔案.txt', '#form1')"class="btn btn-purple" title="請求檔案">
                                                請求檔案匯出
                                            </a>
                                            <@tist.modalSubmitButton formactionUrl="/admin/import-household-registration-edu/delete" btnText="刪除"
                                                modalTitle="提示訊息" modalMessage="確定要刪除嗎?" action="delete" btnClass="btn btn-outline-danger"/>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
                <section class="container-fluid">
                    <div class="page-main">
                        <#if (page?? && page.totalElements> 0 ) >
                            <table class="table table-rwd table-bordered table-striped">
                                <thead>
                                <tr>
                                    <th>
                                        匯入年月
                                    </th>
                                    <th>
                                        匯入資訊
                                    </th>
                                    <th>
                                        匯入時間
                                    </th>
                                    <th>
                                        匯入姓名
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
                                        <td>${item.importInfo()!}</td>
                                        <td>${item.createTime!}</td>
                                        <td>${item.createUserId!}</td>
                                    </tr>
                                </#list>
                                </tbody>
                            </table>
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