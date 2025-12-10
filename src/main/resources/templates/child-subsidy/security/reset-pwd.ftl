<#ftl output_format="HTML" />
<#import "/spring.ftl" as spring />
<#include "*/version.ftl" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>忘記密碼-育兒津貼加碼補助平台｜新竹市政府社會局</title>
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
        refreshKaptcha = function () {
            document.getElementById('kaptcha')
                .setAttribute('src', com.tist.BASE_URL + '/images/kaptcha.jpg?t=' + new Date().getTime());
        }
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
            <form id="form1" action="<@spring.url "/security/forgot-password" />" method="post"
                  class="tist-validate">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <h2 class="h2 text-center">忘記密碼</h2>
                <div class="row g-2">
                    <label for="userId" class="col-sm-3 col-form-label required">帳號</label>
                    <div class="col-sm-9">
                        <@spring.formInput path="main.userId" attributes=' class="form-control form-control-lg"' />
                        <@spring.formHiddenInput path="main.name" attributes='value="name" class="form-control"' />
                    </div>

                    <label for="email" class="col-sm-3 col-form-label required">信箱</label>
                    <div class="col-sm-9">
                        <@spring.formInput path="main.email" attributes=' class="form-control form-control-lg"' />
                    </div>

                    <label for="captcha" class="col-sm-3 col-form-label required">圖形驗證碼</label>
                    <div class="col-sm-9">
                        <div class="input-group input-group-lg">
                            <input type="text" class="form-control" id="captcha" name="kaptcha" placeholder="驗證碼">
                        </div>
                    </div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9">
                        <div class="input-group input-group-lg">
                            <span class="input-group-text p-0">
                                <img id="kaptcha" class="img-fluid" src="<@spring.url "/images/kaptcha.jpg"/>"
                                     alt="驗證碼圖示">
                            </span>
                            <a type="button" onclick="refreshKaptcha()" class="btn btn-dark" title="重整驗證碼圖示">
                                <i class="fa-solid fa-rotate fa-fw"></i>
                            </a>
                        </div>
                    </div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <#if invalidInput??>
                        <label class="col-sm-3"></label>
                        <div class="col-sm-9"><strong class="text-danger">${invalidInput}</strong></div>
                    </#if>
                    <#if invalidInput?? && invalidInput=="">
                        <label class="col-sm-3"></label>
                        <div class="col-sm-9"><strong>請於30分鐘內至信箱收取相關資訊</strong></div>
                    </#if>
                </div>
                <div class="form-footer mt-5">
                    <a href="<@spring.url "/admin/login" />" type="button" role="button" class="btn btn-outline-dark">
                        <i class="fa-solid fa-arrow-left fa-fw me-1"></i>回登入頁
                    </a>
                    <button type="submit" role="button" class="btn btn-dark">
                        重設密碼<i class="fa-solid fa-paper-plane fa-fw ms-1"></i>
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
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
</html>