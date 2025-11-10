<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/department.js" />"></script>
    <script>
        parentIds = ["${(parentIds![""])?join("\",\"")?no_esc}"];
        lockDepartmentParent = ${lockDepartmentParent!"false"};
        showPlaceholder = <#if authorityHelper.manager>true<#else>false</#if>;
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (department.id)??>
                <#assign action="/admin/department/update" />
            <#else>
                <#assign action="/admin/department/add" />
            </#if>
            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}"
                       value="${(_csrf.token)!}"/>
                <@spring.formHiddenInput path="department.id" />
                <@spring.formHiddenInput path="department.parent.id" />
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="panel-heading">
                        <@tist.returnButton href="/admin/department/index" />
                    </div>
                    <div class="page-main">
                        <div class="d-flex justify-content-center">
                            <div class="col-12 col-lg-6 bg-body rounded shadow p-3 mb-5">
                                <div class="row mb-3">
                                    <label for="parent" class="col-sm-3 col-form-label">
                                        <@spring.message "department.parent" />
                                    </label>
                                    <div class="col-sm-9" id="parentContainer">
                                        <#if (lockDepartmentParent!"false") == "true" >${department.parent.name!}</#if>
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="code" class="col-sm-3 col-form-label required">
                                        <@spring.message "department.no" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="department.no" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="name" class="col-sm-3 col-form-label required">
                                        <@spring.message "department.name" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="department.name" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="sort" class="col-sm-3 col-form-label required">
                                        <@spring.message "department.type" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.checkboxs path="department.types" options=types
                                        colsm="12" attributes="required" />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        <@spring.message "department.address" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.address
                                        cityPath="department.city.id"
                                        townPath="department.town.id"
                                        villagePath="department.village.id"
                                        addressPath="department.address" />
                                    </div>
                                </div>
                                <div class="d-flex justify-content-center">
                                    <#if (department.id)??>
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
