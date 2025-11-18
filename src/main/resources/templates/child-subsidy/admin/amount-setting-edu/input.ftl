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
            <#if (main.id)??>
                <#assign action="/admin/amount-setting-edu/update" />
            <#else>
                <#assign action="/admin/amount-setting-edu/add" />
            </#if>
            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}"
                       value="${(_csrf.token)!}"/>
                <@spring.formHiddenInput path="main.id" />
                <@spring.formHiddenInput path="main.amountSoc" />
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="page-main">
                        <div class="d-flex justify-content-center">
                            <div class="col-12 col-lg-6 bg-body rounded shadow p-3 mb-5">
                                <div class="row mb-3">
                                    <label for="yyy" class="col-sm-3 col-form-label required">
                                        年度
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="main.yyy" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="amountEdu" class="col-sm-3 col-form-label required">
                                        補助金額
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="main.amountEdu" attributes='required' />
                                    </div>
                                </div>
                                <div class="d-flex justify-content-center">
                                    <#if (main.id)??>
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
