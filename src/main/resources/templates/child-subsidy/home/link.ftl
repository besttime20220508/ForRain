<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
  <meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
  <title>相關連結｜育兒津貼加碼補助平台-新竹市政府</title>
  <link rel="shortcut icon" href="/img/favicon.ico" />
  <link rel="bookmark" href="/img/favicon.ico" />
  <!-- theme -->
  <link rel="stylesheet" href="/css/all.css">
  <noscript>
    『您的瀏覽器不支援JavaScript功能，若網頁功能無法正常使用時，請開啟瀏覽器JavaScript狀態』
  </noscript>
</head>

<body class="">
  <header class="header" id="header">
    <#-- 可引入 header.ftl -->
    <#include "page/header.ftl">
  </header>
  <main class="main">
    <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
    <section class="container">
      <header class="page-header">
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="index.html">
              <i class="fa-regular fa-house-chimney"></i>
              <span class="visually-hidden">首頁</span>
            </a>
          </li>
          <li class="breadcrumb-item active">目前頁面：</li>
        </ol>
        <h2 class="text-center text-darkTheme">相關連結</h2>
      </header>
      <article class="page-main">
        <div class="row g-4">
          <#-- 使用 Freemarker 迴圈生成連結 -->
          <#list links as link>
            <div class="col-12 col-sm-6 col-lg-4 col-xl-3">
              <a href="${link.url}" class="btn-link" role="button" target="_blank" title="[另開新視窗]">
                <img src="${link.img}" class="img-fluid" alt="">
                <span class="visually-hidden">${link.alt}</span>
              </a>
            </div>
          </#list>
        </div>
      </article>
    </section>
  </main>
  <footer class="footer" id="footer">
    <#-- 可引入 footer.ftl -->
    <#include "page/footer.ftl">
  </footer>
  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>
  <!-- bootstrap -->
  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.10.2/dist/umd/popper.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.min.js"></script>
  <!-- fontawesome -->
  <script src="fontawesome/js/all.js"></script>
  <!-- theme -->
  <script src="js/home/all.js"></script>
</body>

</html>
