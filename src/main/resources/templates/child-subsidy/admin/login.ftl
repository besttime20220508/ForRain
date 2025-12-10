<#ftl output_format="HTML" />
<#import "/spring.ftl" as spring />
<#include "*/version.ftl" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>登入頁-育兒津貼加碼補助平台｜新竹市政府</title>
    <link rel="shortcut icon" href="<@spring.url "/images/favicon.ico" />"/>
    <link rel="bookmark" href="<@spring.url "/images/favicon.ico" />"/>
    <meta name="_csrf_parameter" content="${(_csrf.parameterName)!}"/>
    <meta name="_csrf_header" content="${(_csrf.headerName)!}"/>
    <meta name="_csrf" content="${(_csrf.token)!}"/>
    <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
    <script src="<@spring.url "/webjars/jquery/${jqueryVersion}/jquery.min.js" />"></script>
    <script src="<@spring.url "/webjars/jquery-ui/${jqueryUIVersion}/jquery-ui.min.js" />"></script>
    <script src="<@spring.url "/js/jquery-ui-timepicker-addon.js" />"></script>
    <script src="<@spring.url "/webjars/bootstrap/${bootstrapVersion}/js/bootstrap.bundle.min.js" />"></script>
    <!--[if lt IE 9]>
    <script src="<@spring.url "/webjars/html5shiv/${html5shivVersion}/html5shiv.min.js" />"></script>
    <script src="<@spring.url "/webjars/respond/${respondVersion}/dest/respond.min.js" />"></script>
    <![endif]-->
    <script src="<@spring.url "/js/admin/login.js"/>"></script>
    <script src="<@spring.url "/js/protection/csrf.js" />"></script>
    <link rel="stylesheet" href="<@spring.url "/css/admin/all.css" />">
    <script>
        var com = com || {};
        com.tist = com.tist || {};
        com.tist.BASE_URL = "<@spring.url "" />";
    </script>
