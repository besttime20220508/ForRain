<#ftl output_format="HTML" />
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml" lang="zh-Hant-TW">
<head>
    <#assign title="首頁-育兒津貼加碼補助平台｜新竹市政府社會局"/>
    <#include "*/include/meta.ftl" />
    <script src="<@spring.url "/js/chart.js" />"></script>
    <script>
        const amount = Number("${(amount)!}".replace(/,/g, ''));
        const amountEdu = Number("${(amountEdu)!}".replace(/,/g, ''));

        document.addEventListener("DOMContentLoaded", function () {
            const ctx = document.getElementById('amountPieChart').getContext('2d');
          
            new Chart(ctx, {
                type: 'doughnut',
                data: {
                    labels: ['0-2歲', '2.1-6歲'],
                    datasets: [{
                        data: [amount, amountEdu],
                        backgroundColor: [
                            'rgba(54, 162, 235, 0.8)',  // 藍
                            'rgba(255, 159, 64, 0.8)'   // 橘
                        ],
                        borderWidth: 2
                    }]
                },
                options: {
                    responsive: true,
                    maintainAspectRatio: false,
                    cutout: '60%',
                    plugins: {
                        legend: { position: 'bottom' }
                    }
                }
            });
        });    
    </script>
</head>
<body class="wrapper index_body" id="wrapper">
<#include "*/include/nav-top.ftl" />
<div id="layoutSidenav">
    <#include "*/include/nav-side.ftl" />
    <div id="layoutSidenav_content">
        <main>
            <section class="container">
                <div class="page-header">
                    <h2>儀表板</h2>
                </div>
                <div class="page-main">
                    <div class="row mb-3 billboard-content">
                        <table class="table table-rwd table-bordered table-striped">
                            <thead>
                            <tr>
                                <th class="text-center">
                                    ${yyy}年${month.code}
                                </th>
                                <th class="text-center">
                                    發放人數
                                </th>
                                <th class="text-center">
                                    發放人次
                                </th>
                                <th class="text-center">
                                    發放金額
                                </th>
                            </tr>
                            </thead>
                            <tbody class="text-center">
                                <tr>
                                    <td>0-2歲</td>
                                    <td>${(people)!}</td>
                                    <td>${(peopleTime)!}</td>
                                    <td>${(amount)!}</td>
                                </tr>
                                <tr>
                                    <td>2.1-6歲</td>
                                    <td>${(peopleEdu)!}</td>
                                    <td>${(peopleTimeEdu)!}</td>
                                    <td>${(amountEdu)!}</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </section>
            <section class="container">
                <div class="page-main">
                    <div class="row mb-3 billboard-content">
                        <canvas id="amountPieChart" style="width:300px !important; height:300px;"></canvas>
                    </div>
                </div>
            </section>
            <section class="container">
                <div class="page-header">
                    <h2>系統公告</h2>
                </div>
                <div class="page-main">
                    <div class="row mb-3 billboard-content">
                        <table class="table table-rwd table-bordered table-striped">
                            <thead>
                            <tr>
                                <th class="text-center">功能</th>
                                <th class="text-center">發布日期</th>
                                <th class="text-center">發布單位</th>
                                <th class="text-center">標題</th>
                            </tr>
                            </thead>
                            <tbody class="text-center">
                            <#list announcementList as item>
                                <tr>
                                    <td data-label="功能｜">
                                        <a href="#" type="button" role="button"
                                            class="btn btn-secondary btn-sm btn-sm"
                                            data-bs-toggle="modal"
                                            data-bs-target="#viewModal${(item.id)!""}">
                                            <i class="fa-solid fa-eye fa-fw me-1"></i>檢視
                                        </a>
                                    </td>
                                    <td>${(item.date)!""}</td>
                                    <td>
                                        ${(item.publisher)!""}
                                    </td>
                                    <td class="text-start">
                                        ${(item.title)!""}
                                    </td>
                                </tr>
                            </#list>
                            </tbody>
                        </table>
                    </div>
                </div>
            </section>
            <section class="container">
                <div class="page-header">
                    <h2>本月待辦事項</h2>
                </div>
                <div class="page-main">
                    <div class="row mb-3 billboard-content">
                        <table class="table table-rwd table-bordered table-striped">
                            <thead>
                            <tr>
                                <th class="text-center">
                                    處室
                                </th>
                                <th class="text-center">
                                    中央撥款<br>
                                    資料匯入
                                </th>
                                <th class="text-center">
                                    戶政父母請求檔<br>
                                    中央申請資料
                                </th>
                                <th class="text-center">
                                    戶政父母匯入<br>
                                    托補資料匯入
                                </th>
                                <th class="text-center">
                                    戶政請求檔
                                </th>
                                <th class="text-center">
                                    戶政資料匯入
                                </th>
                                <th class="text-center">
                                    匯入資料比對
                                </th>
                                <th class="text-center">
                                    發放作業
                                </th>
                            </tr>
                            </thead>
                            <tbody class="text-center">
                            <#list importComparisonList as item>
                                <tr>
                                    <td>${(item.type)!}</td>
                                    <td>${item.step1}</td>
                                    <td>${item.step2}</td>
                                    <td>${item.step3}</td>
                                    <td>${item.step4}</td>
                                    <td>${item.step5}</td>
                                    <td>${item.step6}</td>
                                    <td>${item.step7}</td>
                                </tr>
                            </#list>
                            </tbody>
                        </table>
                    </div>
                </div>
            </section>
            <#if role != "VILLAGE_CLERK" >
                <section class="container">
                    <div class="page-main">
                        <div class="row mb-3 billboard-content">
                            <div class="col-12 col-sm-4">
                                <a class="btn btn-outline-primary btn-lg shadow"
                                    style="width: 100%;"
                                    href="<@spring.url "/admin/new-case-review" />" role="button">
                                    <ul class="list-unstyled">
                                        <li class="small">${reviewCount!"0"}</li>
                                        <li class="title">案件初審</li>
                                    </ul>
                                </a>
                            </div>
                            <div class="col-12 col-sm-4">
                                <a class="btn btn-outline-primary btn-lg shadow"
                                    style="width: 100%;"
                                    href="<@spring.url "/admin/new-case-review-final" />" role="button">
                                    <ul class="list-unstyled">
                                        <li class="small">${reviewFinalCount!"0"}</li>
                                        <li class="title">案件複審</li>
                                    </ul>
                                </a>
                            </div>
                            <#if role == "admin" >
                                <div class="col-12 col-sm-4">
                                    <a class="btn btn-outline-primary btn-lg shadow"
                                        style="width: 100%;"
                                        href="<@spring.url "/admin/new-case/daleteAll" />" role="button">
                                        <ul class="list-unstyled">
                                            <li class="small"></li>
                                            <li class="title">刪除</li>
                                        </ul>
                                    </a>
                                </div>
                            </#if>
                        </div>
                    </div>
                </section>
            </#if>
        </main>
        <#include "*/include/footer.ftl" />
    </div>
