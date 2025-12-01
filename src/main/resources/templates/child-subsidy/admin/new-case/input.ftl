<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />

    <script>
        document.addEventListener('DOMContentLoaded', () => {
            const addressMappings = [
                {
                    checkbox: 'residentialAddCheck',
                    fromCity: 'registrationCity.id',
                    toCity: 'contactCity.id',
                    fromTown: 'registrationTown.id',
                    toTown: 'contactTown.id',
                    fromVillage: 'registrationVillage.id',
                    toVillage: 'contactVillage.id',
                    fromLin: 'registrationLin',
                    toLin: 'contactLin',
                    fromAddress: 'registrationAddress',
                    toAddress: 'contactAddress'
                },
                {
                    checkbox: 'residentialAddCheck1',
                    fromCity: 'registrationCity1.id',
                    toCity: 'contactCity1.id',
                    fromTown: 'registrationTown1.id',
                    toTown: 'contactTown1.id',
                    fromVillage: 'registrationVillage1.id',
                    toVillage: 'contactVillage1.id',
                    fromLin: 'registrationLin1',
                    toLin: 'contactLin1',
                    fromAddress: 'registrationAddress1',
                    toAddress: 'contactAddress1'
                },
                {
                    checkbox: 'residentialAddCheck2',
                    fromCity: 'registrationCity2.id',
                    toCity: 'contactCity2.id',
                    fromTown: 'registrationTown2.id',
                    toTown: 'contactTown2.id',
                    fromVillage: 'registrationVillage2.id',
                    toVillage: 'contactVillage2.id',
                    fromLin: 'registrationLin2',
                    toLin: 'contactLin2',
                    fromAddress: 'registrationAddress2',
                    toAddress: 'contactAddress2'
                },
            ];

            addressMappings.forEach(map => {
                const cb = document.getElementById(map.checkbox);
                if (!cb) return;

                cb.addEventListener('change', () => {
                    const checked = cb.checked;

                    // 全欄位處理
                    Object.keys(map).forEach(key => {
                        if (!key.startsWith("from")) return;

                        const fromName = map[key]; // registrationCity2.id
                        const toNameKey = key.replace("from", "to"); // toCity

                        const toName = map[toNameKey]; // contactCity2.id
                        if (!toName) return;

                        const fromEl = document.querySelector('[name="' + fromName + '"]');
                        const toEl   = document.querySelector('[name="' + toName + '"]');

                        if (!fromEl || !toEl) return;

                        if (checked) {
                            // 複製值
                            toEl.value = fromEl.value;

                            // 觸發 change（支援 JS + jQuery）
                            toEl.dispatchEvent(new Event('change', { bubbles: true }));
                            if (window.jQuery) $(toEl).trigger('change');

                        } else {
                            // 解除鎖定
                            toEl.readOnly = false;
                            toEl.disabled = false;
                        }
                    });
                });
            });
        });
    </script>
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <#if (main.id)??>
                <#assign action="/admin/new-case/update" />
            <#else>
                <#assign action="/admin/new-case/add" />
            </#if>
            <form id="form1" action="<@spring.url action />" method="post"
                  class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <@spring.formHiddenInput path="main.id" />
                <@spring.formHiddenInput path="main.status" />
                <@spring.formHiddenInput path="main.sign" />
                <section class="container">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="panel-heading">
                        <@tist.returnButton href="/admin/new-case/index" />
                    </div>
                    <div class="page-main">
                        <div class="nav-scroller">
                            <div class="nav nav-tabs" id="nav-tab" role="tablist">
                                <button class="nav-link active" data-bs-toggle="tab" data-bs-target="#nav-01" type="button" role="tab">
                                    專案及幼童
                                </button>
                                <button class="nav-link" data-bs-toggle="tab" data-bs-target="#nav-02" type="button" role="tab">
                                    監護人資料
                                </button>
                                <button class="nav-link" data-bs-toggle="tab" data-bs-target="#nav-03" type="button" role="tab">
                                    郵局帳號及附件
                                </button>
                                <#--  <button class="nav-link" data-bs-toggle="tab" data-bs-target="#nav-04" type="button" role="tab">
                                    初審
                                </button>
                                <button class="nav-link" data-bs-toggle="tab" data-bs-target="#nav-05" type="button" role="tab">
                                    複審
                                </button>  -->
                            </div>
                        </div>
                        <div class="tab-content bg-white bg-opacity-75 p-3 mb-3 shadow" id="nav-tabContent">
                            <div class="tab-pane fade show active" id="nav-01" role="tabpanel" aria-label="" tabindex="0">
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    專案狀態</h3>
                                <div class="row g-2">
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="type" class="col-sm-2 col-form-label required">案件類型</label>
                                            <div class="col-sm-10">
                                                <div class="form-check form-check-inline">
                                                    <input type="radio" name="subType"
                                                        id="subType_1" value="一般案件"
                                                        <#if (main.subType)?? && main.subType == '一般案件'>checked="checked"</#if> required
                                                        class="form-check-input"/>
                                                    <label for="subType_1"
                                                        class="form-check-label">一般案件</label>
                                                </div>
                                                <div class="form-check form-check-inline">
                                                    <input type="radio" name="subType"
                                                        id="subType_2" value="專案案件"
                                                        <#if (main.subType)?? && main.subType == '專案案件'>checked="checked"</#if> required
                                                        class="form-check-input"/>
                                                    <label for="subType_2"
                                                        class="form-check-label">專案案件</label>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="applyDate" class="col-sm-4 col-form-label required">申請日期</label>
                                            <div class="col-sm-8">
                                                <@tist.dateText path="main.applyDate" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="number" class="col-sm-4 col-form-label">線上申請案號</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.number" attributes='disabled' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="status" class="col-sm-2 col-form-label">申請階段</label>
                                            <div class="col-sm-10">
                                                <@tist.radioButtons path="main.status" attributes='disabled' options=newCaseStatusType />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="yyy" class="col-sm-4 col-form-label required">補發年月</label>
                                            <div class="col-sm-8">
                                                <div class="row g-2">
                                                    <div class="col-lg-4">
                                                        <div class="input-group" style="align-items: center;">
                                                            <@tist.text path="main.yyy" attributes='required' />年
                                                        </div>
                                                    </div>
                                                    <div class="col-lg-4">
                                                        <div class="input-group" style="align-items: center;">
                                                            <@tist.singleSelect path="main.month" attributes='required' options={"":"請選擇"}+monthTypeMap />
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="remark" class="col-sm-2 col-form-label">備註</label>
                                            <div class="col-sm-10">
                                                <@tist.textarea path="main.remark" />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <#include "*/include/create-and-modify-info.ftl">
                                        </div>
                                    </div>
                                </div>
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    受補助幼童</h3>
                                <div class="row g-2">
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="name" class="col-sm-4 col-form-label required">姓名</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.name" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="idNumber" class="col-sm-4 col-form-label required">身分證字號</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.idNumber" attributes='required' addClass='valid-tw-id' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="birthday" class="col-sm-4 col-form-label required">出生日期</label>
                                            <div class="col-sm-8">
                                                <@tist.dateText path="main.birthday" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="gender" class="col-sm-4 col-form-label required">性別</label>
                                            <div class="col-sm-8">
                                                <@tist.radioButtons path="main.gender" attributes='required' options=gender />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="dateOfNaturalization" class="col-sm-4 col-form-label required">入籍本縣市日期</label>
                                            <div class="col-sm-8">
                                                <@tist.dateText path="main.dateOfNaturalization" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="type" class="col-sm-2 col-form-label required">戶籍地址</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-sm-12">
                                                        <@tist.address
                                                            cityPath="main.registrationCity.id"
                                                            townPath="main.registrationTown.id"
                                                            villagePath="main.registrationVillage.id"
                                                            linPath="main.registrationLin"
                                                            addressPath="main.registrationAddress"
                                                            attributes='required' />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="applyDate" class="col-sm-2 col-form-label">聯絡地址</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-sm-12">
                                                        <div class="form-check">
                                                            <input class="form-check-input" type="checkbox" value="" id="residentialAddCheck">
                                                            <label class="form-check-label" for="residentialAddCheck">
                                                            同戶籍地址
                                                            </label>
                                                        </div>
                                                    </div>
                                                    <div class="col-sm-12">
                                                        <@tist.address
                                                            cityPath="main.contactCity.id"
                                                            townPath="main.contactTown.id"
                                                            villagePath="main.contactVillage.id"
                                                            linPath="main.contactLin"
                                                            addressPath="main.contactAddress" />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <#include "*/include/create-and-modify-info.ftl">
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="tab-pane fade" id="nav-02" role="tabpanel" aria-label="" tabindex="0">
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    監護人1</h3>
                                <div class="row g-2">
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="name1" class="col-sm-4 col-form-label required">姓名</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.name1" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="idNumber1" class="col-sm-4 col-form-label required">身分證字號</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.idNumber1" attributes='required' addClass='valid-tw-id' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="birthday1" class="col-sm-4 col-form-label required">出生日期</label>
                                            <div class="col-sm-8">
                                                <@tist.dateText path="main.birthday1" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="gender1" class="col-sm-4 col-form-label required">性別</label>
                                            <div class="col-sm-8">
                                                <@tist.radioButtons path="main.gender1" attributes='required' options=gender />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="phone1" class="col-sm-4 col-form-label required">手機或聯絡電話</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.phone1" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="title1" class="col-sm-4 col-form-label required">稱謂</label>
                                            <div class="col-sm-8">
                                                <@tist.singleSelect path="main.title1" attributes='required' options={"":"請選擇"}+guardianTitleType />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="dateOfNaturalization1" class="col-sm-4 col-form-label">入籍本縣市日期</label>
                                            <div class="col-sm-8">
                                                <@tist.dateText path="main.dateOfNaturalization1" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="email1" class="col-sm-4 col-form-label">電子信箱</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.email1" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="type" class="col-sm-2 col-form-label required">戶籍地址</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-sm-12">
                                                        <div class="form-check">
                                                            <@tist.checkbox path="main.nonHsinchu1" key="true" value="非新竹市民眾"/>
                                                        </div>
                                                    </div>
                                                    <div class="col-sm-12">
                                                        <@tist.address
                                                            cityPath="main.registrationCity1.id"
                                                            townPath="main.registrationTown1.id"
                                                            villagePath="main.registrationVillage1.id"
                                                            linPath="main.registrationLin1"
                                                            addressPath="main.registrationAddress1"
                                                            attributes='required' />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="applyDate" class="col-sm-2 col-form-label">聯絡地址</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-sm-12">
                                                        <div class="form-check">
                                                            <input class="form-check-input" type="checkbox" value="" id="residentialAddCheck1">
                                                            <label class="form-check-label" for="residentialAddCheck1">
                                                            同戶籍地址
                                                            </label>
                                                        </div>
                                                    </div>
                                                    <div class="col-sm-12">
                                                        <@tist.address
                                                            cityPath="main.contactCity1.id"
                                                            townPath="main.contactTown1.id"
                                                            villagePath="main.contactVillage1.id"
                                                            linPath="main.contactLin1"
                                                            addressPath="main.contactAddress1" />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <#include "*/include/create-and-modify-info.ftl">
                                        </div>
                                    </div>
                                </div>
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    監護人2</h3>
                                <div class="row g-2">
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="name2" class="col-sm-4 col-form-label required">姓名</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.name2" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="idNumber2" class="col-sm-4 col-form-label required">身分證字號</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.idNumber2" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="birthday2" class="col-sm-4 col-form-label required">出生日期</label>
                                            <div class="col-sm-8">
                                                <@tist.dateText path="main.birthday2" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="gender2" class="col-sm-4 col-form-label required">性別</label>
                                            <div class="col-sm-8">
                                                <@tist.radioButtons path="main.gender2" attributes='' options=gender />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="phone2" class="col-sm-4 col-form-label required">手機或聯絡電話</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.phone2" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="title2" class="col-sm-4 col-form-label required">稱謂</label>
                                            <div class="col-sm-8">
                                                <@tist.singleSelect path="main.title2" attributes='' options={"":"請選擇"}+guardianTitleType />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="dateOfNaturalization2" class="col-sm-4 col-form-label">入籍本縣市日期</label>
                                            <div class="col-sm-8">
                                                <@tist.dateText path="main.dateOfNaturalization2" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="email2" class="col-sm-4 col-form-label">電子信箱</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.email2" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="type" class="col-sm-2 col-form-label required">戶籍地址</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-sm-12">
                                                        <div class="form-check">
                                                            <@tist.checkbox path="main.nonHsinchu2" key="true" value="非新竹市民眾"/>
                                                        </div>
                                                    </div>
                                                    <div class="col-sm-12">
                                                        <@tist.address
                                                            cityPath="main.registrationCity2.id"
                                                            townPath="main.registrationTown2.id"
                                                            villagePath="main.registrationVillage2.id"
                                                            linPath="main.registrationLin2"
                                                            addressPath="main.registrationAddress2"
                                                            attributes='' />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="applyDate" class="col-sm-2 col-form-label">聯絡地址</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-sm-12">
                                                        <div class="form-check">
                                                            <input class="form-check-input" type="checkbox" value="" id="residentialAddCheck2">
                                                            <label class="form-check-label" for="residentialAddCheck2">
                                                            同戶籍地址
                                                            </label>
                                                        </div>
                                                    </div>
                                                    <div class="col-sm-12">
                                                        <@tist.address
                                                            cityPath="main.contactCity2.id"
                                                            townPath="main.contactTown2.id"
                                                            villagePath="main.contactVillage2.id"
                                                            linPath="main.contactLin2"
                                                            addressPath="main.contactAddress2" />
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <#include "*/include/create-and-modify-info.ftl">
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="tab-pane fade" id="nav-03" role="tabpanel" aria-label="" tabindex="0">
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    領款資料</h3>
                                <div class="row g-2">
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="paymentName" class="col-sm-4 col-form-label required">領款人姓名</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.paymentName" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="paymentIdNumber" class="col-sm-4 col-form-label required">身分證字號</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.paymentIdNumber" attributes='required' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="postOfficeNumber" class="col-sm-4 col-form-label required">郵局局號</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.postOfficeNumber" attributes='required' addClass='valid-post-office-number' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="postOfficeAccount" class="col-sm-4 col-form-label required">郵局帳號</label>
                                            <div class="col-sm-8">
                                                <@tist.text path="main.postOfficeAccount" attributes='required' addClass='valid-post-office-account' />
                                            </div>
                                        </div>
                                    </div>
                                </div>
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    附件上傳</h3>
                                <div class="row g-2">
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="guardian1IdCardFront" class="col-sm-4 col-form-label required">監護人1身分證正面</label>
                                            <div class="col-sm-8">
                                                <@tist.singleFile path="main.guardian1IdCardFront" />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="guardian1IdCardBack" class="col-sm-4 col-form-label required">監護人1身分證反面</label>
                                            <div class="col-sm-8">
                                                <@tist.singleFile path="main.guardian1IdCardBack" />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="guardian2IdCardFront" class="col-sm-4 col-form-label required">監護人2身分證正面</label>
                                            <div class="col-sm-8">
                                                <@tist.singleFile path="main.guardian2IdCardFront" />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="guardian2IdCardBack" class="col-sm-4 col-form-label required">監護人2身分證反面</label>
                                            <div class="col-sm-8">
                                                <@tist.singleFile path="main.guardian2IdCardBack" />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="passbookCover" class="col-sm-4 col-form-label required">郵局存摺封面</label>
                                            <div class="col-sm-8">
                                                <@tist.singleFile path="main.passbookCover" />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="row g-2">
                                            <label for="householdRegister" class="col-sm-4 col-form-label required">詳細記事戶口名簿</label>
                                            <div class="col-sm-8">
                                                <@tist.singleFile path="main.householdRegister" />
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="tab-pane fade" id="nav-04" role="tabpanel" aria-label="" tabindex="0">
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    案件初審</h3>
                                <div class="row g-2">
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewDate" class="col-sm-2 col-form-label required">審核日期</label>
                                            <div class="col-sm-10">
                                                <@tist.dateText path="main.reviewDate" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewType" class="col-sm-2 col-form-label required">申請審核</label>
                                            <div class="col-sm-10">
                                                <@tist.radioButtons path="main.reviewType" attributes='' options=reviewType />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewYyy" class="col-sm-2 col-form-label required">補助(開始)年月</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-lg-4">
                                                        <div class="input-group" style="align-items: center;">
                                                            <@tist.text path="main.reviewYyy" attributes='' />年
                                                        </div>
                                                    </div>
                                                    <div class="col-lg-4">
                                                        <div class="input-group" style="align-items: center;">
                                                            <@tist.singleSelect path="main.reviewMonth" attributes='' options={"":"請選擇"}+monthTypeMap />
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewRemark" class="col-sm-2 col-form-label">補充說明</label>
                                            <div class="col-sm-10">
                                                <@tist.textarea path="main.reviewRemark" />
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="tab-pane fade" id="nav-05" role="tabpanel" aria-label="" tabindex="0">
                                <h3 class="fs-5 bg-eyeCatch p-2 mb-3 text-center" style="--bs-bg-opacity: .5;">
                                    案件複審</h3>
                                <div class="row g-2">
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewFinalDate" class="col-sm-2 col-form-label required">審核日期</label>
                                            <div class="col-sm-10">
                                                <@tist.dateText path="main.reviewFinalDate" attributes='' />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewFinalType" class="col-sm-2 col-form-label required">申請審核</label>
                                            <div class="col-sm-10">
                                                <@tist.radioButtons path="main.reviewFinalType" attributes='' options=reviewType />
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewFinalYyy" class="col-sm-2 col-form-label required">補助(開始)年月</label>
                                            <div class="col-sm-10">
                                                <div class="row g-2">
                                                    <div class="col-lg-4">
                                                        <div class="input-group" style="align-items: center;">
                                                            <@tist.text path="main.reviewFinalYyy" attributes='' />年
                                                        </div>
                                                    </div>
                                                    <div class="col-lg-4">
                                                        <div class="input-group" style="align-items: center;">
                                                            <@tist.singleSelect path="main.reviewFinalMonth" attributes='' options={"":"請選擇"}+monthTypeMap />
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                    <div class="col-md-12">
                                        <div class="row g-2">
                                            <label for="reviewFinalRemark" class="col-sm-2 col-form-label">補充說明</label>
                                            <div class="col-sm-10">
                                                <@tist.textarea path="main.reviewFinalRemark" />
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        
                        <div class="form-button-center mt-3">
                            <#if (main.id)??>
                                <@tist.modalSubmitButton formactionUrl=action btnText="編輯"
                                modalTitle="提示訊息" modalMessage="確定編輯嗎?" action="update" btnClass="btn btn-info"/>
                            <#else>
                                <@tist.modalSubmitButton formactionUrl=action btnText="儲存"
                                modalTitle="提示訊息" modalMessage="確定儲存嗎?" action="save" btnClass="btn btn-success"/>
                            </#if>
                            <@tist.returnButton href="/admin/case-edu/index" />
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
