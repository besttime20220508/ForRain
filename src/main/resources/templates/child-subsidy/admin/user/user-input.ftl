<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <#include "*/include/password-config.ftl" />
    <script src="<@spring.url "/js/admin/user.js" />"></script>
    <script>
        departIds = ["${(departIds![""])?join("\",\"")?no_esc}"];
        lockDepartment = ${lockDepartment!"false"};
        showPlaceholder = <#if authorityHelper.manager>true<#else>false</#if>;
        rolesJson = ${rolesJson?no_esc};

        $(function () {
            $("#userId").rules("add", {required: true, rangelength: [4, 16]});
            $("#passwordConfirm").rules("add", {equalTo: "#password"});
        });
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (user.id)??>
                <#assign action="/admin/user/update" />
            <#else>
                <#assign action="/admin/user/add" />
            </#if>
            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <@spring.formHiddenInput path="user.id" />
                <@spring.formHiddenInput path="user.department.id" />
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="panel-heading">
                        <@tist.returnButton href="/admin/user/index" />
                    </div>
                    <div class="page-main">
                        <div class="d-flex justify-content-center">
                            <div class="col-12 col-lg-6 bg-body rounded shadow p-3 mb-5">
                                <div class="row mb-3">
                                    <label for="departContainer" class="col-sm-3 col-form-label">
                                        <@spring.message "department.name" />
                                    </label>
                                    <div class="col-sm-9" id="departContainer">
                                    </div>
                                    <#if (lockDepartment!"false") == "true">${user.department.name!}</#if>
                                </div>
                                <div class="row mb-3">
                                    <label for="userid" class="col-sm-3 col-form-label required">
                                        <@spring.message "user.userid" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="user.userId" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3 id-exist">
                                    <label class="col-sm-3 col-form-label"></label>
                                    <div class="col-sm-9" style="color: red">
                                        <strong>帳號已存在，請確認</strong>
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="name" class="col-sm-3 col-form-label required">
                                        <@spring.message "user.name" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="user.name" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="password" class="col-sm-3 col-form-label">
                                        <@spring.message "user.password" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.password path="user.password" />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="passwordConfirm" class="col-sm-3 col-form-label">
                                        <@spring.message "user.password-confirm" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.password path="user.passwordConfirm" />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="mobile" class="col-sm-3 col-form-label">
                                        <@spring.message "user.mobile" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="user.mobile" />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="email" class="col-sm-3 col-form-label">
                                        <@spring.message "user.email" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="user.email" />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        <@spring.message "role.name" />
                                    </label>
                                    <div class="col-sm-9" id="roleTree">
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="email" class="col-sm-3 col-form-label">
                                        <@spring.message "admin.config.disabled" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.checkboxs path="user.disabled" options=disables />
                                    </div>
                                </div>
                                <div class="d-flex justify-content-center">
                                    <#if (user.id)??>
                                        <@tist.modalSubmitButton formactionUrl=action btnText="編輯"
                                        modalTitle="提示訊息" modalMessage="確定編輯嗎?" action="update" btnClass="btn btn-info"/>
                                    <#else>
                                        <@tist.modalSubmitButton formactionUrl=action btnText="儲存"
                                        modalTitle="提示訊息" modalMessage="確定儲存嗎?" action="save" btnClass="btn btn-success"/>
                                    </#if>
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
