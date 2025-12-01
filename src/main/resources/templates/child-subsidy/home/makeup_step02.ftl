<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
    <title>
        ${pageTitle! '查詢結果｜育兒津貼加碼補助平台-新竹市政府'}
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
                        <a href="<@spring.url '/inquire_step01'/>">我要查詢</a>
                    </li>
                    <li class="breadcrumb-item active">目前頁面：</li>
                </ol>
                <h2 class="text-center text-darkTheme">查詢結果</h2>
            </header>
            <form>
                <article class="row">
                    <div class="alert alert-warning p-3 py-lg-4 col-12 col-lg-8 col-xl-6 mx-auto">
                        <div class="mb-3">您的案件編號<span class="badge rounded-pill bg-warning text-dark">${(number?c)!''}</span>：</div>
                        <div class="text-red text-center h4 mb-3">${label}</div>
                    </div>
                </article>
                <footer class="page-footer">
                    <div class="row gy-2">
                        <div class="col-12 col-sm">
                        <a href="<@spring.url "/home/makeup_step01" />" class="btn btn-light btn-lg w-100" type="button" title="返回查詢"><i
                            class="fa-duotone fa-arrow-left-long me-1"></i>回查詢</a>
                        </div>
                        <div class="col-12 col-sm">
                        <a href="<@spring.url "/home" />" class="btn btn-paleTheme btn-lg w-100" type="button"><i
                            class="fa-regular fa-house-chimney me-1"></i>首頁</a>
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