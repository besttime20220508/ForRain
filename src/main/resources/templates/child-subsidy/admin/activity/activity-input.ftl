<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url '/js/admin/activity.js' />"></script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (main.id)??>
                <#assign action="/admin/activity/update" />
            <#else>
                <#assign action="/admin/activity/add" />
            </#if>

            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                <@spring.formHiddenInput path="main.id" />

                <section class="container-fluid">
                    <h2 class="mb-4 text-dark fw-bold">活動資訊管理</h2>

                    <table class="table table-borderless align-middle w-100">
                        <tbody>
                            <tr>
                                <th style="width:15%; white-space:nowrap;">發布單位</th>
                                <td>
                                    <@tist.text path="main.publisher" attributes='required' />
                                </td>
                            </tr>

                            <tr>
                                <th>活動資訊</th>
                                <td>
                                    <@tist.text path="main.title" attributes='required' />
                                </td>
                            </tr>

                            <tr>
                                <th>發布日期</th>
                                <td>
                                    <div class="d-flex align-items-center gap-3">
                                        <@tist.dateText path="main.date" attributes='required placeholder=請輸入開始日期...' />
                                        <span class="mx-2 fw-bold">～</span>
                                        <@tist.dateText path="main.effectiveEndDate" attributes='required placeholder=請輸入結束日期...' />
                                    </div>
                                </td>
                            </tr>

                            <tr>
                                <th>內容</th>
                                <td>
                                    <@tist.textarea path="main.content" attributes='rows=8 required' />
                                </td>
                            </tr>

                            <tr>
                                <th>附件</th>
                                <td>
                                    <@tist.singleFile path="main.file" attributes='' read='' />
                                </td>
                            </tr>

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
