<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
    <title>
        ${pageTitle! '已核定案件審核結果｜育兒津貼加碼補助平台-新竹市政府'}
    </title>
    <#include "*/include/meta.ftl" />
</head>

<body>
    <header class="header" id="header">
        <#include "*/page/header.ftl">
    </header>
    <main class="main">
        <a href="#C" id="AC" name="C" accesskey="C"
            title="主要內容區塊" class="visually-hidden-focusable">:::</a>
        <section class="container">
            <header class="page-header">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item">
                        <a href="<@spring.url "/home" />">
                            <i class="fa-regular fa-house-chimney"></i>
                            <span class="visually-hidden">首頁</span>
                        </a>
                    </li>
                    <li class="breadcrumb-item">
                        <a href="<@spring.url '/inquire_step01'/>">我要補件</a>
                    </li>
                    <li class="breadcrumb-item active">目前頁面：</li>
                </ol>
                <h2 class="text-center text-darkTheme">查詢結果</h2>
                <#assign action="/home/inquire_step03" />
                <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                    <article class="row">
                        <div class="page-main p-3 py-lg-4 col-12 col-lg-6 col-xl-4 mx-auto">
                            <div class="text-center mb-3 text-red">
                                以下 * 欄位必須提供
                            </div>
                            <div class="text-center mb-3 text-red">
                                檔案限制每個上傳檔案大小限制8MB以下，可接受檔案類型：pdf、jpg、jpeg、bmp、png，檔名名稱不能有半形符號【.】
                            </div>
                            <div class="row gx-1 gy-3 gx-lg-3 gy-lg-4">
                                <!-- 身分證 正反面 -->
                                <div class="col-12">
                                    <label class="form-label h5 required" for="inputGroupFile01-1">
                                        代理人(受託人)身分證正反面
                                    </label>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="main.guardian1IdCardFront" attributes='class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="正面" />
                                    </div>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="main.guardian1IdCardBack" attributes='class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="反面" />
                                    </div>
                                </div>
                                <!-- 存摺封面 -->
                                <div class="col-12">
                                    <label class="form-label h5 required" for="inputGroupFile02">
                                        領款存摺封面 <small>(有局帳號頁面)</small>
                                    </label>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="main.passbookCover" attributes='class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="" />
                                    </div>
                                </div>
                                <!-- 戶口名簿 -->
                                <div class="col-12">
                                    <label class="form-label h5 required" for="inputGroupFile03-1">
                                        戶口名簿 <small>(應記載全戶人口及詳細記事)</small>
                                    </label>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.singleFile path="main.householdRegister" attributes='class="form-control" onchange="validateFileInput(this, [\'pdf\', \'jpg\', \'jpeg\', \'bmp\', \'png\'], 8 * 1024 * 1024)"' title="" />
                                    </div>
                                </div>
                                <!-- 補件說明 -->
                                <div class="col-12">
                                    <label class="form-label h5" for="reviewRemark">
                                        補件說明
                                    </label>
                                    <div class="input-group input-group-lg mb-2">
                                        <@tist.textarea path="main.reviewRemark" attributes='disabled' />
                                    </div>
                                </div>
                            </div>
                        </div>
                    </article>
                    <footer class="page-footer">
                    <div class="row gy-2">
                        <div class="col-12 col-sm">
                        <a href="<@spring.url "/home/inquire_step01" />" class="btn btn-light btn-lg w-100" type="button" title="返回查詢"><i
                            class="fa-duotone fa-arrow-left-long me-1"></i>回查詢</a>
                        </div>
                        <div class="col-12 col-sm">
                            <button type="submit" class="btn btn-paleYellow btn-lg w-100">
                                送出
                            </button>
                        </div>
                    </div>
                    </footer>
            </form>
        </section>
    </main>
    <footer class="footer" id="footer">
        <#include "*/page/footer.ftl">
    </footer>
    <a class="scroll-to-top btn" href="#top" title="至頂">
        <i class="fa-solid fa-angle-up fa-fw"></i>
        <span class="sr-only">至頂</span>
    </a>
</body>

</html>