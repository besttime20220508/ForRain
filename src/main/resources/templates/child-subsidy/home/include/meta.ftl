<#ftl output_format="HTML" />
<#global htmlEscape=true />
<#setting url_escaping_charset="UTF-8" />
<#import "/spring.ftl" as spring />
<#import "tist.ftl" as tist />
<#include "*/version.ftl" />
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
<meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
<meta name="_csrf_parameter" content="${(_csrf.parameterName)!}" />
<meta name="_csrf_header" content="${(_csrf.headerName)!}" />
<meta name="_csrf" content="${(_csrf.token)!}" />
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.10.2/dist/umd/popper.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.min.js"></script>
<script src="<@spring.url "/webjars/jquery/${jqueryVersion}/jquery.min.js" />"></script>
<script src="<@spring.url "/webjars/jquery-ui/${jqueryUIVersion}/jquery-ui.min.js" />"></script>
<#--<link href="<@spring.url "/webjars/bootstrap/${bootstrapVersion}/css/bootstrap.min.css" />" rel="stylesheet"/>-->
<#--<link href="<@spring.url "/webjars/font-awesome/${fontAwesomeVersion}/css/font-awesome.min.css" />" rel="stylesheet"/>-->
<link href="<@spring.url "/webjars/ionicons/${ioniconsVersion}/css/ionicons.min.css" />" rel="stylesheet"/>
<link href="<@spring.url "/webjars/jstree/${jstreeVersion}/themes/default/style.min.css" />" rel="stylesheet"/>
<link href="<@spring.url "/webjars/fontawesome-iconpicker/${fontawesomeIconpickerVersion}/dist/css/fontawesome-iconpicker.min.css" />"
rel="stylesheet"/>
<link href="<@spring.url "/libs/jquery-ui-themes-1.12.0/themes/ui-lightness/jquery-ui.css" />" rel="stylesheet">
<link href="<@spring.url "/css/jquery-ui-timepicker-addon.css" />" rel="stylesheet">
<link href="<@spring.url "/css/libs/bootstrap-fileupload/2.3.1/bootstrap-fileupload.min.css" />" rel="stylesheet"/>
<#--<link href="<@spring.url "/css/libs/bootstrap-datepicker/2.0/datepicker.css" />" rel="stylesheet"/>-->
<#--<link href="<@spring.url "/css/libs/bootstrap-clockpicker/0.0.7/bootstrap-clockpicker.min.css" />" rel="stylesheet"/>-->
<link href="<@spring.url "/css/choices.min.css" />" rel="stylesheet"/>
<script src="<@spring.url "/js/jquery-ui-timepicker-addon.js" />"></script>
<script src="<@spring.url "/js/jquery-ui-sliderAccess.js" />"></script>
<script src="<@spring.url "/webjars/jquery-validation/${jqueryValidationVersion}/dist/jquery.validate.min.js" />"></script>
<script src="<@spring.url "/webjars/jquery-validation/${jqueryValidationVersion}/dist/additional-methods.min.js" />"></script>
<script src="<@spring.url "/js/jquery-validation/${jqueryValidationVersion}/src/localization/messages_zh_TW.js" />"></script>
<script src="<@spring.url "/webjars/jstree/${jstreeVersion}/jstree.min.js" />"></script>
<script src="<@spring.url "/webjars/bootstrap/${bootstrapVersion}/js/bootstrap.bundle.min.js" />"></script>
<script src="<@spring.url "/webjars/bootstrap-notify/${bootstrapNotifyVersion}/bootstrap-notify.min.js" />"></script>
<script src="<@spring.url "/webjars/fontawesome-iconpicker/${fontawesomeIconpickerVersion}/dist/js/fontawesome-iconpicker.min.js" />"></script>
<script src="<@spring.url "/webjars/ckeditor/${ckeditorVersion}/standard/ckeditor.js" />"></script>
<script src="<@spring.url "/webjars/js-cookie/${jsCookieVersion}/js.cookie.js" />"></script>
<script src="<@spring.url "/js/libs/bootstrap-fileupload/2.3.1/bootstrap-fileupload.js" />"></script>
<#--<script src="<@spring.url "/js/libs/bootstrap-datepicker/2.0/bootstrap-datepicker.js" />"></script>-->
<#--<script src="<@spring.url "/js/libs/bootstrap-datepicker/2.0/locales/bootstrap-datepicker.zh-TW.js" />"></script>-->
<#--<script src="<@spring.url "/js/libs/bootstrap-clockpicker/0.0.7/bootstrap-clockpicker.js" />"></script>-->
<script src="<@spring.url "/js/admin/app.min.js" />"></script>
<script src="<@spring.url "/js/admin/validate.js" />"></script>
<script src="<@spring.url "/js/home/base.js?v=${.now?string('yyyyMMddHHmmss')}" />"></script>
<script src="<@spring.url "/js/home/base-valid.js?v=${.now?string('yyyyMMddHHmmss')}" />"></script>
<script src="<@spring.url "/js/home/page.js?v=${.now?string('yyyyMMddHHmmss')}" />"></script>
<script src="<@spring.url "/js/home/file-upload.js?v=${.now?string('yyyyMMddHHmmss')}
" />"></script>
<script src="<@spring.url "/js/libs/jquery.signaturepad/flashcanvas.js" />"></script>
<script type="text/javascript" src="<@spring.url "/js/libs/jquery.signaturepad/jquery.signaturepad.js" />"></script>
<script type="text/javascript" src="<@spring.url "/js/libs/jquery.signaturepad/json2.min.js" />"></script>
<script type="text/javascript" src="<@spring.url "/js/plugin/jquery.signpad.js" />"></script>
<!--[if le IE 9]
-->
<script src="<@spring.url "/js/admin/ie-compitable.js" />"></script>
<script src="<@spring.url "/webjars/html5shiv/${html5shivVersion}/html5shiv.min.js" />"></script>
<script src="<@spring.url "/webjars/respond/${respondVersion}/dest/respond.min.js" />"></script>
<!--[endif]
-->
<noscript>
    『您的瀏覽器不支援JavaScript功能，若網頁功能無法正常使用時，請開啟瀏覽器JavaScript狀態』
</noscript>
<link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.3.1/css/bootstrap.min.css">
<script src="<@spring.url "/fontawesome/js/all.js" />"></script>
<script src="<@spring.url "/js/all.js" />"></script>
<script src="<@spring.url "/js/protection/csrf.js" />"></script>
<script>
com.tist.BASE_URL = "<@spring.url "" />";
refreshKaptcha = function () {
    document.getElementById('kaptcha')
        .setAttribute('src', com.tist.BASE_URL + '/images/kaptcha.jpg?t=' + new Date().getTime());
}
</script>
<link rel="shortcut icon" href="<@spring.url "/img/favicon.ico" />"/>
<link rel="bookmark" href="<@spring.url "/img/favicon.ico" />"/>
<link rel="stylesheet" href="<@spring.url "/css/all.css" />">