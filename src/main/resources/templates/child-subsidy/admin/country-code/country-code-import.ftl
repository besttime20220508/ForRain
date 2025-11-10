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
            <form role="form" action="<@spring.url "/admin/country-code/import" />" method="POST"
                  enctype="multipart/form-data" class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <section class="container-fluid">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                </section>
                <section class="container">
                    <div class="page-header">
                        <@tist.returnButton href="/admin/country-code/index" />
                    </div>
                    <button type="submit" class="btn btn-raised btn-info">
                        <i class="fa-solid fa-file-import fa-fw me-1"></i>
                        <@spring.message "admin.button.start-import" />
                    </button>
                    <div class="panel panel-default">
                        <div class="panel-body">
                            <div class="table-responsive">
                                <table class="table table-striped table-bordered table-hover">
                                    <tr>
                                        <th colspan="4">
                                            <@spring.message "admin.form.import-file" />
                                        </th>
                                    </tr>
                                    <tr>
                                        <td>
                                            <@tist.singleFile path="file" attributes="required" />
                                        </td>
                                    </tr>
                                </table>
                            </div>
                        </div>
                    </div>
                </section>
            </form>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>
</body>
</html>
