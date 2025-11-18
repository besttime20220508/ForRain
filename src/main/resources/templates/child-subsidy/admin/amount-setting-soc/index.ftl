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
            <form action="<@spring.url '/admin/amount-setting-soc' />" method="POST">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>

                <section class="container-fluid">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items=navMenus />
                        <ul class="list-inline float-end mb-0">
                            <li class="list-inline-item">
                                <a href="<@spring.url '/admin/amount-setting-soc/add' />" class="btn btn-primary">
                                    <i class="fa-solid fa-plus"></i> 新增
                                </a>
                            </li>
                        </ul>
                    </div>
                </section>
                
                <section class="container-fluid">
                    <div class="page-main">
                        <#if (page?? && page.totalElements > 0)>
                            <table class="table table-rwd table-bordered table-striped">
                                <thead>
                                <tr>
                                    <th class="text-center">年度</th>
                                    <th class="text-center">0-2歲金額</th>
                                    <th class="text-center">2.1-6歲金額</th>
                                    <th class="text-center">功能</th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.yyy)!""}</td>
                                        <td>${(item.amountSoc)!""}</td>
                                        <td>${(item.amountEdu)!""}</td>
                                        <td>
                                            <@tist.baseRowButtons
                                                updateUrl="/admin/amount-setting-soc/update/${item.id}" />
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
