<#ftl output_format="HTML" encoding="UTF-8">
    <!DOCTYPE html>
    <html lang="zh-Hant-TW">

    <head>
        <title>切結事由｜育兒津貼加碼補助平台-新竹市政府</title>
        <#include "*/include/meta.ftl" />
        
        <script>
            $(document).ready(function () {
                const api = $('.sigPad').signaturePad({
                    drawOnly: true,
                    defaultAction: 'drawIt',
                    lineWidth: 0,
                    penColour: '#000'
                });
                const oldSignBase64 = document.querySelector('[name="sign"]').value;

                if (oldSignBase64) {
                    const img = new Image();
                    img.onload = function () {
                        const canvas = document.querySelector('.sigPad canvas');
                        const ctx = canvas.getContext('2d');
                        ctx.clearRect(0, 0, canvas.width, canvas.height);
                        ctx.drawImage(img, 0, 0, canvas.width, canvas.height);
                    };
                    img.src = oldSignBase64;
                }
                $('.btn-success').on('click', function () {
                    const base64 = api.getSignatureImage();
                    const signEl = document.querySelector('[name="sign"]');
                    if (!signEl) return;
                    signEl.value = base64;
                    alert("簽名成功！");
                });
                $('.btn-outline-red').on('click', function () {
                    api.clearCanvas();
                });
            });
        </script>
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
                            <li class="nav-item active">
                                <div class="nav-link"><span>5</span></div>
                                <p class="d-none d-lg-inline-block">申請人簽名</p>
                            </li>
                            <li class="nav-item">
                                <div class="nav-link"><span>6</span></div>
                                <p class="d-none d-lg-inline-block">完成申請</p>
                            </li>
                        </ul>
                    </div>
                    <h2 class="text-center text-darkTheme d-lg-none">切結事由</h2>
                </header>
                <!-- ======================== -->
                <!-- 表單內容 -->
                <!-- ======================== -->
                <#assign action="/home/apply_step06" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                    <article class="row checkboxRadio">
                        <h3 class="text-center text-primary fw-bold d-block d-sm-none">
                            <label for="checkbox01-1">切結事由</label>
                        </h3>
                        <div class="page-main p-3 py-lg-4 col-12 col-lg-8 col-xl-6 mx-auto">
                            <!-- 切結內容 1 -->
                            <div class="checkbox01 mb-5">
                                <div class="row gy-2">
                                    <div class="col-12">
                                        <input type="checkbox" class="d-none" name="checkbox01" required
                                            id="checkbox01-1">
                                        <label class="btn btn-outline-primary btn-lg w-100 text-start d-flex"
                                            for="checkbox01-1">
                                            同意主管機關調閱本人軍、公、教、勞、農等社會保險資料。
                                        </label>
                                    </div>
                                    <div class="col-12">
                                        <input type="checkbox" class="d-none" name="checkbox02" required
                                            id="checkbox01-2">
                                        <label class="btn btn-outline-primary btn-lg w-100 text-start d-flex"
                                            for="checkbox01-2">
                                            同意主管機關調閱110年度本人及全戶財稅資料。
                                        </label>
                                    </div>
                                </div>
                            </div>
                            <!-- 簽名區 -->
                            <h4 class="text-center text-red">立切結書人簽名</h4>
                            <div class="card text-center mb-5">
                                <div class="card-header">
                                    <h5>請於下方簽名
                                        <small class="text-red">(請以正楷或清晰方式填寫全名)</small>
                                    </h5>
                                </div>
                                <div class="card-body">
                                    <div class="sigPad">
                                        <div class="sig">
                                            <canvas class="sigWrapper" width="400" height="150"></canvas>
                                        </div>
                                        <@spring.formHiddenInput path="newCase.sign" />
                                    </div>
                                </div>
                                <div class="card-footer text-muted">
                                    <button type="button" class="btn btn-outline-red">
                                        <i class="fa-regular fa-xmark me-1"></i>清除
                                    </button>
                                    <button type="button" class="btn btn-success">
                                        <i class="fa-regular fa-check me-1"></i>確定
                                    </button>
                                </div>
                            </div>
                            <!-- 切結內容 2 -->
                            <div class="checkbox02 mb-5">
                                <div class="row gy-2">
                                    <div class="col-12">
                                        <input type="checkbox" class="d-none" name="checkbox03" required
                                            id="checkbox02-1">
                                        <label class="btn btn-outline-primary btn-lg w-100 text-start d-flex"
                                            for="checkbox02-1">
                                            確定由本人簽名，且以上資料均屬實，如有不實，本人同意歸還已領取之紓困金，
                                            並負一切相關民、刑事法律責任，特此切結為憑。
                                        </label>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </article>
                    <!-- ======================== -->
                    <!-- 下一步 / 上一步 -->
                    <!-- ======================== -->
                    <footer class="page-footer">
                        <div class="row gy-2">
                            <div class="col-12 col-sm">
                                <a href="<@spring.url "/home/apply_step04" />"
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
        <script>
        $('.checkbox01 input').on('change', function() {
            $(this).next('label').toggleClass('active');
        });
        $('.checkbox02 input').on('change', function() {
            $(this).next('label').toggleClass('active');
        });
        </script>
    </body>

    </html>