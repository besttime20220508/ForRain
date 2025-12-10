<#ftl output_format="HTML" />
<#import "/spring.ftl" as spring />
<#include "*/version.ftl" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>新竹市育兒津貼加碼補助平台</title>
    <meta content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" name="viewport">
    <link rel="stylesheet" href="<@spring.url "/css/admin/all.css" />">
    <!--[if lt IE 9]>
    <script src="<@spring.url "/webjars/html5shiv/${html5shivVersion}/html5shiv.min.js" />"></script>
    <script src="<@spring.url "/webjars/respond/${respondVersion}/dest/respond.min.js" />"></script>
    <![endif]-->
    <script src="<@spring.url "/webjars/jquery/${jqueryVersion}/jquery.min.js" />"></script>
</head>
<body class="login">
<div class="login-flex">
    <div class="login-left">
        <h1><img src="<@spring.url "/images/logo.svg" />" alt="LOGO" class="img-fluid logo-l">育兒津貼加碼補助平台</h1>
        <img src="<@spring.url "/images/mascot02.png" />" alt="LOGO" class="img-fluid img-mascot">
    </div>
    <div class="login-right">
        <div class="login-form">
            <div class="row g-2">
                <label class="col-sm-3"></label>
                <div class="col-sm-9" id="message"
                     class="text-danger">${(Session.SPRING_SECURITY_LAST_EXCEPTION)!}</div>
            </div>
            <div class="form-footer mt-5">
                <a href="<@spring.url "/admin/login" />" type="button" role="button" class="btn btn-outline-dark">
                    <i class="fa-solid fa-arrow-left fa-fw me-1"></i>回登入頁
                </a>
            </div>
        </div>
    </div>
</div>
</body>
</html>
