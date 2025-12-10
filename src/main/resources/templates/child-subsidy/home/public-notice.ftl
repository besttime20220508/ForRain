<#ftl output_format="HTML" />
<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <#include "*/include/meta.ftl" />
  <title>資訊安全與隱私權政策｜育兒津貼加碼補助平台-新竹市政府</title>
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
        <h2 class="text-center text-darkTheme">系統公告</h2>
      </header>
      <article class="page-main p-3">
        <table class="table table-rwd text-center">
          <caption class="sr-only">系統公告表格</caption>
          <thead class="bg-paleYellow">
            <tr>
              <th scope="col">發布日期</th>
              <th scope="col">標題</th>
              <th scope="col">功能</th>
            </tr>
          </thead>
          <tbody>
            <#list noticeList as item>
              <tr>
                <td data-label="發布日期｜">
                  ${item.date}
                </td>
                <td class="text-start" data-label="標題｜">
                  ${item.title}
                </td>
                <td data-label="功能｜">
                  <button type="button" class="btn btn-outline-primary btn-sm" data-bs-toggle="modal"
                    data-bs-target="#viewModal${(item.id)!""}" aria-label="開啟系統公告互動視窗"><i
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
          <#list 1..totalPages as page>
            <li class="page-item <#if page == currentPage>active</#if>">
              <a class="page-link" href="#">
                ${page}
              </a>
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
    <#include "*/page/footer.ftl">
  </footer>
  <a class="scroll-to-top btn" href="#top" title="至頂">
    <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
  </a>
  <#list noticeList as item>
  <!-- 系統公告Modal -->
  <div class="modal fade" id='viewModal${(item.id)!""}' aria-hidden="true" tabindex="0">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <div class="modal-title">
            公告內容
          </div>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="關閉系統公告互動視窗"><span
              class="visually-hidden">關閉</span></button>
        </div>
        <div class="modal-body p-0">
          <table class="table mb-0">
            <caption class="sr-only">公告內容</caption>
            <tbody>
              <tr>
                <th class="bg-paleYellow bg-opacity-25 text-center" scope="row" style="width: 20%;">標題</th>
                <td style="width: 80%;">
                  ${item.title}
                </td>
              </tr>
              <tr>
                <th class="bg-paleYellow bg-opacity-25 text-center" scope="row">發布日期</th>
                <td>
                  ${item.date}
                </td>
              </tr>
              <tr>
                <th class="bg-paleYellow bg-opacity-25 text-center" scope="row">內容</th>
                <td>
                  ${(item.contentHtml?no_esc)!""}
                </td>
              </tr>
              <tr>
                <th class="bg-paleYellow bg-opacity-25 text-center" scope="row">附件</th>
                <td>
                  <#if (item.file.id)??>
                    <a download
                      href="<@spring.url "/admin/attach/${(item.file.id)!}" />">${(item.file.name)!""}
                      <i class="fa-solid fa-download fa-fw ms-1 text-success"></i></a>
                  </#if>
                </td>
              </tr>
            </tbody>
          </table>
        </div>
        <div class="modal-footer">
          <button type="button" class="btn btn-outline-primary rounded-pill" data-bs-dismiss="modal"
            aria-label="關閉系統公告互動視窗">關閉</button>
        </div>
      </div>
    </div>
  </div>
  </#list>
</body>

</html>