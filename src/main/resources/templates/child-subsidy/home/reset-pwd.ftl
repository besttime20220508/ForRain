<#ftl output_format="HTML" />
<#import "/spring.ftl" as spring />
<#include "*/version.ftl" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">

<head>
    <title>新竹市育兒津貼加碼補助平台</title>
    <#include "*/include/meta.ftl" />
</head>

<body class="hold-transition login-page">
    <div class="login-box">
        <div class="login-logo">
            <p><strong>
                    ${adminConfig.systemName!}
                </strong></p>
        </div>
        <div class="login-box-body">
            <form id="form1" action="<@spring.url "/home/reset-check" />" method="post"
            class="tist-validate">
            <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
            <div class="box-body">
                <div class="form-group has-feedback">
                    <label for="user"><strong>帳號</strong></label>
                    <@spring.formInput path="main.userId" attributes=' class="form-control"' />
                    <@spring.formHiddenInput path="main.name" attributes='value="name" class="form-control"' />
                </div>
                <div class="form-group has-feedback">
                    <label for="password"><strong>信箱</strong></label>
                    <@spring.formInput path="main.email" attributes=' class="form-control"' />
                </div>
                <#if invalidInput?? && invalidInput==true>
                    <div class="form-group"><strong>帳號或信箱有誤</strong></div>
                </#if>
                <button type="submit" class="btn btn-block btn-info">重設密碼</button>
            </div>
            </form>
        </div>
    </div>
    <footer class="login-footer text-center">
    </footer>
</body>

</html>