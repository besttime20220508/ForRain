<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <title>
    ${pageTitle!}｜育兒津貼加碼補助平台-新竹市政府</title>
  <#include "*/include/meta.ftl" />
</head>

<body class="">
    <header class="header" id="header">
        <#include "*/page/header.ftl">
    </header>
  <main class="main">
    <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
    <section class="container">
      <div class="page-header">
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="index.html"><i class="fa-regular fa-house-chimney"></i><span class="visually-hidden">首頁</span></a></li>
          <li class="breadcrumb-item active">目前頁面：</li>
        </ol>
        <h2 class="text-center text-darkTheme">
          網站導覽
        </h2>
      </div>
      <article class="page-main">
        <p>本網站依照「無障礙網頁開發規範」原則設計， 遵循無障礙網站設計之規範提供網頁導盲磚(:::)、網站導覽 (Site Navigator)、鍵盤快速鍵 (Access Key) 等設計方式。 下列為本網站使用鍵盤快速鍵
          (Access Key) 操作方式說明：</p>
        <p>本網站的便捷鍵﹝Accesskey，也稱為快速鍵﹞設定如下：</p>
        <ul class="pb-2">
          <li>Alt+U (Edge,Chrome), Alt+Shift+U (Firefox)：選單連結區塊，此區塊列有本網站主要連結。</li>
          <li>Alt+C (Edge,Chrome), Alt+Shift+C (Firefox)：中央內容區塊，為本頁主要內容區。</li>
          <li>Alt+B (Edge,Chrome), Alt+Shift+B (Firefox)：頁尾網站資訊。</li>
        </ul>
        <div class="row">
          <div class="col-sm-6 pb-3"><a href="<@spring.url "/home/apply_step" />" class="btn btn-paleTheme btn-lg w-100"
              role="button">我要申請</a></div>
          <div class="col-sm-6 pb-3"><a href="<@spring.url "/home/makeup_step01" />" class="btn btn-paleTheme btn-lg w-100"
              role="button">我要查詢</a></div>
          <div class="col-sm-6 pb-3"><a href="<@spring.url "/home/revise_step01" />" class="btn btn-paleTheme btn-lg w-100"
              role="button">修改個人資料</a></div>
          <div class="col-sm-6 pb-3"><a href="<@spring.url "/home/inquire_step01" />" class="btn btn-paleTheme btn-lg w-100"
              role="button">我要補件</a></div>
          <div class="col-sm-6 pb-3"><a href="<@spring.url "/home/public-notice" />" class="btn btn-paleTheme btn-lg w-100"
              role="button">系統公告</a></div>
          <div class="col-sm-6 pb-3"><a href="<@spring.url "/home/activity-info" />" class="btn btn-paleTheme btn-lg w-100"
              role="button">活動資訊</a></div>
        </div>
      </article>
    </section>
  </main>
  <footer class="footer" id="footer">
    <#include "*/page/footer.ftl">
  </footer>s
  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>
</body>

</html>