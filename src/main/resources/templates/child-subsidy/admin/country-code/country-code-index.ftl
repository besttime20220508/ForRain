<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/country-code.js" />"></script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form action="<@spring.url "/admin/country-code" />" method="POST">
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
                                                    <label for="conditionslike-code" class="col-sm-4 col-form-label">
                                                        <@spring.message "country.code" />
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text
                                                        path="queryContext.conditions[like-code]"
                                                        attributes='placeholder="請輸入..." '/>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionslike-name" class="col-sm-4 col-form-label">
                                                        <@spring.message "country.name" />
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text
                                                        path="queryContext.conditions[like-name]"
                                                        attributes='placeholder="請輸入..." '/>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inquire-footer">
                                            <@tist.crudButtons prefix="/admin/country-code" actions=["add","export","import","search","clear"] />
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
                                        <@spring.message "country.parent.name" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "country.code" />
                                        <@spring.formHiddenInput path="queryContext.sorts[code]" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "country.name" />
                                        <@spring.formHiddenInput path="queryContext.sorts[name]" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "admin.index.sort" />
                                        <@spring.formHiddenInput path="queryContext.sorts[sort]" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "admin.config.disabled" />
                                        <@spring.formHiddenInput path="queryContext.sorts[disabled]" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "admin.index.function" />
                                    </th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.parent.name)!}</td>
                                        <td>${(item.code)!}</td>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.sort)!}</td>
                                        <td>${(item.disabledDescription)!}</td>
                                        <td class="col-md-3">
                                            <@tist.baseRowButtons updateUrl="/admin/country-code/update/${item.id}" deleteUrl="/admin/country-code/delete/${item.id}" />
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