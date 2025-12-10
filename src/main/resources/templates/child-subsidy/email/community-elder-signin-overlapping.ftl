<#ftl output_format="HTML" />
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
        "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<#--長者簽到 - 簽到重複通知-->
<head>
    <#include "*/include/meta.ftl" />
</head>
<body class="body"
      style="padding:0; margin:0; display:block; background:#eeebeb; -webkit-text-size-adjust:none;"
      bgcolor="#eeebeb">
<table align="center" cellpadding="0" cellspacing="0" width="100%">
    <tr>
        <td align="center" valign="top" style="background-color:#eeebeb" width="100%">
            <center>
                <table cellspacing="0" cellpadding="0" width="600" class="w320">
                    <tr>
                        <td align="center" valign="top">
                            <table cellspacing="0" cellpadding="0" class="force-full-width"
                                   style="background-color:#3bcdb0;">
                                <tr>
                                    <td style="background-color:#3bcdb0;">
                                        <table cellspacing="0" cellpadding="0"
                                               class="force-full-width">
                                            <tr>
                                                <td style="font-size:40px; font-weight: 600; color: #ffffff; text-align:center;"
                                                    class="mobile-spacing">
                                                    <div class="mobile-br">&nbsp;</div>
                                                    簽到重複通知
                                                    <br/>
                                                </td>
                                            </tr>
                                        </table>
                                    </td>
                                </tr>
                            </table>
                            <table cellspacing="0" cellpadding="0" class="force-full-width"
                                   bgcolor="#ffffff">
                                <tr>
                                    <td style="background-color:#ffffff; padding-top: 15px;">
                                        <center>
                                            <table style="margin:0 auto;" cellspacing="0"
                                                   cellpadding="0" class="force-width-80">
                                                <tr>
                                                    <td style="text-align:left;">
                                                        <br>
                                                        您好:<br>
                                                        位於【${before.parent.unitName}】的長者【${before.communityElder.name}】於【${before.signinDate} ${before.signinTime}】成功簽到，活動【${before.activityInformation.name} ${before.activityInformation.activityTimeString}】<br>
                                                        位於【${after.parent.unitName}】的長者【${after.communityElder.name}】於【${after.signinDate} ${after.signinTime}】重複簽到，活動【${after.activityInformation.name} ${after.activityInformation.activityTimeString}】<br>
                                                        <br>
                                                        <br>
                                                        育兒津貼加碼補助平台網址：<br>
                                                        https://newesp.dosw.gov.taipei/admin<br>
                                                        <br>
                                                    </td>
                                                </tr>
                                            </table>
                                        </center>
                                        <#include "*/include/footer.ftl" />
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                </table>
            </center>
        </td>
    </tr>
</table>
</body>

</html>
