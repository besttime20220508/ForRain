<#ftl output_format="HTML" encoding="UTF-8">
    <!DOCTYPE html>
    <html lang="zh-Hant-TW">

    <head>
        <title>完成申請預覽｜育兒津貼加碼補助平台-新竹市政府</title>
        <#include "*/include/meta.ftl" />
    </head>

    <body>
        <header class="header" id="header">
            <#include "*/page/header.ftl">
        </header>
        <main class="main">
            <a href="#C" id="AC" accesskey="C"
                class="visually-hidden-focusable">:::</a>
            <section class="container">
                <!-- ======= 頁面標題與進度 ======= -->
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
                            <li class="nav-item active">
                                <div class="nav-link"><span>3</span></div>
                                <p class="d-none d-lg-inline-block">幼兒資料</p>
                            </li>
                            <li class="nav-item active">
                                <div class="nav-link"><span>4</span></div>
                                <p class="d-none d-lg-inline-block">附件上傳</p>
                            </li>
                            <li class="nav-item active">
                                <div class="nav-link"><span>5</span></div>
                                <p class="d-none d-lg-inline-block">申請人簽名</p>
                            </li>
                            <li class="nav-item active">
                                <div class="nav-link"><span>6</span></div>
                                <p class="d-none d-lg-inline-block">完成申請</p>
                            </li>
                        </ul>
                    </div>
                    <h2 class="text-center text-darkTheme d-lg-none">完成申請預覽</h2>
                </header>
                <!-- ======= 表單內容 ======= -->
                 <#assign action="/home/apply_step07" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                    <article class="row">
                        <div class="page-main p-3 py-lg-4 col-12 col-lg-8 col-xxl-6 mx-auto">
                            <p class="text-red text-center mb-4">
                                請確實確認內容，確認後點擊送出完成申請。
                            </p>
                            <!-- 申請人資訊清單 -->
                            <div class="row g-4">
                                <div class="col-sm-3 text-primary fw-bold">身分證字號</div>
                                <div class="col-sm-9">
                                    ${newCase.idNumber!''}
                                </div>
                                <div class="col-sm-3 text-primary fw-bold">姓名</div>
                                <div class="col-sm-9">
                                    ${newCase.name!''}
                                </div>
                                <div class="col-sm-3 text-primary fw-bold">電話</div>
                                <div class="col-sm-9">
                                    ${newCase.phone1!''}
                                </div>
                                <div class="col-sm-3 text-primary fw-bold">電子信箱</div>
                                <div class="col-sm-9">
                                    ${newCase.email1!''}
                                </div>
                                <div class="col-sm-3 text-primary fw-bold">戶籍地址</div>
                                <div class="col-sm-9">
                                    ${newCase.registrationAddressPrint!''}
                                </div>
                                <div class="col-sm-3 text-primary fw-bold">居住地址</div>
                                <div class="col-sm-9">
                                    ${newCase.contactAddressPrint!''}
                                </div>
                            </div>
                            <hr>
                            <!-- 識別碼 -->
                            <div class="row gx-2">
                                <label for="accountNumber" class="col-12 col-form-label">
                                    <span class="text-red">*</span>識別碼
                                </label>
                                <div class="col-12 col-sm-5">
                                    <input type="text" class="form-control form-control-lg"
                                        id="accountNumber"
                                        placeholder="請輸入識別碼"
                                        aria-label="共計八碼，首碼英文字母，其餘為數字。">
                                </div>
                                <div class="col">
                                    <span class="input-group-text p-0">
                                        <img id="kaptcha" class="img-fluid img-captcha-height" src="<@spring.url "/images/kaptcha.jpg"/>"
                                            alt="驗證碼圖示">
                                    </span>
                                </div>
                                <div class="col">
                                    <button type="button"
                                        class="btn btn-light btn-lg w-100 d-sm-flex justify-content-center align-items-center">
                                        <i class="fa-duotone fa-volume me-1"></i>
                                        <span class="d-none d-sm-block">語音</span>
                                    </button>
                                </div>
                                <div class="col">
                                    <button type="button"
                                        class="btn btn-light btn-lg w-100 d-sm-flex justify-content-center align-items-center" onclick="refreshKaptcha()">
                                        <i class="fa-duotone fa-repeat me-1"></i>
                                        <span class="d-none d-sm-block">重整</span>
                                    </button>
                                </div>
                            </div>
                        </div>
                    </article>
                    <!-- ======= 底部按鈕 ======= -->
                    <footer class="page-footer">
                        <div class="row gy-2">
                            <div class="col-12 col-sm">
                                <a href="<@spring.url "/home/apply_step05" />"
                                    class="btn btn-light btn-lg w-100">
                                    <i class="fa-duotone fa-arrow-left-long me-1"></i>
                                    返回修改
                                </a>
                            </div>
                            <div class="col-12 col-sm">
                                <button type="submit"
                                    class="btn btn-paleYellow btn-lg w-100">
                                    <i class="fa-regular fa-check me-1"></i>
                                    確認送出
                                </button>
                            </div>
                        </div>
                    </footer>
                </form>
            </section>
        </main>
        <footer class="footer" id="footer">
            <#include "*/page/footer.ftl">
        </footer>
        <a class="scroll-to-top btn" href="#top">
            <i class="fa-solid fa-angle-up fa-fw"></i>
        </a>
    </body>

    </html>