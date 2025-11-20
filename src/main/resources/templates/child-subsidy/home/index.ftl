<!DOCTYPE html>
<html lang="zh-Hant-TW">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
  <meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
  <title>首頁｜育兒津貼加碼補助平台-新竹市政府</title>
  <link rel="shortcut icon" href="/img/favicon.ico" />
  <link rel="bookmark" href="/img/favicon.ico" />
  <!-- CSS -->
  <link rel="stylesheet" href="/css/all.css">
  <noscript>
    『您的瀏覽器不支援JavaScript功能，若網頁功能無法正常使用時，請開啟瀏覽器JavaScript狀態』
  </noscript>
</head>

<body>
  <#-- include header -->
  <#include "page/header.ftl">

  <main class="index-main">
    <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
    <section class="container">
      <div class="main-function">
        <img src="/img/mascot02.png" class="img-fluid" alt="">
        <div class="btn-index-group" role="group" aria-label="Basic example">
          <a class="btn-index" href="/home/apply_step01">
            <i class="fa-regular fa-file-pen fa-fw"></i>
            <div class="font">我要申請</div>
          </a>
<a class="btn-index" href="/home/makeup_step01">
  <i class="fa-regular fa-magnifying-glass fa-fw"></i>
  <div class="font">我要查詢</div>
</a>
          <a class="btn-index" href="/home/revise_step01">
            <i class="fa-regular fa-user-pen fa-fw"></i>
            <div class="font">修改個人資料</div>
          </a>
          <a class="btn-index" href="/home/inquire_step01">
            <i class="fa-regular fa-file-circle-plus fa-fw"></i>
            <div class="font">我要補件</div>
          </a>
        </div>
      </div>

      <div class="public-notice">
        <span class="title">系統公告</span>
        <div class="box">
          <div class="list-group">
            <#-- 範例動態列表，若無資料則不報錯 -->
            <#list noticeList?default([]) as notice>
              <a class="list-info" role="button" data-bs-toggle="modal" href="#publicNoticeModal" aria-label="開啟系統公告互動視窗">
                <div class="list-date">${notice.date}</div>
                <div class="list-title">${notice.title}</div>
              </a>
            </#list>
          </div>
          <a class="more" href="/home/public-notice">看更多<span class="visually-hidden">系統公告</span></a>
        </div>
      </div>

      <div class="activity-info">
        <span class="title">活動資訊</span>
        <div class="box">
          <div class="list-group">
            <#list activityList?default([]) as activity>
              <a class="list-info" role="button" data-bs-toggle="modal" href="#activityInfoModal" aria-label="開啟活動資訊互動視窗">
                <div class="list-date">${activity.date}</div>
                <div class="list-title">${activity.title}</div>
              </a>
            </#list>
          </div>
          <a class="more" href="/home/activity-info">看更多<span class="visually-hidden">活動資訊</span></a>
        </div>
      </div>

    </section>
  </main>

  <#-- include footer -->
  <#include "page/footer.ftl">

  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>

  <!-- JS -->
  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.10.2/dist/umd/popper.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.min.js"></script>
  <script src="/fontawesome/js/all.js"></script>
  <script src="/js/all.js"></script>
</body>
</html>
