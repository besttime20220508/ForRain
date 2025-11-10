<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url '/js/admin/questionsanswers.js' />"></script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (main.id)??>
                <#assign action="/admin/questionsanswers/update" />
            <#else>
                <#assign action="/admin/questionsanswers/add" />
            </#if>

            <form id="form1" action="<@spring.url action />" method="post" class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                <@spring.formHiddenInput path="main.id" />

                <section class="container-fluid">
                    <h2 class="mb-4 text-dark fw-bold">問答管理</h2>

                    <table class="table table-borderless align-middle w-100">
                        <tbody>
                            <!-- 發布單位 -->
                            <tr>
                                <th style="width:15%; white-space:nowrap;">發布單位</th>
                                <td>
                                    <@tist.text path="main.department" attributes='required placeholder=請輸入發布單位' />
                                </td>
                            </tr>

                            <!-- 問題內容 -->
                            <tr>
                                <th>問題內容</th>
                                <td>
                                    <@tist.textarea path="main.question" attributes='required rows=3 placeholder=請輸入問題內容' />
                                </td>
                            </tr>

                            <!-- 回覆內容 -->
                            <tr>
                                <th>回覆內容</th>
                                <td>
                                    <@tist.textarea path="main.answer" attributes='required rows=4 placeholder=請輸入回覆內容' />
                                </td>
                            </tr>

                            <!-- 儲存按鈕 -->
                            <tr>
                                <th></th>
                                <td class="text-center">
                                    <button type="submit" class="btn btn-success px-5">
                                        <i class="bi bi-lightning-charge"></i> 儲存
                                    </button>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </section>
            </form>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>
</body>
</html>
