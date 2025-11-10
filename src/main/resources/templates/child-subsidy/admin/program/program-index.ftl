<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/program.js" />"></script>
    <script>
        programsJson = ${programsJson?no_esc};
        requestMapsJson = ${requestMapsJson?no_esc};
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form action="<@spring.url "/admin/program" />" method="POST">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="con_main container">
                        <div class="con-box">
                            <div class="panel panel-default">
                                <div class="panel-body">
                                    <div id="programTree"></div>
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
<div class="modal fade" id="programModal" tabindex="-1">
    <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
        <div class="modal-content">
            <div class="modal-header">
                <div class="h5 modal-title">編輯</div>
                <button type="button" class="btn-close" data-bs-dismiss="modal"
                        aria-label="關閉確認互動視窗"></button>
            </div>
            <div class="modal-body">
                <div class="w-100 justify-content-center align-items-center">
                    <form id="form1" class="form-horizontal tist-validate">
                        <input type="hidden" name="id"/>
                        <input type="hidden" name="sort"/>
                        <input type="hidden" name="icon" value="desktop"/>
                        <div class="form-group">
                            <label class="col-sm-3">
                                <@spring.message "program.icon" />
                            </label>
                            <div class="col-sm-9">
                                <div class="btn-group">
                                    <button type="button"
                                            class="btn btn-raised btn-primary btn-lg iconpicker-component"><i
                                                class="fa fa-fw fa-desktop"></i></button>
                                    <button type="button"
                                            class="icp icp-dd btn btn-raised btn-primary btn-lg dropdown-toggle"
                                            data-selected="fa-desktop" data-bs-toggle="dropdown" aria-expanded="false">
                                        <span class="caret"></span>
                                        <span class="sr-only">Toggle Dropdown</span>
                                    </button>
                                    <div class="dropdown-menu"></div>
                                </div>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-sm-3">
                                <@spring.message "program.large-icon" />
                            </label>
                            <div class="col-sm-9">
                                <input type="text" name="largeIcon" class="form-control"/>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-sm-3">
                                <@spring.message "program.name" />
                            </label>
                            <div class="col-sm-9">
                                <input type="text" name="name" class="form-control"/>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-sm-3">
                                <@spring.message "program.link" />
                            </label>
                            <div class="col-sm-9">
                                <div class="input-group">
                                    <div class="radio input-group-addon">
                                        <label>
                                            <input id="radioUrl" type="radio" name="urlType" value="0"
                                                   class="form-check-input">
                                            <@spring.message "program.url" />
                                        </label>
                                    </div>
                                    <input type="text" id="program-url" name="url" class="form-control"/>
                                </div>
                                <div class="input-group">
                                    <div class="radio input-group-addon">
                                        <label>
                                            <input id="radioController" type="radio" name="urlType" value="1"
                                                   class="form-check-input">
                                            <@spring.message "program.controller" />
                                        </label>
                                    </div>
                                    <select name="controller" class="form-select">
                                    </select>
                                </div>
                            </div>
                        </div>
                        <div class="form-group">
                            <label class="col-sm-3">
                                是否隱藏
                            </label>
                            <div class="col-sm-9">
                                <div class="radioBtn">
                                    <input type="radio" name="invisible" id="invisible_1" value="true"
                                           class="form-check-input"/>
                                    <label for="invisible_1" class="radio-inline form-check-label">是</label>
                                    <input type="radio" name="invisible" id="invisible_2" value="false"
                                           class="form-check-input"/>
                                    <label for="invisible_2" class="radio-inline form-check-label">否</label>
                                </div>
                            </div>
                        </div>
                        <div id="actionContainer" class="form-group hide">
                            <label class="col-sm-3">
                                <@spring.message "program.action" />
                            </label>
                            <div class="col-sm-9">
                            </div>
                        </div>
                    </form>
                </div>
                <div class="modal-footer">
                    <button type="submit" id="updateProgram" class="btn btn-raised btn-primary">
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
</div>
</body>
</html>