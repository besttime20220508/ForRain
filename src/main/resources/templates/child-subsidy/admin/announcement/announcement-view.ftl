<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#include "*/include/meta.ftl" />
</head>
<body class="wrapper" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <form>
                <section class="container-fluid">
                    <div class="page-header">
                        <@tist.currentBreadCrumb items = navMenus />
                    </div>
                    <div class="panel-heading">
                        <@tist.returnButton href="/admin/announcement/view-all" />
                    </div>
                </section>

                <section class="container">
                    <div class="page-main">
                        <div class="bg-light bg-opacity-75 rounded-2 p-3 mb-3 shadow">
                            <div class="row g-2 mb-3">

                                <div class="col-12">
                                    <div class="row g-2">
                                        <label class="col-sm-2 col-form-label">標題</label>
                                        <div class="col-sm-10 border border-dark rounded">
                                            ${(main.title)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-6">
                                    <div class="row g-2">
                                        <label class="col-sm-4 col-form-label">發布日期</label>
                                        <div class="col-sm-8 border border-dark rounded">
                                            ${(main.date)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-6">
                                    <div class="row g-2">
                                        <label class="col-sm-4 col-form-label">發布單位</label>
                                        <div class="col-sm-8 border border-dark rounded">
                                            ${(main.publisher)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-6">
                                    <div class="row g-2">
                                        <label class="col-sm-4 col-form-label">類型</label>
                                        <div class="col-sm-8 border border-dark rounded">
                                            ${(main.type)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-12">
                                    <div class="row g-2">
                                        <label class="col-sm-2 col-form-label">有效日期起訖</label>
                                        <div class="col-sm-10 border border-dark rounded">
                                            ${((main.effectiveStartDate)!"") + "~" + ((main.effectiveEndDate)!"")}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-12">
                                    <div class="row g-2">
                                        <label class="col-sm-2 col-form-label">內容</label>
                                        <div class="col-sm-10 border border-dark rounded">
                                            ${(main.content?no_esc)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-12">
                                    <div class="row g-2">
                                        <label class="col-sm-2 col-form-label">附件</label>
                                        <div class="col-sm-10">
                                            <#if main.file??>
                                                <ul class="mb-0">
                                                    <li>
                                                        <a download href="/admin/attach/${main.file.id}">
                                                            ${(main.file.name)!""}
                                                            <i class="fa-solid fa-download fa-fw ms-1 text-success"></i>
                                                        </a>
                                                    </li>
                                                </ul>
                                            </#if>
                                        </div>
                                    </div>
                                </div>

                                <div class="form-button-center mt-3">
                                    <@tist.returnButton href="/admin/announcement/view-all" />
                                </div>

                            </div>
                        </div>
                    </div>
                </section>
            </form>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>
</body>
</html>
