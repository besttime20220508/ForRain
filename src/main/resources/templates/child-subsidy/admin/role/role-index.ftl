<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/role.js" />"></script>
    <script>
        rolesJson = ${rolesJson?no_esc};
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form action="<@spring.url "/admin/role" />" method="POST">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="con_main container">
                        <div class="con-box">
                            <div class="panel panel-default">
                                <div class="panel-body">
                                    <div id="roleTree"></div>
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

<div class="modal fade" id="roleModal" tabindex="-1">
    <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
        <div class="modal-content">
            <div class="modal-header">
                <div class="h5 modal-title">編輯</div>
                <button type="button" class="btn-close" data-bs-dismiss="modal"
                        aria-label="關閉確認互動視窗"></button>
            </div>
            <div class="modal-body">
                <div class="w-100 justify-content-center align-items-center">
                    <form class="form-horizontal">
                        <input type="hidden" name="id"/>
                        <input type="hidden" name="sort"/>
                        <div class="form-group">
                            <label class="col-sm-3">
                                <@spring.message "role.no" />
                            </label>
                            <div class="col-sm-9">
                                <input type="text" name="no" class="form-control"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3">
                                <@spring.message "role.name" />
                            </label>
                            <div class="col-sm-9">
                                <input type="text" name="name" class="form-control"/>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
            <div class="modal-footer">
                <button type="submit" id="updateRole" class="btn btn-raised btn-primary">
                    <i class="fa-solid fa-edit fa-fw me-1"></i>
                    <@spring.message "admin.button.edit" />
                </button>
                <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal">
                    <i class="fa-solid fa-xmark fa-fw me-1"></i>
                    <@spring.message "admin.button.cancel" />
                </button>
            </div>
        </div>
    </div>
</div>
</body>
</html>
