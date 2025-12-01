<#ftl output_format="HTML" encoding="UTF-8">
    <!DOCTYPE html>
    <html lang="zh-Hant-TW">

    <head>
        <title>完成申請｜育兒津貼加碼補助平台-新竹市政府</title>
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
                <!-- ======= 頁面標題 ======= -->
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
                    <h2 class="text-center text-darkTheme">完成申請</h2>
                </header>
                <!-- ======= 主內容 ======= -->
                <form id="form1" method="post" class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                    <article class="row">
                        <div class="alert alert-warning p-3 py-lg-4 col-12 col-lg-8 col-xl-6 mx-auto">
                            <div class="d-flex justify-content-center align-items-center">
                                <div class="col-sm-3 text-center">案件編號：</div>
                                <!-- 案件編號變數 -->
                                <div class="col-sm-9 display-4 fw-bold text-center text-darkCatch">
                                    ${(newCase.number?c)!''}
                                </div>
                            </div>
                            <p class="text-red text-center mt-5">
                                如欲查詢進度，請以案件編號查詢。(可自行截圖保存)
                            </p>
                        </div>
                    </article>
                    <!-- ======= Footer 操作鍵 ======= -->
                    <footer class="page-footer">
                        <div class="row gy-2">
                            <div class="col-12 col-sm">
                                <a href="<@spring.url "/home/inquire_step01" />"
                                    class="btn btn-light btn-lg w-100">
                                    <i class="fa-regular fa-pen-to-square me-1"></i>
                                    查詢/修改
                                </a>
                            </div>
                            <div class="col-12 col-sm">
                                <a href="<@spring.url "/home" />"
                                    class="btn btn-paleTheme btn-lg w-100">
                                    <i class="fa-regular fa-house-chimney me-1"></i>
                                    首頁
                                </a>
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