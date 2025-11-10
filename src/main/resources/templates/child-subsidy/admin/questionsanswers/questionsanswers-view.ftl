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
                        <@tist.currentBreadCrumb items=navMenus />
                    </div>
                    <div class="panel-heading">
                        <@tist.returnButton href="/admin/questionsanswers/view-all" />
                    </div>
                </section>

                <section class="container">
                    <div class="page-main">
                        <div class="bg-light bg-opacity-75 rounded-2 p-3 mb-3 shadow">
                            <div class="row g-3 mb-3">

                                <div class="col-6">
                                    <div class="row g-2">
                                        <label class="col-sm-4 col-form-label">發布單位</label>
                                        <div class="col-sm-8 border border-dark rounded py-2">
                                            ${(main.department)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-12">
                                    <div class="row g-2">
                                        <label class="col-sm-2 col-form-label">問題內容</label>
                                        <div class="col-sm-10 border border-dark rounded py-2">
                                            ${(main.question)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="col-12">
                                    <div class="row g-2">
                                        <label class="col-sm-2 col-form-label">回覆內容</label>
                                        <div class="col-sm-10 border border-dark rounded py-2">
                                            ${(main.answer)!""}
                                        </div>
                                    </div>
                                </div>

                                <div class="form-button-center mt-3">
                                    <@tist.returnButton href="/admin/questionsanswers/view-all" />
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
