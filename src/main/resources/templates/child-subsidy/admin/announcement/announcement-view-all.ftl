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
            <form action="<@spring.url '/admin/announcement/view-all' />" method="POST">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>

                <section class="container-fluid">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items=navMenus />
                        <ul class="list-inline"></ul>
                    </div>
                </section>

                <section class="container-fluid">
                    <div class="page-main">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h5 class="fw-bold mb-0">公告列表</h5>
                            <div>
                                <@tist.pageSize />
                                <a href="/admin/announcement/add" class="btn btn-primary ms-2">
                                    <i class="fa fa-plus"></i> 新增公告
                                </a>
                            </div>
                        </div>

                        <#if (page?? && page.totalElements > 0)>
                            <table class="table table-bordered table-striped align-middle text-center">
                                <thead>
                                    <tr>
                                        <th class="text-center">功能</th>
                                        <th class="text-center">發布日期</th>
                                        <th class="text-center">結束日期</th>
                                        <th class="text-center">標題</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <#list page.content as item>
                                        <tr>
                                            <td>
                                                <@tist.baseRowButtons 
                                                    viewUrl="/admin/announcement/view/${item.id}" 
                                                    updateUrl="/admin/announcement/update/${item.id}"
                                                    deleteUrl="/admin/announcement/delete/${item.id}" />
                                            </td>
                                            <td>${(item.date)!""}</td>
                                            <td>${(item.endDate)!""}</td>
                                            <td>${(item.title)!""}</td>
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
