<#ftl output_format="HTML" />
<#import "/spring.ftl" as spring />
<#include "*/version.ftl" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <title>重設密碼-育兒津貼加碼補助平台｜新竹市政府社會局</title>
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
    <script src="<@spring.url "/js/protection/csrf.js" />"></script>
    <script src="<@spring.url "/webjars/jquery-validation/${jqueryValidationVersion}/dist/jquery.validate.min.js" />"></script>
    <script src="<@spring.url "/webjars/jquery-validation/${jqueryValidationVersion}/dist/additional-methods.min.js" />"></script>
    <script src="<@spring.url "/webjars/jquery-validation/${jqueryValidationVersion}/src/localization/messages_zh_TW.js" />"></script>
    <script src="<@spring.url "/js/admin/validate.js" />"></script>
    <link rel="stylesheet" href="<@spring.url "/css/admin/all.css" />">
    <script>
        $(function () {
            $("form").validate({
                errorClass: "text-danger",
                ignore: [":disabled"],
                errorPlacement: function (error, element) {
                    let parentCol = element.closest("div.col-sm-9");
                    parentCol.append(error);
                }
            });
        });
    </script>
    <#include "*/admin/include/password-config.ftl" />
</head>
<body class="login">
<div class="login-flex">
    <div class="login-left">
        <h1><img src="<@spring.url "/images/logo.svg" />" alt="LOGO" class="img-fluid logo-l">育兒津貼加碼補助平台</h1>
        <img src="<@spring.url "/images/mascot02.png" />" alt="LOGO" class="img-fluid img-mascot">
    </div>
    <div class="login-right">
        <div class="login-form">
            <form role="form" action="<@spring.url "/security/change-password" />" method="post">
                <input type="hidden" name="userId" value="${(user.userId)!''}"/>
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                <h2 class="h2 text-center">重設密碼</h2>
                <div class="row g-2">
                    <label for="oldPassword" class="col-sm-3 col-form-label required">舊密碼</label>
                    <div class="col-sm-9">
                        <div class="input-group input-group-lg">
                            <input type="password" id="oldPassword" name="oldPassword"
                                   value="" class="form-control form-control-lg" required
                                   placeholder="請輸入舊密碼" autocomplete="off"/>
                            <input type="checkbox" class="btn-check" id="btn-check-login-1">
                            <label class="btn btn-dark" for="btn-check-login-1"><span class="icon"></span></label>
                        </div>
                    </div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <label for="password" class="col-sm-3 col-form-label required">新密碼</label>
                    <div class="col-sm-9">
                        <div class="input-group input-group-lg">
                            <input type="password" id="password" name="password"
                                   value="" class="form-control form-control-lg" required
                                   placeholder="請輸入新密碼" autocomplete="off"/>
                            <input type="checkbox" class="btn-check" id="btn-check-login-2">
                            <label class="btn btn-dark" for="btn-check-login-2"><span class="icon"></span></label>
                        </div>
                        <div style="color: #8B0000; font-size: 20px; margin-top: 10px;">
                               密碼原則如下：<br>
                               1.使用者密碼長度至少12碼<br>
                               2.密碼不得與【帳號】或【前次】設定相同<br>
                               3.包含下列四種字元中的三種:<br>
                                 英文大寫字元、英文小寫字元、數字及特殊符號<br>
                        </div>
                    </div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <label for="passwordConfirm" class="col-sm-3 col-form-label required">新密碼確認</label>
                    <div class="col-sm-9">
                        <div class="input-group input-group-lg">
                            <input type="password" id="passwordConfirm" name="passwordConfirm"
                                   value="" class="form-control form-control-lg" required
                                   placeholder="請輸入新密碼確認" autocomplete="off"/>
                            <input type="checkbox" class="btn-check" id="btn-check-login-3">
                            <label class="btn btn-dark" for="btn-check-login-3"><span class="icon"></span></label>
                        </div>
                    </div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9"></div>
                    <label class="col-sm-3"></label>
                    <div class="col-sm-9" id="message"
                         style="color: #8B0000; font-size: 30px;">
                        <#if user?? && user.tempPassword && !(user.changePasswordDate??) && !(user.lastLoginTime??)>
                            第一次登入，請更新密碼
                        <#else>
                            ${(Session.SPRING_SECURITY_LAST_EXCEPTION)!}
                        </#if>
                    </div>
                </div>
                <div class="form-footer mt-5">
                    <button type="submit" role="button" class="btn btn-dark">
                        確定<i class="fa-solid fa-paper-plane fa-fw ms-1"></i>
                    </button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
<script>
    //密碼顯示隱藏
    $(document).ready(function () {
        $('#btn-check-login-1').click(function () {
            $('#oldPassword').attr('type', $(this).is(':checked') ? 'text' : 'password');
        });
        $('#btn-check-login-2').click(function () {
            $('#password').attr('type', $(this).is(':checked') ? 'text' : 'password');
        });
        $('#btn-check-login-3').click(function () {
            $('#passwordConfirm').attr('type', $(this).is(':checked') ? 'text' : 'password');
        });
    });
</script>

</html>
