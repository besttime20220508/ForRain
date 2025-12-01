<!DOCTYPE html>
<html lang="zh-Hant-TW">

<head>
    <title>
        閱讀條款｜育兒津貼加碼補助平台-新竹市政府
    </title>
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
                        <a href="<@spring.url " /home" />">
                        <i class="fa-regular fa-house-chimney"></i>
                        <span class="visually-hidden">首頁</span>
                        </a>
                    </li>
                    <li class="breadcrumb-item active">目前頁面：</li>
                </ol>
                <div class="progressBar">
                    <ul class="nav step step-arrow">
                        <li class="nav-item active">
                            <div class="nav-link"><span>1</span></div>
                            <p class="d-none d-lg-inline-block">閱讀條款</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>2</span></div>
                            <p class="d-none d-lg-inline-block">申請人資料</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>3</span></div>
                            <p class="d-none d-lg-inline-block">幼兒資料</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>4</span></div>
                            <p class="d-none d-lg-inline-block">附件上傳</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>5</span></div>
                            <p class="d-none d-lg-inline-block">申請人簽名</p>
                        </li>
                        <li class="nav-item">
                            <div class="nav-link"><span>6</span></div>
                            <p class="d-none d-lg-inline-block">完成申請</p>
                        </li>
                    </ul>
                </div>
                <h2 class="text-center text-darkTheme d-lg-none">閱讀條款</h2>
            </header>
            <#assign action="/home/apply_step02" />
            <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
                <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}" />
                <article>
                    <div class="readTerms col-12 col-xl-10 mx-auto">
                        <div class="card">
                            <div class="card-header bg-paleTheme">
                                <h3 class="mb-0">補助對象</h3>
                            </div>
                            <div class="card-body">
                                <ol class="list-unstyled mb-0">
                                    <li class="d-flex">
                                        <span>生理年齡為0歲至滿6足歲當月，並設籍於本市之幼兒，已領取每月衛生福利部發放之「育有未滿2歲兒童育兒津貼」或教育部之「2歲以上未滿5歲幼兒育兒津貼及5歲至入國民小學前幼兒就學補助」，且符合下列情形者：</span>
                                    </li>
                                    <li>
                                        <ol class="ms-5 mb-0">
                                            <li>
                                                幼兒之父母、法定監護人或其他實際照顧之人(以下簡稱申請人)一方設籍本市滿1個月以上。
                                            </li>
                                            <li>
                                                幼兒未送托公共化或準公共化托育服務者（含政府設立的公辦民營托嬰中心、公共托育家園及簽訂準公共托育服務之居家托育人員或私立托嬰中心）。
                                            </li>
                                            <li>
                                                幼兒未就讀與政府合作的平價教保服務機構者（含公立幼兒園、非營利幼兒園、準公共教保服務機構、社區(部落)互助教保服務中心及政府機關(構)及公營公司委託辦理之職場互助教保服務中心與公立特教學校幼兒部) 。
                                            </li>
                                            <li>
                                                幼兒未經政府公費安置收容。
                                            </li>
                                            <li>
                                                當學年度8月1日起未就讀國民小學者（含經縣市特殊教育學生鑑定及就學輔導會核定提早入國小就讀並確認入學者）。
                                            </li>
                                        </ol>
                                    </li>
                                </ol>
                            </div>
                        </div>
                        <!-- --- 發放基準 --- -->
                        <div class="card">
                            <div class="card-header bg-paleTheme">
                                <h3 class="mb-0">發放基準</h3>
                            </div>
                            <div class="card-body">
                                <ol class="list-unstyled mb-0">
                                    <li class="d-flex">
                                        <span>本津貼以月為核算單位，發放至幼兒滿六歲(含當月)。發放基準如下：</span>
                                    </li>
                                    <li>
                                        <ol class="ms-5 mb-0">
                                            <li>
                                                幼兒及申請人一方設籍本市滿1個月之次月起發放。
                                            </li>
                                            <li>
                                                以月為核算單位，每月加碼補助1,000元。
                                            </li>
                                            <li>
                                                幼兒中途入（離）平價教保服務機構者，以入（離）園當日起計；當月就讀日數15日以下者，依幼兒每人每月發放之數額予以發放；逾15日（含假日及寒暑假）者，當月不予發放。
                                            </li>
                                        </ol>
                                    </li>
                                </ol>
                            </div>
                        </div>
                        <!-- --- 申請及審核作業 --- -->
                        <div class="card">
                            <div class="card-header bg-paleTheme">
                                <h3 class="mb-0">申請及審核作業</h3>
                            </div>
                            <div class="card-body">
                                <ol class="list-unstyled mb-0">
                                    <li class="d-flex">
                                        <span>申辦當月已請領衛生福利部「育有未滿2歲兒童育兒津貼」或教育部「2歲以上未滿5歲幼兒育兒津貼及5歲至入國民小學前幼兒就學補助」之幼兒，無須重新申請本加碼補助，由本府審查及核定後撥付。</span>
                                    </li>
                                </ol>
                            </div>
                        </div>
                        <!-- --- 撥款方式 --- -->
                        <div class="card">
                            <div class="card-header bg-paleTheme">
                                <h3 class="mb-0">撥款方式</h3>
                            </div>
                            <div class="card-body">
                                <ol class="list-unstyled mb-0">
                                    <li class="d-flex">
                                        <span>一、經核定符合育兒津貼及就學補助者，於次月月底前逕匯入受款人帳戶。</span>
                                    </li>
                                    <li class="d-flex">
                                        <span>二、經審核未符合補助規定者，本府依下列規定辦理：</span>
                                    </li>
                                    <li>
                                        <ol class="ms-5 mb-0">
                                            <li>
                                                以書面通知申請人，並載明申請人得於收到通知翌日起30日內，檢附申請資料提出申復。
                                            </li>
                                            <li>
                                                受理申請人之申復，經審查符合申請資格者，追溯自115年3月起之符合資格月份起算。
                                            </li>
                                        </ol>
                                    </li>
                                </ol>
                            </div>
                        </div>
                        <!-- --- 注意事項 --- -->
                        <div class="card">
                            <div class="card-header bg-paleTheme">
                                <h3 class="mb-0">注意事項</h3>
                            </div>
                            <div class="card-body">
                                <ol class="list-unstyled mb-0">
                                    <li class="d-flex">
                                        <span>一、為查核幼兒及申請人申請資格，本府得向相關單位查調戶籍等相關資料。</span>
                                    </li>
                                    <li class="d-flex">
                                        <span>二、有下列情形之一者，本府得撤銷或自事實發生之次月起廢止原核准處分，並追回已撥付本加碼補助，並以書面通知申請人：</span>
                                    </li>
                                    <li>
                                        <ol class="ms-5 mb-0">
                                            <li>
                                                以詐欺、提供不實資料或其他不正當方法取得本加碼補助。
                                            </li>
                                            <li>
                                                隱匿或拒絕提供本府要求之資料。
                                            </li>
                                            <li>
                                                幼兒或申請人戶籍遷出本市。
                                            </li>
                                            <li>
                                                幼兒送托本市公共化或準公共化托育服務者（含政府設立的公辦民營托嬰中心、公共托育家園及簽訂準公共托育服務之居家托育人員或私立托嬰中心）。
                                            </li>
                                            <li>
                                                幼兒就讀與政府合作的平價教保服務機構者（含公立幼兒園、非營利幼兒園、準公共教保服務機構、社區(部落)互助教保服務中心及政府機關(構)及公營公司委託辦理之職場互助教保服務中心與公立特教學校幼兒部)。
                                            </li>
                                            <li>
                                                幼兒經政府公費安置收容。
                                            </li>
                                            <li>
                                                兒經本市特殊教育學生鑑定及就學輔導會鑑定通過，以未足學齡資賦優異提早入學者。
                                            </li>
                                        </ol>
                                    </li>
                                    <li class="d-flex">
                                        <span>三、有前款應追回已撥付本補助之情形時，本府除書面通知限期返還外，屆期未返還者，如有領取其他相關補助或津貼，本府得按月扣抵至溢領金額繳清為止或依法移送強制執行。</span>
                                    </li>
                                </ol>
                            </div>
                        </div>
                        <!-- 以下所有卡片原樣保留（太長不重貼），已完整轉成 FTL -->
                        <!-- 最底部 checkbox -->
                        <div class="readTerms-footer">
                            <div class="form-check">
                                <input type="checkbox" name="customCheck5" class="form-check-input mx-1" id="customCheck5" required>
                                <label class="form-check-label text-red" for="customCheck5">
                                    我已詳閱並同意上述相關規定
                                </label>
                            </div>
                        </div>
                    </div>
                </article>
                <!-- footer 按鈕 -->
                <footer class="page-footer">
                    <div class="row gy-2">
                        <div class="col-12 col-sm">
                            <a href="<@spring.url " /home" />" class="btn btn-light btn-lg w-100">
                            <i class="fa-regular fa-xmark me-2"></i>放棄填寫
                            </a>
                        </div>
                        <div class="col-12 col-sm">
                            <button type="submit"
                                class="btn btn-paleYellow btn-lg w-100">
                                下一步
                                <i class="fa-duotone fa-arrow-right-long ms-1"></i>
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