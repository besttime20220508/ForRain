<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script>
        $(function () {
            $(".unbind-item").click(function (event) {
                event.preventDefault();
                var button = this;
                com.tist.util.ModalDialog.confirmUnBind(function () {
                    var url = $(button).attr("formaction");
                    $.getJSON(url, function (result) {
                        if (result) {
                            $(button).slideUp(200, function () {
                                $(this).remove();
                                var badge = $("ul.pagination span.badge");
                                badge.text(parseInt(badge.text()) - 1);
                            });
                        }
                    });
                });
            });
            $(".unNhi-item").click(function (event) {
                event.preventDefault();
                var button = this;
                com.tist.util.ModalDialog.confirmUnBind(function () {
                    var url = $(button).attr("formaction");
                    $.getJSON(url, function (result) {
                        if (result) {
                            $(button).slideUp(200, function () {
                                $(this).remove();
                                var badge = $("ul.pagination span.badge");
                                badge.text(parseInt(badge.text()) - 1);
                            });
                        }
                    });
                });
            });
        })
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form action="<@spring.url "/admin/hcc-user" />" method="POST">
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
                                            <div class="col-md-6 col-lg-6">
                                                <div class="row g-2">
                                                    <label for="conditionslike-user.department.name"
                                                           class="col-sm-4 col-form-label">
                                                        單位
                                                    </label>
                                                    <div class="col-sm-6">
                                                        <@tist.text path="queryContext.conditions[like-user.department.name]"
                                                        attributes='placeholder="請輸入..." ' />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-6">
                                                <div class="row g-2">
                                                    <label for="conditionslike-user.userId"
                                                           class="col-sm-4 col-form-label">
                                                        帳號
                                                    </label>
                                                    <div class="col-sm-6">
                                                        <@tist.text path="queryContext.conditions[like-user.userId]"
                                                        attributes='placeholder="請輸入..." ' />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-6">
                                                <div class="row g-2">
                                                    <label for="conditionslike-user.name"
                                                           class="col-sm-4 col-form-label">
                                                        姓名
                                                    </label>
                                                    <div class="col-sm-6">
                                                        <@tist.text path="queryContext.conditions[like-user.name]"
                                                        attributes='placeholder="請輸入..." ' />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-6">
                                            </div>
                                            <div class="col-md-6 col-lg-6">
                                                <div class="row g-2">
                                                    <label class="col-sm-4 col-form-label">
                                                        是否解綁自然人憑證
                                                    </label>
                                                    <div class="col-md-6">
                                                        <@tist.radioButtons path="queryContext.conditions[disablePin]" options={"true":"是", "false":"否"} />
                                                    </div>
                                                </div>
                                            </div>
                                            <div class="col-md-6 col-lg-6">
                                                <div class="row g-2">
                                                    <label class="col-sm-4 col-form-label">
                                                        是否解綁健保卡
                                                    </label>
                                                    <div class="col-md-6">
                                                        <@tist.radioButtons path="queryContext.conditions[disableNhi]" options={"true":"是", "false":"否"} />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                        <div class="inquire-footer">
                                            <@tist.crudButtons prefix="/admin/hcc-user" actions=["search","clear"] />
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
                                        <@spring.message "department.name" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "user.userid" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "user.name" />
                                    </th>
                                    <th class="text-center">
                                        <@spring.message "admin.index.function" />
                                    </th>
                                </tr>
                                </thead>
                                <tbody class="text-center">
                                <#list page.content as item>
                                    <tr>
                                        <td>${(item.user.department.name)!}</td>
                                        <td>${(item.user.userId)!}</td>
                                        <td>${(item.user.name)!}</td>
                                        <td class="col-md-3">
                                            <#if (item.pinCode)??>
                                                <button type="button"
                                                        class="btn btn-sm btn-raised btn-success unbind-item no-margin"
                                                        formaction="<@spring.url "/admin/hcc-user/unbind-card/${item.id}" />">
                                                    <i class="glyphicon glyphicon-remove"></i>
                                                    自然人憑證解除
                                                </button>
                                            </#if>
                                            <#if (item.nhiCode)??>
                                                <button type="button"
                                                        class="btn btn-sm btn-raised btn-success unNhi-item no-margin"
                                                        formaction="<@spring.url "/admin/hcc-user/unNhi-card/${item.id}" />">
                                                    <i class="glyphicon glyphicon-remove"></i>
                                                    健保卡解除
                                                </button>
                                            </#if>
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