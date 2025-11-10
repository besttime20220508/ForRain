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
            <form action="<@spring.url "/admin/operation-log" />" method="POST">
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
                                                    <label for="conditionslike-name" class="col-sm-4 col-form-label">
                                                        操作者姓名
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text path="queryContext.conditions[like-name]"
                                                        attributes='placeholder="請輸入..." '/>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionslike-userId" class="col-sm-4 col-form-label">
                                                        操作者帳號
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text path="queryContext.conditions[like-userId]"
                                                        attributes='placeholder="請輸入..." '/>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionslike-departmentName"
                                                           class="col-sm-4 col-form-label">
                                                        單位名稱
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.text path="queryContext.conditions[like-departmentName]"
                                                        attributes='placeholder="請輸入..." '/>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-8">
                                                <div class="row g-2">
                                                    <label for="conditionsafter-createTime"
                                                           class="col-sm-2 col-form-label">
                                                        操作日期
                                                    </label>
                                                    <div class="col-sm-6">
                                                        <@tist.betweenDateText startPath="queryContext.conditions[after-createTime]"
                                                        endPath="queryContext.conditions[before-createTime]" />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsoperationMenu"
                                                           class="col-sm-4 col-form-label">
                                                        操作選單類型
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.singleSelect path="queryContext.conditions[operationMenu]" options={"":"請選擇"}+operationMenuMap/>
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-4">
                                                <div class="row g-2">
                                                    <label for="conditionsoperationAction"
                                                           class="col-sm-4 col-form-label">
                                                        操作動作
                                                    </label>
                                                    <div class="col-sm-8">
                                                        <@tist.singleSelect path="queryContext.conditions[operationAction]" options={"":"請選擇"}+operationActionMap/>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inquire-footer">
                                            <@tist.crudButtons prefix="/admin/operation-log" actions=["search","clear"] />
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
                                    <th class="text-center">單位</th>
                                    <th class="text-center">帳號</th>
                                    <th class="text-center">姓名</th>
                                    <th class="text-center">IP</th>
                                    <th class="text-center">選單</th>
                                    <th class="text-center">動作</th>
                                    <th class="text-center">說明</th>
                                    <th class="text-center">時間</th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.departmentName)!}</td>
                                        <td>${(item.userId)!}</td>
                                        <td>${(item.name)!}</td>
                                        <td>${(item.remoteIp)!}</td>
                                        <td>${(item.operationMenu)!}</td>
                                        <td>${(item.operationAction)!}</td>
                                        <td>${(item.note)!}</td>
                                        <td>${(item.createTime?substring(0,9))!} ${(item.createTime?substring(9))!}</td>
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
        <@tist.setChoicesSelectors choicesSelectors=['#conditionsoperationMenu','#conditionsoperationAction']/>
    </div>
</div>
</body>
</html>
