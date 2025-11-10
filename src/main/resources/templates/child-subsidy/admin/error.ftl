<#ftl output_format="HTML">
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
    <style>
        .panel .text-danger {
            display: inline; /* 還原為內聯樣式 */
            color: #d9534f; /* 設置為 Bootstrap 預設的危險色 */
            background-color: transparent; /* 移除背景色 */
            font-size: inherit; /* 繼承父元素的字體大小 */
            padding: 0; /* 移除內距 */
            border-radius: 0; /* 移除圓角效果 */
            position: static; /* 不使用絕對定位 */
            bottom: auto; /* 還原為默認值 */
            left: auto; /* 還原為默認值 */
            z-index: auto; /* 還原為默認值 */
            white-space: normal; /* 還原為正常換行 */
            pointer-events: auto; /* 還原為可操作 */
            line-height: inherit; /* 繼承行高 */
        }
    </style>
</head>
<body>
<div id="wrapper">
    <#include "*/include/nav-top.ftl" />
    <div id="page-wrapper">
        <div id="page-inner">
            <div class="panel panel-danger">
                <div class="panel-heading"><@spring.message "admin.error.panel-title" /></div>
                <div class="panel-body">
                    <p class="text-danger"><@spring.message "admin.error.panel-body" /></p>
                    <#if debug >
                        <p class="text-danger">URL:${url}</p>
                        <p class="text-danger">Exception:${exception.message}</p>
                        <div class="text-danger">
                            <#list exception.stackTrace as trace>
                                ${trace}
                            </#list>
                        </div>
                    </#if>
                </div>
            </div>
        </div>
    </div>
</div>
<#include "*/include/footer.ftl" />
</body>
</html>
