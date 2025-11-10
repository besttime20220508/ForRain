<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url '/js/admin/fileupload.js' />"></script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (main.id)??>
                <#assign action="/admin/fileupload/update" />
            <#else>
                <#assign action="/admin/fileupload/add" />
            </#if>

            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                <@spring.formHiddenInput path="main.id" />

                <section class="container-fluid">
                    <h2 class="mb-4 text-dark fw-bold">檔案上傳管理</h2>

                    <table class="table table-borderless align-middle w-100">
                        <tbody>
                            <tr>
                                <th style="width:15%; white-space:nowrap;">發布單位</th>
                                <td>
                                    <@tist.text path="main.department" attributes='required placeholder=請輸入發布單位' />
                                </td>
                            </tr>

                            <tr>
                                <th>檔案說明</th>
                                <td>
                                    <@tist.text path="main.description" attributes='required placeholder=請輸入檔案說明' />
                                </td>
                            </tr>

                            <tr>
                                <th>檔案上傳</th>
                                <td>
                                    <@tist.singleFile path="main.file" attributes='required' read='' />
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