</div>

<#if (announcementList?? && announcementList?size > 0 ) >
    <#list announcementList as item>
        <div class="modal fade" id='viewModal${(item.id)!""}' tabindex="0">
            <div class="modal-dialog modal-lg modal-dialog-centered modal-dialog-scrollable">
                <div class="modal-content">
                    <div class="modal-header">
                        <div class="h5 modal-title">
                            ${(item.title)!""}
                        </div>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"
                                aria-label="關閉儲存確認互動視窗"></button>
                    </div>
                    <div class="modal-body">
                        <table class="table table-striped table-hover mb-0" cellspacing="0">
                            <tbody class="text-center">
                            <tr>
                                <th class="table-dark" style="width: 18%;">發布日期</th>
                                <td class="text-start">${(item.date)!""}</td>
                            </tr>
                            <tr>
                                <th class="table-dark">內容</th>
                                <td class="text-start" colspan="3">
                                    ${(item.contentHtml?no_esc)!""}
                                </td>
                            </tr>
                            <tr>
                                <th class="table-dark">附件</th>
                                <td class="text-start" colspan="3">
                                    <ul class="mb-0">
                                        <li><a download
                                               href="<@spring.url "/admin/attach/${(item.file.id)!}" />">${(item.file.name)!""}
                                                <i class="fa-solid fa-download fa-fw ms-1 text-success"></i></a></li>
                                    </ul>
                                </td>
                            </tr>
                            </tbody>
                        </table>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal"><i
                                    class="fa-solid fa-xmark fa-fw me-1"></i>關閉
                        </button>
                    </div>
                </div>
            </div>
        </div>
    </#list>
</#if>
</body>
</html>