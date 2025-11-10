<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <#include "*/include/password-config.ftl" />
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form id="form1" action="<@spring.url "/admin/profile/update" />" method="post"
                  class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <@spring.formHiddenInput path="user.id" />
                <@spring.formHiddenInput path="user.department.id" />
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="page-main">
                        <div class="d-flex justify-content-center">
                            <div class="col-12 col-lg-6 bg-body rounded shadow p-3 mb-5">
                                <div class="row mb-3">
                                    <label for="name" class="col-sm-3 col-form-label">
                                        <@spring.message "department.name" />
                                    </label>
                                    <div class="col-sm-9">
                                        ${user.department.name}
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="userid" class="col-sm-3 col-form-label">
                                        <@spring.message "user.userid" />
                                    </label>
                                    <div class="col-sm-9">
                                        ${user.userId}
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="name" class="col-sm-3 col-form-label required">
                                        <@spring.message "user.name" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="user.name" attributes='required'/>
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
                                        <@tist.text path="user.mobile"/>
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="email" class="col-sm-3 col-form-label required">
                                        <@spring.message "user.email" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="user.email" attributes="required" />
                                    </div>
                                </div>
                                <div class="d-flex justify-content-center">
                                    <@tist.modalSubmitButton formactionUrl="/admin/profile/update" btnText="編輯"
                                    modalTitle="提示訊息" modalMessage="確定編輯嗎?" action="update" btnClass="btn btn-info"/>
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
