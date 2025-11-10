<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
  <meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
  <title>110年度申請案件查詢/修改｜育兒津貼加碼補助平台-新竹市政府</title>
  <link rel="shortcut icon" href="${contextPath!}/img/favicon.ico" />
  <link rel="bookmark" href="${contextPath!}/img/favicon.ico" />
  <!-- theme -->
  <link rel="stylesheet" href="${contextPath!}/css/all.css">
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
            <a href="${contextPath!}/">
              <i class="fa-regular fa-house-chimney"></i>
              <span class="visually-hidden">首頁</span>
            </a>
          </li>
          <li class="breadcrumb-item active">目前頁面：</li>
        </ol>
        <h2 class="text-center text-darkTheme">我要補件</h2>
      </header>

      <form action="${formAction!''}" method="post">
        <article class="row">
          <div class="page-main p-3 py-lg-4 col-12 col-lg-8 col-xl-6 mx-auto">
            <div class="text-center mb-3 text-red">以下*欄位必須提供</div>

            <!-- 案件類型 -->
            <div class="row mb-3">
              <label for="caseType" class="col-12 col-form-label"><span class="text-red">*</span>案件類型</label>
              <div class="col-12">
                <select class="form-select form-select-lg" id="caseType" name="caseType" aria-label="案件類型下拉選單">
                  <#list caseTypes!["線上申辦","郵寄申請"] as type>
                    <option value="${type}" <#if type == selectedCaseType!"" >selected</#if>>${type}</option>
                  </#list>
                </select>
              </div>
            </div>

            <!-- 身分證字號 -->
            <div class="row mb-3">
              <label for="IdCardNumber" class="col-12 col-form-label"><span class="text-red">*</span>身分證字號</label>
              <div class="col-12">
                <input type="text" class="form-control form-control-lg" id="IdCardNumber" name="IdCardNumber"
                       placeholder="請輸入身分證字號"
                       value="${IdCardNumber!}" aria-label="英文字母+數字9碼">
              </div>
            </div>

            <!-- 案件編號 -->
            <div class="row mb-3">
              <label for="caseNumber" class="col-12 col-form-label"><span class="text-red">*</span>案件編號</label>
              <div class="col-12">
                <input type="text" class="form-control form-control-lg" id="caseNumber" name="caseNumber"
                       placeholder="請輸入案件編號"
                       value="${caseNumber!}" aria-label="共計八碼，前兩碼為大寫英文字母，第三碼至第八碼為數字碼。">
              </div>
            </div>

            <!-- 識別碼 -->
            <div class="row gx-2">
              <label for="accountNumber" class="col-12 col-form-label"><span class="text-red">*</span>識別碼</label>
              <div class="col-12 col-sm-5">
                <input type="text" class="form-control form-control-lg" id="accountNumber" name="accountNumber"
                       placeholder="請輸入識別碼" value="${accountNumber!}"
                       aria-label="共計八碼，首碼以英文字母代表直轄市、縣（市）別，第二碼至第八碼為數字碼。">
              </div>
              <div class="col">
                <input type="text" class="form-control form-control-lg text-center" placeholder="識別碼"
                       value="${generatedCode!}" disabled aria-label="識別碼產生">
              </div>
              <div class="col">
                <button type="button" class="btn btn-light btn-lg w-100 d-sm-flex justify-content-center align-items-center">
                  <i class="fa-duotone fa-volume me-1"></i><span class="d-none d-sm-block">語音</span>
                </button>
              </div>
              <div class="col">
                <button type="button" class="btn btn-light btn-lg w-100 d-sm-flex justify-content-center align-items-center">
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
  <script src="${contextPath!}/fontawesome/js/all.js"></script>
  <!-- theme -->
  <script src="${contextPath!}/js/all.js"></script>
</body>

</html>
