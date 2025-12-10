<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <title>110年度申請案件查詢/修改｜育兒津貼加碼補助平台-新竹市政府</title>
  <#include "*/include/meta.ftl" />
</head>

<body>
  <header class="header" id="header">
    <#include "*/page/header.ftl">
  </header>
  <main class="main">
    <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
    <section class="container">
      <header class="page-header">
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="${contextPath}/">
              <!-- 根目錄會對應 index.ftl -->
              <i class="fa-regular fa-house-chimney"></i>
              <span class="visually-hidden">首頁</span>
            </a>
          </li>
          <li class="breadcrumb-item active">修改個人資料</li>
        </ol>
        <h2 class="text-center text-darkTheme">修改個人資料</h2>
      </header>
      <#assign action="/home/revise_step02" />
      <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
      <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
        <article class="row">
          <div class="page-main p-3 py-lg-4 col-12 col-lg-8 col-xl-6 mx-auto">
            <div class="text-center mb-3 text-red">以下*欄位必須提供</div>
            <div class="row mb-3">
              <label for="IdCardNumber" class="col-12 col-form-label"><span class="text-red">*</span>幼兒身分證</label>
              <div class="col-12">
                <@tist.text path="main.idNumber" attributes='required' addClass='valid-tw-id' />
              </div>
            </div>
            <div class="row mb-3">
              <label for="name" class="col-12 col-form-label"><span class="text-red">*</span>案件編號</label>
              <div class="col-12">
                <@tist.text path="main.number" attributes='required' />
              </div>
            </div>
            <!-- 識別碼 -->
            <div class="row gx-2">
              <label for="kaptcha" class="col-12 col-form-label"><span class="text-red">*</span>識別碼</label>
              <div class="col-12 col-sm-5">
                <input type="text" class="form-control form-control-lg" name="kaptcha" required
                  placeholder="請輸入識別碼"
                  value="${kaptcha!}"
                  aria-label="識別碼">
                <div id="message" class="text-danger">${(message)!}</div>
              </div>
              <div class="col">
                <span class="input-group-text p-0">
                    <img id="kaptcha" class="img-fluid img-captcha-height" src="<@spring.url "/images/kaptcha.jpg"/>"
                          alt="驗證碼圖示">
                </span>
              </div>
              <div class="col">
                <button type="button" class="btn btn-light btn-lg w-100 d-sm-flex justify-content-center align-items-center">
                  <i class="fa-duotone fa-volume me-1"></i><span class="d-none d-sm-block">語音</span>
                </button>
              </div>
              <div class="col">
                <button type="button" class="btn btn-light btn-lg w-100 d-sm-flex justify-content-center align-items-center" onclick="refreshKaptcha()">
                  <i class="fa-duotone fa-repeat me-1"></i><span class="d-none d-sm-block">重整</span>
                </button>
              </div>
            </div>
          </div>
        </article>
        <footer class="page-footer">
          <div class="row gy-2">
            <div class="col-12 col-sm-6 mx-auto">
              <button type="submit" class="btn btn-paleYellow btn-lg w-100">
                <i class="fa-regular fa-magnifying-glass me-1"></i>查詢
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
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>
</body>

</html>