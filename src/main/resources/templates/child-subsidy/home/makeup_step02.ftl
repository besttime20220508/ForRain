<!DOCTYPE html>
<html lang="zh-Hant-TW">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
  <meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
  <title>${pageTitle!''}</title> <!-- 動態標題 -->
  <link rel="shortcut icon" href="/img/favicon.ico" />
  <link rel="bookmark" href="/img/favicon.ico" />
  <link rel="stylesheet" href="/css/all.css">
  <noscript>
    『您的瀏覽器不支援JavaScript功能，若網頁功能無法正常使用時，請開啟瀏覽器JavaScript狀態』
  </noscript>
</head>

<body>
  <header class="header" id="header">
    <!-- 可用 include 引入共用頁首 -->
    <#-- <#include "page/header.ftl"> -->
  </header>

  <main class="main">
    <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
    <section class="container">
      <header class="page-header">
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="/home/"><i class="fa-regular fa-house-chimney"></i><span class="visually-hidden">首頁</span></a>
          </li>
          <li class="breadcrumb-item"><a href="/home/makeup_step01">我要查詢</a></li>
          <li class="breadcrumb-item active">目前頁面：</li>
        </ol>
        <h2 class="text-center text-darkTheme">查詢結果</h2>
      </header>

      <form>
        <article class="row">
          <div class="alert alert-warning p-3 py-lg-4 col-12 col-lg-8 col-xl-6 mx-auto text-center">
            <div>111年度核准案件</div>
            <div class="text-red h4 my-3">
              ${resultMessage!"經系統計算,符合請領資格。<br>急難舒困金10000元"}
            </div>
          </div>
        </article>

        <footer class="page-footer">
          <div class="row gy-2">
            <div class="col-12 col-sm">
              <a href="/home/makeup_step01" class="btn btn-light btn-lg w-100" type="button" title="返回查詢">
                <i class="fa-duotone fa-arrow-left-long me-1"></i>回查詢
              </a>
            </div>
            <div class="col-12 col-sm">
              <a href="/home/" class="btn btn-paleTheme btn-lg w-100" type="button">
                <i class="fa-regular fa-house-chimney me-1"></i>首頁
              </a>
            </div>
          </div>
        </footer>
      </form>
    </section>
  </main>

  <footer class="footer" id="footer">
    <!-- 可 include footer -->
    <#-- <#include "page/footer.ftl"> -->
  </footer>

  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>

  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.10.2/dist/umd/popper.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.min.js"></script>
  <script src="/fontawesome/js/all.js"></script>
  <script src="/js/all.js"></script>
</body>
</html>
