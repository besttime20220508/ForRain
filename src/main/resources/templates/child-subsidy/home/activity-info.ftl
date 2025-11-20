<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <meta name="copyright" content="本網頁著作權屬台灣資服科技股份有限公司">
  <meta name="description" content="新竹市政府-育兒津貼加碼補助平台網站介紹">
  <title>資訊安全與隱私權政策｜育兒津貼加碼補助平台-新竹市政府</title>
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
    <!-- page/header.html -->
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
        <h2 class="text-center text-darkTheme">活動資訊</h2>
      </header>
      <article class="page-main p-3">
        <table class="table table-rwd text-center">
          <caption class="sr-only">活動資訊表格</caption>
          <thead class="bg-paleTheme">
            <tr>
              <th scope="col">發布日期</th>
              <th scope="col">標題</th>
              <th scope="col">功能</th>
            </tr>
          </thead>
          <tbody>
            <#-- 活動列表迴圈 -->
            <#list activityList as activity>
            <tr>
              <td data-label="發布日期｜">${activity.date}</td>
              <td class="text-start" data-label="標題｜">${activity.title}</td>
              <td data-label="功能｜">
                <button type="button" class="btn btn-outline-primary btn-sm" data-bs-toggle="modal"
                  data-bs-target="#activityInfoModal" aria-label="開啟活動資訊互動視窗"><i
                    class="fa-solid fa-eye me-1"></i>檢視</button>
              </td>
            </tr>
            </#list>
          </tbody>
        </table>
      </article>
      <div class="page-footer">
        <ul class="pagination">
          <li class="page-item">
            <a class="page-link" href="#"><i class="fa-regular fa-angle-left fa-fw fa-lg"></i><span
                class="sr-only">最前頁</span></a>
          </li>
          <#-- 分頁迴圈 -->
          <#list pageList as page>
          <li class="page-item <#if page.current?? && page.current>active</#if>">
            <a class="page-link" href="${page.url}">${page.number}</a>
          </li>
          </#list>
          <li class="page-item">
            <a class="page-link" href="#"><i class="fa-regular fa-angle-right fa-fw fa-lg"></i><span
                class="sr-only">最末頁</span></a>
          </li>
        </ul>
      </div>
    </section>
  </main>
  <footer class="footer" id="footer">
    <!-- page/footer.html -->
  </footer>
  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>
   <!-- 活動資訊Modal -->
  <div class="modal fade" id="activityInfoModal" aria-hidden="true" tabindex="0">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <div class="modal-title">活動資訊</div>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="關閉活動資訊互動視窗"><span
              class="visually-hidden">關閉</span></button>
        </div>
        <div class="modal-body p-0">
          <table class="table mb-0">
            <caption class="sr-only">公告內容</caption>
            <tbody>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row" style="width: 20%;">標題</th>
                <td style="width: 80%;">${selectedActivity.title!''}</td>
              </tr>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row">發布日期</th>
                <td>${selectedActivity.date!''}</td>
              </tr>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row">內容</th>
                <td>
                  <#list selectedActivity.content as paragraph>
                  <p>${paragraph}</p>
                  </#list>
                </td>
              </tr>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row">附件</th>
                <td>
                  <#if selectedActivity.attachment??>
                  <a href="${selectedActivity.attachment.url}" class="btn btn-info btn-sm fa-download" type="button" role="button" target="_blank"
                    title="[開新分頁下載]">${selectedActivity.attachment.name}</a>
                  </#if>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-outline-primary rounded-pill" data-bs-dismiss="modal"
            aria-label="關閉活動資訊互動視窗">關閉</button>
        </div>
      </div>
    </div>
  </div>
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
