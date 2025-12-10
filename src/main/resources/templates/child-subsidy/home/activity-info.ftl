<#ftl output_format="HTML" />
<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <title>資訊安全與隱私權政策｜育兒津貼加碼補助平台-新竹市政府</title>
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
                  <td data-label="發布日期｜">
                    ${activity.date}
                  </td>
                  <td class="text-start" data-label="標題｜">
                    ${activity.title}
                  </td>
                  <td data-label="功能｜">
                    <button type="button" class="btn btn-outline-primary btn-sm" data-bs-toggle="modal"
                      data-bs-target="#viewModal${(activity.id)!""}" aria-label="開啟活動資訊互動視窗"><i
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
                <a class="page-link" href="${page.url}">
                  ${page.number}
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
  <#list activityList as item>
  <!-- 活動資訊Modal -->
  <div class="modal fade" id='viewModal${(item.id)!""}' aria-hidden="true" tabindex="0">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <div class="modal-title">活動資訊</div>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="關閉活動資訊互動視窗"><span
              class="visually-hidden">關閉</span></button>
        </div>
        <div class="modal-body p-0">
          <table class="table mb-0">
            <caption class="sr-only">活動資訊</caption>
            <tbody>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row" style="width: 20%;">標題</th>
                <td style="width: 80%;">
                  ${item.title}
                </td>
              </tr>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row">發布日期</th>
                <td>
                  ${item.date}
                </td>
              </tr>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row">內容</th>
                <td>
                  ${(item.contentHtml?no_esc)!""}
                </td>
              </tr>
              <tr>
                <th class="bg-paleTheme bg-opacity-25 text-center" scope="row">附件</th>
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