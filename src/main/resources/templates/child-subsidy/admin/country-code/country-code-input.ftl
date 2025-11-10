<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/admin/country-code.js" />"></script>
    <script>
        $(function () {
            // rules
            $('#code').rules('add', {
                alphanumeric: true
            });
            $('#sort').rules('add', {
                digits: true
            });

            // 縣市變動時尋找鄉鎮資料
            $('#city').on('change', function () {
                findTowns();
            });

            // when form1 submitting
            $('#form1').submit(function () {
                if ($('#town').val() != "") {
                    $('[name="parent.id"]').val($('#town').val());
                } else if ($('#city').val() != "") {
                    $('[name="parent.id"]').val($('#city').val());
                } else {
                    $('[name="parent.id"]').val("");
                }
            })
        })
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (countryCode.id)??>
                <#assign action="/admin/country-code/update" />
            <#else>
                <#assign action="/admin/country-code/add" />
            </#if>
            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}"
                       value="${(_csrf.token)!}"/>
                <@spring.formHiddenInput path="countryCode.id" />
                <@spring.formHiddenInput path="countryCode.parent.id" />
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="panel-heading">
                        <@tist.returnButton href="/admin/country-code/index" />
                    </div>
                    <div class="page-main">
                        <div class="d-flex justify-content-center">
                            <div class="col-12 col-lg-6 bg-body rounded shadow p-3 mb-5">
                                <div class="row mb-3">
                                    <label for="city" class="col-sm-3 col-form-label">
                                        <@spring.message "country.parent.name" />
                                    </label>
                                    <div class="col-sm-9">
                                        <#if (countryCode.id)??>
                                            <div class="col-md-10">${(countryCode.parent.name)!}</div>
                                        <#else>
                                            <div class="col-md-5">
                                                <select id="city" class="form-select">
                                                    <option value="">
                                                        <@spring.message "admin.form.select-city" />
                                                    </option>
                                                    <#list countryCodeList as item>
                                                        <option value="${item.id}">${item.name}</option>
                                                    </#list>
                                                </select>
                                            </div>
                                            <div class="col-md-5">
                                                <select id="town" class="form-select">
                                                    <option value="">
                                                        <@spring.message "admin.form.select-town" />
                                                    </option>
                                                </select>
                                            </div>
                                        </#if>
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="code" class="col-sm-3 col-form-label required">
                                        <@spring.message "country.code" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="countryCode.code" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="name" class="col-sm-3 col-form-label required">
                                        <@spring.message "country.name" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="countryCode.name" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="sort" class="col-sm-3 col-form-label required">
                                        <@spring.message "admin.index.sort" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.text path="countryCode.sort" attributes='required' />
                                    </div>
                                </div>
                                <div class="row mb-3">
                                    <label for="disabled" class="col-sm-3 col-form-label">
                                        <@spring.message "admin.config.disabled" />
                                    </label>
                                    <div class="col-sm-9">
                                        <@tist.checkboxs path="countryCode.disabled" options=disables />
                                    </div>
                                </div>
                                <div class="d-flex justify-content-center">
                                    <#if (countryCode.id)??>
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
