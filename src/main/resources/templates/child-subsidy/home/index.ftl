<#ftl output_format="HTML" />
<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
  <title>首頁｜育兒津貼加碼補助平台-新竹市政府</title>
  <#include "*/include/meta.ftl" />
</head>

<body>
  <#-- include header -->
    <header class="header" id="header">
      <#include "*/page/header.ftl">
    </header>
    <main class="index-main">
      <a href="#C" id="AC" name="C" accesskey="C" title="主要內容區塊" class="visually-hidden-focusable">:::</a>
      <section class="container">
        <div class="main-function">
          <img src="<@spring.url "/img/mascot02.png" />" class="img-fluid" alt="">
          <div class="btn-index-group" role="group" aria-label="Basic example">
            <a class="btn-index" href="<@spring.url "/home/apply_step" />">
            <i class="fa-regular fa-file-pen fa-fw"></i>
            <div class="font">我要申請</div>
            </a>
            <a class="btn-index" href="<@spring.url "/home/makeup_step01" />">
            <i class="fa-regular fa-magnifying-glass fa-fw"></i>
            <div class="font">我要查詢</div>
            </a>
            <a class="btn-index" href="<@spring.url "/home/revise_step01" />">
            <i class="fa-regular fa-user-pen fa-fw"></i>
            <div class="font">修改個人資料</div>
            </a>
            <a class="btn-index" href="<@spring.url "/home/inquire_step01" />">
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
                <#list noticeList?default([]
                  ) as notice>
                  <a class="list-info" role="button" data-bs-toggle="modal" data-bs-target="#viewModal1${(notice.id)!""}" aria-label="開啟系統公告互動視窗">
                    <div class="list-date">
                      ${notice.date}
                    </div>
                    <div class="list-title">
                      ${notice.title}
                    </div>
                  </a>
                </#list>
            </div>
            <a class="more" href="<@spring.url "/home/public-notice" />">看更多<span class="visually-hidden">系統公告</span></a>
          </div>
        </div>
        <div class="activity-info">
          <span class="title">活動資訊</span>
          <div class="box">
            <div class="list-group">
              <#list activityList?default([]
                ) as activity>
                <a class="list-info" role="button" data-bs-toggle="modal" data-bs-target="#viewModal2${(activity.id)!""}" aria-label="開啟活動資訊互動視窗">
                  <div class="list-date">
                    ${activity.date}
                  </div>
                  <div class="list-title">
                    ${activity.title}
                  </div>
                </a>
              </#list>
            </div>
            <a class="more" href="<@spring.url "/home/activity-info" />">看更多<span class="visually-hidden">活動資訊</span></a>
          </div>
        </div>
      </section>
    </main>
    <#-- include footer -->
      <footer class="footer" id="footer">
        <#include "*/page/footer.ftl">
      </footer>
      <a class="scroll-to-top btn" href="#top" title="至頂">
        <i class="fa-solid fa-angle-up fa-fw"></i><span class="sr-only">至頂</span>
      </a>
  <#list noticeList as item>
  <div class="modal fade" id='viewModal1${(item.id)!""}' aria-hidden="true" tabindex="0">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <div class="modal-title">
            ${item.title}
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
  <#list activityList as item>
  <div class="modal fade" id='viewModal2${(item.id)!""}' aria-hidden="true" tabindex="0">
    <div class="modal-dialog modal-dialog-centered">
      <div class="modal-content">
        <div class="modal-header">
          <div class="modal-title">
            ${item.title}
          </div>
          <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="關閉系統公告互動視窗"><span
              class="visually-hidden">關閉</span></button>
        </div>
        <div class="modal-body p-0">
          <table class="table mb-0">
            <caption class="sr-only">公告內容</caption>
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