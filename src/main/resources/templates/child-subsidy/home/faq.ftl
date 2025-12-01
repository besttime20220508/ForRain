<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <title>問答集｜育兒津貼加碼補助平台-新竹市政府</title>
  <#include "*/include/meta.ftl" />
</head>

<body class="">
    <header class="header" id="header">
        <#include "*/page/header.ftl">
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
                  aria-label="收合 ${faq.question} 內容">
                  <i class="fa-duotone fa-circle-question text-primary me-2"></i>
                  ${faq.question}
                </button>
              </div>
              <div id="collapse${faq?index}" class="accordion-collapse collapse <#if faq?index == 0>show</#if>"
                data-bs-parent="#accordionExample">
                <div class="accordion-body">
                  ${faq.answer}
                </div>
              </div>
            </div>
          </#list>
      </div>
    </section>
  </main>
  <footer class="footer" id="footer">
    <#include "*/page/footer.ftl">
  </footer>
  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>
</body>

</html>