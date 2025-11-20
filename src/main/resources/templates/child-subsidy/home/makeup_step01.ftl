<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
  <meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
  <title>${pageTitle! '111年度已核定案件審核結果查詢｜育兒津貼加碼補助平台-新竹市政府'}</title>

  <link rel="shortcut icon" href="/img/favicon.ico" />
  <link rel="bookmark" href="/img/favicon.ico" />

  <!-- theme -->
  <link rel="stylesheet" href="/css/all.css">
  <noscript>
    『您的瀏覽器不支援JavaScript功能，若網頁功能無法正常使用時，請開啟瀏覽器JavaScript狀態』
  </noscript>
</head>

<body>
  <header class="header" id="header">
    <#include "page/header.ftl">
  </header>

  <main class="main">
    <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
    <section class="container">
      <header class="page-header">
        <ol class="breadcrumb">
          <li class="breadcrumb-item">
            <a href="/home/"><i class="fa-regular fa-house-chimney"></i><span class="visually-hidden">首頁</span></a>
          </li>
          <li class="breadcrumb-item active">目前頁面：</li>
        </ol>
        <h2 class="text-center text-darkTheme">我要查詢</h2>
      </header>

      <form action="/search" method="post">
        <article class="row">
          <div class="page-main p-3 py-lg-4 col-12 col-lg-8 col-xl-6 mx-auto">
            <div class="text-center mb-3 text-red">以下*欄位必須提供</div>

            <div class="row mb-3">
              <label for="IdCardNumber" class="col-12 col-form-label"><span class="text-red">*</span>身分證字號</label>
              <div class="col-12">
                <input type="text" class="form-control form-control-lg" id="IdCardNumber" name="idCardNumber"
                       placeholder="請輸入身分證字號" aria-label="英文字母+數字9碼">
              </div>
            </div>

            <div class="row mb-3">
              <label for="name" class="col-12 col-form-label"><span class="text-red">*</span>姓名</label>
              <div class="col-12">
                <input type="text" class="form-control form-control-lg" id="name" name="name"
                       placeholder="請輸入姓名" aria-label="身分證上真實姓名">
              </div>
            </div>

            <div class="row mb-3">
              <label for="birthyYear" class="col-12 col-form-label"><span class="text-red">*</span>出生日期</label>
              <div class="col-12">
                <div class="row g-0">
                  <div class="col-sm">
                    <select class="form-select form-select-lg" id="birthyYear" name="birthYear" aria-label="出生年下拉選單">
                      <option selected>年</option>
                      <#list 2020..2025 as y>
                        <option value="${y}年">${y}年</option>
                      </#list>
                    </select>
                  </div>
                  <div class="col-sm">
                    <select class="form-select form-select-lg" id="birthyMonth" name="birthMonth" aria-label="出生月下拉選單">
                      <option selected>月</option>
                      <#list 1..12 as m>
                        <option value="${m}月">${m}月</option>
                      </#list>
                    </select>
                  </div>
                  <div class="col-sm">
                    <select class="form-select form-select-lg" id="birthyDay" name="birthDay" aria-label="出生日下拉選單">
                      <option selected>日</option>
                      <#list 1..31 as d>
                        <option value="${d}日">${d}日</option>
                      </#list>
                    </select>
                  </div>
                </div>
              </div>
            </div>

            <div class="row mb-3">
              <label for="accountNumber" class="col-12 col-form-label"><span class="text-red">*</span>戶口名簿戶號</label>
              <div class="col-12">
                <input type="text" class="form-control form-control-lg" id="accountNumber" name="accountNumber"
                       placeholder="請輸入戶口名簿戶號"
                       aria-label="共計八碼，首碼以英文字母代表直轄市、縣（市）別，第二碼至第八碼為數字碼。">
              </div>
            </div>

            <div class="row gx-2">
              <label class="col-12 col-form-label"><span class="text-red">*</span>識別碼</label>
              <div class="col-12 col-sm-5">
                <input type="text" class="form-control form-control-lg" id="captchaInput" name="captchaInput"
                       placeholder="請輸入識別碼">
              </div>
              <div class="col">
                <input type="text" class="form-control form-control-lg text-center"
                       placeholder="識別碼" value="${captchaCode! '82d7'}" disabled>
              </div>
              <div class="col">
                <button type="button" class="btn btn-light btn-lg w-100">
                  <i class="fa-duotone fa-volume me-1"></i><span>語音</span>
                </button>
              </div>
              <div class="col">
                <button type="button" class="btn btn-light btn-lg w-100">
                  <i class="fa-duotone fa-repeat me-1"></i><span>重整</span>
                </button>
              </div>
            </div>
          </div>
        </article>

        <footer class="page-footer">
          <div class="row gy-2">
            <div class="col-12 col-sm-6 mx-auto">
              <button class="btn btn-paleYellow btn-lg w-100" type="submit">
                <i class="fa-regular fa-magnifying-glass me-1"></i>查詢
              </button>
            </div>
          </div>
        </footer>
      </form>
    </section>
  </main>

  <footer class="footer" id="footer">
    <#include "page/footer.ftl">
  </footer>

  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>

  <!-- JS -->
  <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
  <script src="/fontawesome/js/all.js"></script>
  <script src="/js/all.js"></script>
</body>
</html>
