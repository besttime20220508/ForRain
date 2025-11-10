<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form id="form1" action="<@spring.url "/admin/password-config" />" method="post"
                  class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="page-main">
                        <div class="d-flex justify-content-center">
                            <div class="col-12 col-lg-6 bg-body rounded shadow p-3 mb-5">
                                <div class="row mb-3">
                                    <label for="code" class="col-sm-3 col-form-label required">
                                        密碼長度
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="main.passwordLength" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="name" class="col-sm-3 col-form-label required">
                                        允許字元
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="main.includeChars" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="sort" class="col-sm-3 col-form-label required">
                                        密碼更新頻率
                                    </label>
                                    <div class="col-sm-6" style="display: flex; align-items: center;">
                                        <@tist.text path="main.passwordLife" />
                                    </div>
                                    <span class="col-sm-3">月</span>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        密碼嘗試次數
                                    </label>
                                    <div class="col-sm-6" style="display: flex; align-items: center;">
                                        <@tist.text path="main.tryTimes" />
                                    </div>
                                    <span class="col-sm-3">次</span>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        帳號鎖定時間
                                    </label>
                                    <div class="col-sm-6" style="display: flex; align-items: center;">
                                        <@tist.text path="main.lockTime" />
                                    </div>
                                    <span class="col-sm-3">分鐘</span>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        帳號停用期限
                                    </label>
                                    <div class="col-sm-6" style="display: flex; align-items: center;">
                                        <@tist.text path="main.disabledDay" />
                                    </div>
                                    <span class="col-sm-3">天</span>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        第一次登入是否變更密碼
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.radioButtons path="main.firstLoginChange" options={"true":"是","false":"否"} />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        密碼是否禁止輸入帳號
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.radioButtons path="main.banUsername" options={"true":"是","false":"否"} />
                                    </div>
                                </div>
                                <div class="d-flex justify-content-center">
                                    <@tist.modalSubmitButton formactionUrl="/admin/password-config" btnText="編輯"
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
