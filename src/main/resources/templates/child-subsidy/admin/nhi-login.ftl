<#ftl output_format="HTML" />
<#import "/spring.ftl" as spring />
<#include "*/version.ftl" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>登入頁-育兒津貼加碼補助平台｜新竹市政府社會局</title>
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
    <script src="<@spring.url "/js/home/nhi_sign.js"/>"></script>
    <script src="<@spring.url "/js/home/nhi.js"/>"></script>
    <link rel="stylesheet" href="<@spring.url "/css/admin/all.css" />">
    <script>
        var com = com || {};
        com.tist = com.tist || {};
        com.tist.BASE_URL = "<@spring.url "" />";
    </script>
    <style>
        .nav.nav-pills.nav-justified .nav-link {
            font-size: 18px;
        }
    </style>
</head>
<body class="login">
<div class="login-flex">
    <div class="login-left">
        <h1><img src="<@spring.url "/images/logo.svg" />" alt="LOGO" class="img-fluid logo-l">育兒津貼加碼補助平台</h1>
        <img src="<@spring.url "/images/mascot02.png" />" alt="LOGO" class="img-fluid img-mascot">
    </div>
    <div class="login-right">
        <div class="login-form">
            <form name="form1" role="form" action="<@spring.url "/nhicode-admin/login/process" />" method="post">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <h2 class="h2 text-center">平台登入</h2>
                <nav class="nav nav-pills nav-justified">
                    <a class="nav-item nav-link" id="nav-home-tab"
                       href="<@spring.url "/admin/login" />">帳號登入</a>
                    <a class="nav-item nav-link" id="nav-profile-tab"
                       href="<@spring.url "/home/pincode-login/pin-login" />">自然人憑證登入</a>
                    <a class="nav-item nav-link active" id="nav-profile-tab"
                       href="<@spring.url "/home/pincode-login/nhi-login" />">健保卡登入</a>
                </nav>
                <label class="col-form-label" style="color: red">僅供公務員帳號登入使用</label>
                <div class="row g-3">
                    <div class="col-12">
                        <input type="hidden" name="nhiId" id="nhiId">
                        <input type="hidden" name="idNum" id="idNum">
                        <label class="col-form-label" for="nhiCode">PIN碼</label>
                        <div class="input-group input-group-lg">
                            <input type="password" name="nhiCode" value=""
                                   class="form-control" id="nhiCode"
                                   placeholder="請輸入Pin碼" autocomplete="off">
                        </div>
                    </div>
                    <h5 class="text-danger" id="pinLoginLabel"></h5>
                    <div class="col-12">
                        <button type="button" id="juanLogin" class="btn btn-dark btn-lg w-100"
                                onclick="pinLoginCheckData()">登入
                            <i class="fa-solid fa-arrow-right-to-bracket fa-fw ms-1"></i>
                        </button>
                    </div>
                    <div class="col-12">
                        <a href="<@spring.url "/home/item" />" class="btn btn-info btn-lg w-100" target="_blank">自然人憑證/健保卡
                            下載/檢測
                            <i class="fa-solid fa-arrow-right-to-bracket fa-fw ms-1"></i>
                        </a>
                        <ul class="list-unstyled" style="text-align: right;">
                            <li><a href="<@spring.url "/home/pincode-login/nhi-card/index" />"
                                   type="button"
                                   role="button" style="color: red">首次綁定</a>
                            </li>
                        </ul>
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
