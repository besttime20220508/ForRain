<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <title>相關連結｜育兒津貼加碼補助平台-新竹市政府</title>
  <#include "*/include/meta.ftl" />
</head>

<body class="">
  <header class="header" id="header">
    <#-- 可引入 header.ftl -->
      <#include "*/page/header.ftl">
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
        <h2 class="text-center text-darkTheme">檔案下載</h2>
      </header>
      <article class="page-main">
        <div class="row g-4">
          <#-- 使用 Freemarker 迴圈生成連結 -->
            <#list list as item>
              <div class="col-12 col-sm-6 col-lg-4 col-xl-3">
                <a href="<@spring.url "/admin/attach/${item.file.id}" />" download target="_blank" title="[另開新視窗下載檔案]">
                  <i class="fa-solid fa-download fa-fw ms-1 text-success"></i>${item.description}
                </a>
              </div>
            </#list>
        </div>
      </article>
    </section>
  </main>
  <footer class="footer" id="footer">
    <#-- 可引入 footer.ftl -->
      <#include "*/page/footer.ftl">
  </footer>
  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>
</body>

</html>