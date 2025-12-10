<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url '/js/admin/announcement.js' />"></script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (main.id)??>
                <#assign action="/admin/announcement/update" />
            <#else>
                <#assign action="/admin/announcement/add" />
            </#if>

            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                <@spring.formHiddenInput path="main.id" />

                <section class="container-fluid">
                    <h2 class="mb-4 text-dark fw-bold">公告管理</h2>

                    <table class="table table-borderless align-middle w-100">
                        <tbody>
                            <tr>
                                <th style="width:15%; white-space:nowrap;">公告類別</th>
                                <td>
                                    <div class="d-flex align-items-center">
                                        <label class="me-3">
                                            <input type="checkbox" name="homeType" value="true"
                                                <#if main.homeType?? && main.homeType>checked</#if> /> 民眾公告
                                        </label>
                                        <label>
                                            <input type="checkbox" name="adminType" value="true"
                                                <#if main.adminType?? && main.adminType>checked</#if> /> 後台公告
                                        </label>
                                    </div>
                                </td>
                            </tr>

                            <tr>
                                <th>發布單位</th>
                                <td>
                                    <@tist.text path="main.publisher" attributes='required' />
                                </td>
                            </tr>
                            <tr>
                                <th>標題</th>
                                <td>
                                    <@tist.text path="main.title" attributes='required' />
                                </td>
                            </tr>

                            <tr>
                                <th>發布日期</th>
                                <td>
                                    <div class="d-flex align-items-center gap-3">
                                        <@tist.dateText path="main.date" attributes='required placeholder=請輸入...' />
                                        <span class="mx-2 fw-bold">～</span>
                                        <@tist.dateText path="main.effectiveEndDate" attributes='required placeholder=請輸入...' />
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
                                    <button type="submit" class="btn btn-success px-5">儲存</button>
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
