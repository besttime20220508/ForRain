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
            <!-- 查詢表單-->
            <form action="<@spring.url '/admin/questionsanswers/index' />" method="get">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />

                <section class="container-fluid mb-3">
                    <h2 class="fw-bold text-dark">問答編輯管理</h2>
                </section>

                <!--查詢欄位 -->
                <section class="container-fluid mb-2">
                    <div class="mb-2">
                        <label class="fw-bold me-2">問題內容</label>
                        <input type="text" name="question" value="${(param.question)!''}" 
                               class="form-control d-inline-block" style="width:260px;"
                               placeholder="" />
                    </div>

                    <!-- 查詢按鈕 -->
                    <div class="text-center">
                        <button type="submit" class="btn btn-success px-4">查詢</button>
                    </div>
                </section>

                <!-- 導向 /index/{id} -->
                <#if main??>
                    <section class="container-fluid mt-4">
                        <div class="card shadow-sm mb-4">
                            <div class="card-body">
                                <!-- 問題內容 -->
                                <h5 class="fw-bold mb-3 text-primary">
                                    ${(main.question)!""}
                                </h5>
                                <!-- 答案內容 -->
                                <div class="border-top pt-3">
                                    <p class="mb-0">
                                        ${(main.answer)!""}
                                    </p>
                                </div>
                                <!-- 返回列表 -->
                                <div class="text-end mt-3">
                                    <a href="<@spring.url '/admin/questionsanswers/index' />"
                                       class="btn btn-secondary btn-sm">
                                        返回列表
                                    </a>
                                </div>
                            </div>
                        </div>
                    </section>
                <#else>
                    <section class="container-fluid position-relative mt-4">
                        <div class="text-end mb-1" style="margin-right: 15px;">
                            <a href="<@spring.url '/admin/questionsanswers/add' />"
                               class="btn btn-primary">
                                <i class="fa-solid fa-plus"></i> 新增
                            </a>
                        </div>

                        <div class="page-main">
                            <#if (page?? && page.totalElements > 0)>
                                <table class="table table-bordered table-striped text-center align-middle">
                                    <thead style="background-color:#4B0082; color:white;">
                                        <tr>
                                            <th style="width:30%;">發布單位</th>
                                            <th style="width:50%;">問題內容</th>
                                            <th style="width:20%;">功能</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <#list page.content as item>
                                            <tr>
                                                <td>${(item.department)!""}</td>
                                                <td>${(item.question)!""}</td>
                                                <td>
                                                    <@tist.baseRowButtons
                                                        updateUrl="/admin/questionsanswers/update/${item.id}"
                                                        deleteUrl="/admin/questionsanswers/delete/${item.id}" />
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
                </#if>
            </form>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>
</body>
</html>
