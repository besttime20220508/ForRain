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
            <form action="<@spring.url "/admin/import-comparison-edu" />" method="POST">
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
                <section class="container-fluid">
                    <div class="page-main">
                        <div class="table-header">
                        </div>
                        <table class="table table-rwd table-bordered table-striped">
                            <thead>
                            <tr>
                                <th class="text-center">
                                    處室
                                </th>
                                <th class="text-center">
                                    中央撥款<br>
                                    資料匯入
                                </th>
                                <th class="text-center">
                                    戶政父母請求檔<br>
                                    中央申請資料
                                </th>
                                <th class="text-center">
                                    戶政父母匯入<br>
                                    托補資料匯入
                                </th>
                                <th class="text-center">
                                    戶政請求檔
                                </th>
                                <th class="text-center">
                                    戶政資料匯入
                                </th>
                            </tr>
                            </thead>
                            <tbody class="text-center">
                            <#list list as item>
                                <tr>
                                    <td>${(item.type)!}</td>
                                    <td>${item.step1}</td>
                                    <td>${item.step2}</td>
                                    <td>${item.step3}</td>
                                    <td>${item.step4}</td>
                                    <td>${item.step5}</td>
                                </tr>
                            </#list>
                            </tbody>
                        </table>
                    </div>
                </section>
                <section class="container-fluid">
                    <div class="page-main">
                        <div class="table-header">
                        </div>
                        <div class="form-button-center mt-3">
                            <button type="submit" class="btn btn-green" formaction="<@spring.url "/admin/import-comparison-edu" />">
                                進行比對
                            </button>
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