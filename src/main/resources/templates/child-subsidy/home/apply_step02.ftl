<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
    <title>
        ${pageTitle! '申辦填寫（修改）｜育兒津貼加碼補助平台-新竹市政府'}
    </title>
    <#include "*/include/meta.ftl" />
    
    <script>
        document.addEventListener('DOMContentLoaded', () => {
            const addressMappings = [
                {
                    checkbox: 'residentialAddCheck',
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

                        const toName = map[toNameKey]; // contactity2.id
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

<body>
    <header class="header" id="header">
        <#include "*/page/header.ftl">
    </header>
    <main class="main">
        <a href="#C" id="AC" name="C"
            accesskey="C"
            title="主要內容區塊"
            class="visually-hidden-focusable">:::</a>
        <section class="container">
            <header class="page-header">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item">
                        <a href="<@spring.url "/home" />">
                            <i class="fa-regular fa-house-chimney"></i>
                            <span class="visually-hidden">首頁</span>
                        </a>
                    </li>
                    <li class="breadcrumb-item active">目前頁面：</li>
                </ol>
                <!-- 進度條 -->
                <div class="progressBar">
                    <ul class="nav step step-arrow">
                        <li class="nav-item active">
                            <div class="nav-link"><span>1</span></div>
                            <p class="d-none d-lg-inline-block">閱讀條款</p>
                        </li>
                        <li class="nav-item active">
                            <div class="nav-link"><span>2</span></div>
                            <p class="d-none d-lg-inline-block">申請人資料</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>3</span></div>
                            <p class="d-none d-lg-inline-block">幼兒資料</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>4</span></div>
                            <p class="d-none d-lg-inline-block">附件上傳</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>5</span></div>
                            <p class="d-none d-lg-inline-block">申請人簽名</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>6</span></div>
                            <p class="d-none d-lg-inline-block">完成申請</p>
                        </li>
                    </ul>
                </div>
                <h2 class="text-center text-darkTheme d-lg-none">申請人資料</h2>
            </header>
            <!-- 表單開始 -->
                <#assign action="/home/apply_step03" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <article class="row">
                    <div class="text-center mb-3 text-red">*為必填</div>
                    <div class="card col-12 col-xl-10 mx-auto p-0">
                        <div class="card-header bg-paleTheme">
                            <h4>
                                <i class="fa-duotone fa-user text-primary me-2"></i>
                                申請人
                            </h4>
                        </div>
                        <div class="card-body row g-3 p-3">
                            <!-- 姓名 -->
                            <div class="col-sm-6">
                                <label for="agent1-name" class="form-label required">姓名</label>
                                <@tist.text path="newCase.name1" attributes='required' />
                            </div>
                            <!-- 身分證號 -->
                            <div class="col-sm-6">
                                <label for="agent1-nationality" class="form-label required">身分證號</label>
                                <@tist.text path="newCase.idNumber1" attributes='required' addClass='valid-tw-id' />
                                <label class="form-label text-danger">${(message)!}</label>
                            </div>
                            <!-- 性別 -->
                            <div class="col-md-6">
                                <label class="form-label required">性別</label>
                                <@tist.switchBox path="newCase.gender1" options=gender attributes='required' />
                            </div>
                            <!-- 生日 -->
                            <div class="col-sm-6">
                                <label for="agent1-Birthday" class="form-label required">生日</label>
                                <div class="input-group">
                                    <div class="input-group-text">
                                        民國年
                                    </div>
                                    <@tist.dateText path="newCase.birthday1" attributes='required' />
                                </div>
                            </div>
                            <!-- 戶籍地址 (略：全部保留) -->
                            <div class="col-sm-12">
                                <label for="agent1-county" class="form-label required">戶籍地址</label>
                                <@tist.frontAddress
                                    onlyHsinchuCity=true
                                    cityPath="newCase.registrationCity1.id"
                                    townPath="newCase.registrationTown1.id"
                                    villagePath="newCase.registrationVillage1.id"
                                    linPath="newCase.registrationLin1"
                                    addressPath="newCase.registrationAddress1"
                                    attributes='required' />
                            </div>
                            <div class="col-sm-12">
                                <label for="agent1-county" class="form-label required">通訊地址</label>
                                <div class="row g-1">
                                    <div class="form-check form-check-inline">
                                    <input id="residentialAddCheck" class="form-check-input" type="checkbox" id="child2-connection-Checkbox1" value="option1">
                                    <label class="form-check-label" for="child2-connection-Checkbox1">同戶籍地址</label>
                                    </div>
                                </div>
                                <@tist.frontAddress
                                    onlyHsinchuCity=true
                                    cityPath="newCase.contactCity1.id"
                                    townPath="newCase.contactTown1.id"
                                    villagePath="newCase.contactVillage1.id"
                                    linPath="newCase.contactLin1"
                                    addressPath="newCase.contactAddress1"
                                    attributes='required' />
                            </div>
                            <!-- 稱謂 -->
                            <div class="col-sm-6">
                                <label for="agent1-relation" class="form-label required">稱謂</label>
                                <@tist.singleSelect path="newCase.title1" attributes='required' options={"":"請選擇"}+guardianTitleType />
                            </div>
                            <!-- 聯絡電話 -->
                            <div class="col-sm-6">
                                <label for="agent1-telephone" class="form-label required">聯絡電話與手機</label>
                                <@tist.text path="newCase.phone1" attributes='required' />
                            </div>
                            <!-- 電子信箱 -->
                            <div class="col-sm-12">
                                <label for="agent1-relation" class="form-label required">電子信箱</label>
                                <@tist.text path="newCase.email1" attributes='required' />
                            </div>
                        </div>
                    </div>
                </article>
                <article class="row">
                    <div class="card col-12 col-xl-10 mx-auto p-0">
                        <div class="card-header bg-paleTheme">
                            <h4>
                                <i class="fa-duotone fa-user text-primary me-2"></i>
                                領款資料
                            </h4>
                        </div>
                        <div class="card-body row g-3 p-3">
                            <!-- 領款人姓名 -->
                            <div class="col-sm-6">
                                <label for="paymentName" class="form-label required">領款人姓名</label>
                                <@tist.text path="newCase.paymentName" attributes='required' />
                            </div>
                            <!-- 領款人身分證字號 -->
                            <div class="col-sm-6">
                                <label for="paymentIdNumber" class="form-label required">領款人身分證字號</label>
                                <@tist.text path="newCase.paymentIdNumber" attributes='required' addClass='valid-tw-id' />
                            </div>
                            <!-- 領款局帳號 -->
                            <div class="col-md-12">
                                <label for="agent1-telephone" class="form-label required">領款局帳號</label>
                                <div class="input-group">
                                    <div class="input-group-text">
                                        局號
                                    </div>
                                    <@tist.text path="newCase.postOfficeNumber" attributes='required' addClass='valid-post-office-number' />
                                    <div class="input-group-text">
                                        帳號
                                    </div>
                                    <@tist.text path="newCase.postOfficeAccount" attributes='required' addClass='valid-post-office-account' />
                                </div>
                            </div>
                        </div>
                    </div>
                </article>
                <!-- footer -->
                <footer class="page-footer">
                    <div class="row gy-2">
                        <div class="col-12 col-sm">
                            <a href="<@spring.url "/home/apply_step01" />"
                                class="btn btn-light btn-lg w-100">
                                <i class="fa-duotone fa-arrow-left-long me-1"></i>
                                上一步
                            </a>
                        </div>
                        <div class="col-12 col-sm">
                            <button type="submit"
                                class="btn btn-paleYellow btn-lg w-100">
                                下一步
                                <i class="fa-duotone fa-arrow-right-long ms-1"></i>
                            </button>
                        </div>
                    </div>
                </footer>
            </form>
        </section>
    </newCase>
    <footer class="footer" id="footer">
        <#include "*/page/footer.ftl">
    </footer>
    <a class="scroll-to-top btn" href="#top" title="至頂">
        <i class="fa-solid fa-angle-up fa-fw"></i>
    </a>
</body>

</html>