<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/role-rule.js" />"></script>
    <script>
        rulesJson = ${rulesJson?no_esc};
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form action="<@spring.url "/admin/role/rule" />" method="POST">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <@spring.formHiddenInput path="role.id" />
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="panel-heading">
                        <@tist.returnButton href="/admin/role/index" />
                    </div>
                    <div class="con_main container">
                        <div class="con-box">
                            <div class="panel panel-default">
                                <div class="panel-body">
                                    <div id="ruleTree"></div>
                                    <button id="updateRule" type="button" class="btn btn-raised btn-info">
                                        <i class="fa-solid fa-edit fa-fw me-1"></i>
                                        <@spring.message "admin.button.edit" />
                                    </button>
                                </div>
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
