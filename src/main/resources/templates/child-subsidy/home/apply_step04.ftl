<#ftl output_format="HTML" encoding="UTF-8">
    <!DOCTYPE html>
    <html lang="zh-Hant-TW">

    <head>
        <title>附件上傳｜育兒津貼加碼補助平台-新竹市政府</title>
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
                            <li class="nav-item active">
                                <div class="nav-link"><span>3</span></div>
                                <p class="d-none d-lg-inline-block">幼兒資料</p>
                            </li>
                            <li class="nav-item active">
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
                    <h2 class="text-center text-darkTheme d-lg-none">附件上傳</h2>
                </header>
                <!-- ======================== -->
                <!--  表單內容  -->
                <!-- ======================== -->
                <#assign action="/home/apply_step05" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                    <article class="row">
                        <div class="page-main p-3 py-lg-4 col-12 col-lg-6 col-xl-4 mx-auto">
                            <div class="text-center mb-3 text-red">
                                以下 * 欄位必須提供
                            </div>
                            <div class="text-center mb-3 text-red">
                                檔案限制每個上傳檔案大小限制8MB以下，可接受檔案類型：pdf、jpg、jpeg、bmp、png，檔名名稱不能有半形符號【.】
                            </div>
                            <div class="row gx-1 gy-3 gx-lg-3 gy-lg-4">
                                <!-- 身分證 正反面 -->
                                <div class="col-12">
                                    <label class="form-label h5 required" for="inputGroupFile01-1">
                                        代理人(受託人)身分證正反面
                                    </label>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="newCase.guardian1IdCardFront" attributes='required class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="正面" />
                                    </div>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="newCase.guardian1IdCardBack" attributes='required class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="反面" />
                                    </div>
                                </div>
                                <!-- 存摺封面 -->
                                <div class="col-12">
                                    <label class="form-label h5 required" for="inputGroupFile02">
                                        領款存摺封面 <small>(有局帳號頁面)</small>
                                    </label>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="newCase.passbookCover" attributes='required class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="" />
                                    </div>
                                </div>
                                <!-- 戶口名簿 -->
                                <div class="col-12">
                                    <label class="form-label h5 required" for="inputGroupFile03-1">
                                        戶口名簿 <small>(應記載全戶人口及詳細記事)</small>
                                    </label>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="newCase.householdRegister" attributes='required class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="" />
                                    </div>
                                </div>
                            </div>
                        </div>
                    </article>
                    <!-- ======================== -->
                    <!-- 按鈕 -->
                    <!-- ======================== -->
                    <footer class="page-footer">
                        <div class="row gy-2">
                            <div class="col-12 col-sm">
                                <a href="<@spring.url "/home/apply_step03" />"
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
        </main>
        <footer class="footer" id="footer">
            <#include "*/page/footer.ftl">
        </footer>
        <a class="scroll-to-top btn" href="#top">
            <i class="fa-solid fa-angle-up fa-fw"></i>
        </a>
    </body>

    </html>