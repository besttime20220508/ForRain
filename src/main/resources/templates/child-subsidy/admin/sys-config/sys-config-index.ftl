<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/sys-config.js" />"></script>
    <script>
        configsJson = ${configsJson?no_esc};
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <section class="container">
                <div class="page-header">
                    <@tist.currentBreadCrumb items = navMenus />
                </div>
                <div class="panel-heading">
                    <@tist.crudButtons prefix="/admin/sys-config" actions=["import"] />
                </div>
                <div class="con_main container">
                    <div class="con-box">
                        <div class="panel panel-default">
                            <div class="panel-body">
                                <div id="sysConfigTree"></div>
                            </div>
                        </div>
                    </div>
                </div>
            </section>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>

<div class="modal fade" id="configModal" tabindex="-1">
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
                            <label class="col-sm-3 required">參數編號</label>
                            <div class="col-sm-9">
                                <input type="text" name="no" class="form-control"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 required">參數名稱</label>
                            <div class="col-sm-9">
                                <input type="text" name="name" class="form-control"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3">停用</label>
                            <div class="col-sm-9">
                                <div class="radioBtn">
                                    <input type="radio" id="disabled_true" name="disabled" value="true"/>
                                    <label for="disabled_true" class="radio-inline">是</label>
                                    <input type="radio" id="disabled_false" name="disabled" value="false"/>
                                    <label for="disabled_false" class="radio-inline">否</label>
                                </div>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 required">關聯代碼1</label>
                            <div class="col-sm-9">
                                <input type="text" name="code1" class="form-control"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 required">關聯代碼2</label>
                            <div class="col-sm-9">
                                <input type="text" name="code2" class="form-control"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3 required">關聯代碼3</label>
                            <div class="col-sm-9">
                                <input type="text" name="code3" class="form-control"/>
                            </div>
                        </div>

                        <div class="form-group">
                            <label class="col-sm-3">備註</label>
                            <div class="col-sm-9">
                                <textarea class="form-control" name="note" rows="3"></textarea>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
            <div class="modal-footer">
                <button type="submit" id="updateSysConfig" class="btn btn-primary">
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