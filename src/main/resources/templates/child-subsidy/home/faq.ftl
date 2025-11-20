<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
  <meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
  <title>問答集｜育兒津貼加碼補助平台-新竹市政府</title>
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
    <#-- page/header.html -->
  </header>
  <main class="main">
    <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
    <section class="container">
      <header class="page-header">
        <ol class="breadcrumb">
          <li class="breadcrumb-item"><a href="index.html"><i class="fa-regular fa-house-chimney"></i><span
                class="visually-hidden">首頁</span></a></li>
          <li class="breadcrumb-item active">目前頁面：</li>
        </ol>
        <h2 class="text-center text-darkTheme">問答集</h2>
      </header>

      <div class="accordion" id="accordionExample">
        <#-- 使用 FreeMarker 循環問答集 -->
        <#list faqList as faq>
          <div class="accordion-item">
            <div class="accordion-header">
              <button class="accordion-button <#if faq?index != 0>collapsed</#if>" type="button"
                data-bs-toggle="collapse" data-bs-target="#collapse${faq?index}" 
                aria-expanded="${faq?index == 0?string('true','false')}" 
                aria-label="收合 ${faq.title} 內容">
                <i class="fa-duotone fa-circle-question text-primary me-2"></i>${faq.title}
              </button>
            </div>
            <div id="collapse${faq?index}" class="accordion-collapse collapse <#if faq?index == 0>show</#if>" 
                 data-bs-parent="#accordionExample">
              <div class="accordion-body">
                <#list faq.contents as content>
                  <p class="text-indent">${content}</p>
                </#list>
              </div>
            </div>
          </div>
        </#list>
      </div>

    </section>
  </main>

  <footer class="footer" id="footer">
    <#-- page/footer.html -->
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