</head>
<body class="login">
<div class="login-flex">
    <div class="login-left">
        <h1><img src="<@spring.url "/images/logo.svg" />" alt="LOGO" class="img-fluid logo-l">育兒津貼加碼補助平台</h1>
        <img src="<@spring.url "/images/mascot02.png" />" alt="LOGO" class="img-fluid img-mascot">
    </div>
    <div class="login-right">
        <div class="login-form">
            <form role="form" action="<@spring.url "/admin/login/process" />" method="post">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <ul class="nav nav-pills" id="pills-tab" role="tablist">
                    <li class="nav-item" role="presentation">
                    <a class="nav-link active" data-bs-toggle="pill" data-bs-target="#pills-tab01" type="button" href="<@spring.url "/admin/login" />"
                        role="tab" title="展開帳號登入">帳號登入</a>
                    </li>
                    <li class="nav-item" role="presentation">
                    <a class="nav-link" data-bs-toggle="pill" data-bs-target="#pills-tab02" type="button" role="tab" href="<@spring.url "/home/pincode-login/pin-login" />"
                        title="展開自然人憑證登入">自然人憑證登入</a>
                    </li>
                </ul>
                <div class="tab-content" id="pills-tabContent">
                    <div class="tab-pane fade show active" id="pills-tab01" role="tabpanel">
                    <span class="d-none">帳號登入</span>
                    <div class="row g-3">
                        <div class="col-12">
                        <label class="col-form-label d-none" for="accountNumber">平台帳號</label>
                        <div class="input-group">
                            <input type="text" name="username" class="form-control" id="accountNumber" placeholder="請輸入帳號">
                        </div>
                        </div>
                        <div class="col-12">
                        <label class="col-form-label d-none" for="password-login">平台密碼</label>
                        <div class="input-group">
                            <input type="password" name="password" class="form-control" id="password-login" placeholder="請輸入密碼">
                            <input type="checkbox" class="btn-check" id="btn-check-login">
                            <label class="btn btn-light" for="btn-check-login"><span class="icon"></span></label>
                        </div>
                        </div>
                        <div class="col-12">
                        <label class="col-form-label d-none" for="captcha">驗證碼</label>
                        <div class="input-group">
                            <input type="text" class="form-control" name="kaptcha" id="captcha" placeholder="請輸入驗證碼">
                            <span class="input-group-text p-0">
                                <img id="kaptcha" class="img-fluid img-captcha-height" src="<@spring.url "/images/kaptcha.jpg"/>"
                                     alt="驗證碼圖示">
                            </span>
                            <button class="btn btn-theme" onclick="refreshKaptcha()" type="button" title="重整驗證碼圖示"><i
                                class="fa-solid fa-rotate fa-fw"></i></button>
                        </div>
                        </div>

                        <div id="message" class="text-danger">${(Session.SPRING_SECURITY_LAST_EXCEPTION)!}</div>
                        <div class="col-12">
                        <button type="submit" class="btn btn-theme btn-lg w-100" role="button"
                            id="juanLogin">登入<i
                            class="fa-solid fa-arrow-right-to-bracket fa-fw ms-1"></i></button>
                        </div>
                        <#--  <div class="col-12">
                        <a href="#" type="button" class="btn btn-secondary btn-lg w-100" role="button"><i
                            class="fa-solid fa-user-plus fa-fw me-1"></i>註冊</a>
                        </div>  -->

                        <div class="col-12 d-flex justify-content-end">
                        <ul class="list-inline">
                            <#--  <li class="list-inline-item"><a href="#" title="連結至"><i
                            class="fa-solid fa-download fa-fw"></i>連結專區</a></li>  -->
                            <li class="list-inline-item"><a href="<@spring.url "/security/forgot-password" />" title="連結至"><i
                            class="fa-solid fa-question fa-fw"></i>忘記密碼</a></li>
                        </ul>
                        </div>
                    </div>
                    </div>
                    <div class="tab-pane fade" id="pills-tab02" role="tabpanel">
                    <span class="d-none">自然人憑證登入</span>
                    <div class="text-center">*請使用讀卡機插入自然人憑證卡</div>
                    <div class="row g-3">
                        <div class="col-12">
                        <label class="col-form-label" for="IDcardNumberCDC">讀卡機及卡片</label>
                        <div class="input-group">
                            <input type="text" class="form-control" id="IDcardNumberCDC" value="系統自動帶入" disabled>
                        </div>
                        </div>
                        <div class="col-12">
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" value="" id="firstTimeLogin">
                            <label class="form-check-label" for="firstTimeLogin">
                            憑證第一次登入
                            </label>
                        </div>
                        </div>
                        <div class="col-12">
                        <label class="col-form-label d-none" for="healthIDcardNumber">PIN Code</label>
                        <div class="input-group">
                            <input type="text" class="form-control" id="healthIDcardNumber" placeholder="請輸入PIN Code">
                        </div>
                        <div class="form-text"><i class="fa-solid fa-triangle-exclamation me-1"></i>6~8碼</div>
                        </div>
                        <div id="formCDC" style="display: none">
                        <div class="col-12 mb-3">
                            <label class="col-form-label d-none" for="accountNumberCDC">自然人憑證帳號</label>
                            <div class="input-group">
                            <input type="text" class="form-control" id="accountNumberCDC" placeholder="請輸入帳號">
                            </div>
                        </div>
                        <div class="col-12">
                            <label class="col-form-label d-none" for="passwordLoginCDC">自然人憑證密碼</label>
                            <div class="input-group">
                            <input type="password" class="form-control" id="passwordLoginCDC" placeholder="請輸入密碼">
                            <input type="checkbox" class="btn-check" id="btn-check-cdc-login">
                            <label class="btn btn-light" for="btn-check-cdc-login"><span class="icon"></span></label>
                            </div>
                        </div>
                        </div>
                        <div class="col-12">
                        <img src="<@spring.url "/images/qr-code-img.png" />" alt="qr-code" class="img-fluid mx-auto" style="width: 200px;">
                        </div>
                        <div class="col-12">
                        <button type="button" class="btn btn-theme btn-lg w-100" role="button">登入<i
                            class="fa-solid fa-arrow-right-to-bracket fa-fw ms-1"></i></button>
                        </div>
                    </div>
                    </div>

                </div>
            </form>
        </div>
    </div>
</div>
</body>
<!-- fontawesome -->
<script src="<@spring.url "/libs/fontawesome/js/all.js" />"></script>
<!-- theme -->
<script src="<@spring.url "/js/all.js" />"></script>
<script>
    //密碼顯示隱藏
    $(document).ready(function () {
        $('#btn-check-login').click(function () {
            $('#password-login').attr('type', $(this).is(':checked') ? 'text' : 'password');
        });
        $('#btn-check-cdc-login').click(function () {
            $('#passwordLoginCDC').attr('type', $(this).is(':checked') ? 'text' : 'password');
        });
    });
</script>
<script>
    //憑證第一次登入展開帳密
    $(function () {
        $("#firstTimeLogin").click(function () {
            if ($(this).is(":checked")) {
                $("#formCDC").show();
            } else {
                $("#formCDC").hide();
            }
        });
    });
</script>
</html>
