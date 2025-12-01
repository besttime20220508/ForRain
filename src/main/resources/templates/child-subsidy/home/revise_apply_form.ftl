<html lang="zh-Hant-TW">

<head>
    <title>
        ${pageTitle! '申辦填寫（修改）｜育兒津貼加碼補助平台-新竹市政府'}
    </title>
    <#include "*/include/meta.ftl" />
</head>

<body>
    <header class="header" id="header">
        <#include "*/page/header.ftl">
    </header>
    <main class="main">
        <a href="#C" id="AC" name="C" accesskey="C"
            title="主要內容區塊" class="visually-hidden-focusable">:::</a>
        <section class="container">
            <header class="page-header">
                <ol class="breadcrumb">
                    <li class="breadcrumb-item">
                        <a href="<@spring.url "/home" />">
                            <i class="fa-regular fa-house-chimney"></i>
                            <span class="visually-hidden">首頁</span>
                        </a>
                    </li>
                    <li class="breadcrumb-item active">目前頁面：</li>
                </ol>
                <!-- 進度條 -->
                <div class="progressBar">
                    <ul class="nav step step-arrow">
                        <li class="nav-item active">
                            <div class="nav-link"><span>1</span></div>
                            <p class="d-none d-lg-inline-block">閱讀條款</p>
                        </li>
                        <li class="nav-item active">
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
                <h2 class="text-center text-darkTheme d-lg-none">申請人資料</h2>
            </header>
            <!-- 表單內容 -->
            <form>
                <article class="row">
                    <div class="text-center mb-3 text-red">*為必填</div>
                    <!-- 卡片 申請人資料 -->
                    <div class="card col-12 col-xl-10 mx-auto p-0">
                        <div class="card-header bg-paleTheme">
                            <h4>
                                <i class="fa-duotone fa-user text-primary me-2"></i>
                                申請人
                            </h4>
                            <div class="d-flex align-items-center">
                                <label class="col-form-label required me-3">身分證號：</label>
                                <input type="text" class="form-control" style="max-width: 200px;"
                                    placeholder="請輸入身分證號" disabled>
                            </div>
                        </div>
                        <div class="card-body row g-3 p-3">
                            <!-- 姓名 -->
                            <div class="col-sm-6">
                                <label class="form-label required" for="agent1-name">姓名</label>
                                <input type="text" class="form-control" id="agent1-name" placeholder="請輸入姓名">
                            </div>
                            <!-- 生日 -->
                            <div class="col-sm-6">
                                <label class="form-label required" for="agent1-Birthday">生日</label>
                                <div class="input-group">
                                    <div class="input-group-text">
                                        <input class="form-check-input mt-0 me-2"
                                            type="checkbox" id="agent1-Birthday" checked>
                                        民國年
                                    </div>
                                    <input type="text" class="form-control datepickerTW"
                                        id="agent1-BirthdayDate" placeholder="YYY-MM-DD">
                                </div>
                            </div>
                            <!-- 稱謂 -->
                            <div class="col-sm-12">
                                <label class="form-label required" for="agent1-relation">稱謂</label>
                                <select class="form-select" id="agent1-relation">
                                    <option value="請選擇" selected>請選擇</option>
                                    <option>父親</option>
                                    <option>母親</option>
                                    <option>監護人</option>
                                </select>
                            </div>
                            <!-- 戶籍地址 -->
                            <div class="col-12">
                                <label class="form-label required">戶籍地址</label>
                                <div class="row g-2 mb-2">
                                    <div class="col-auto" style="width: 100px;">
                                        <input type="text" class="form-control bg-warning bg-opacity-25"
                                            placeholder="0000" disabled>
                                    </div>
                                    <div class="col-auto">
                                        <select class="form-select bg-warning bg-opacity-25">
                                            <option selected>新竹市</option>
                                        </select>
                                    </div>
                                    <div class="col-auto">
                                        <select class="form-select">
                                            <option selected>鄉鎮市區</option>
                                        </select>
                                    </div>
                                    <div class="col-auto">
                                        <select class="form-select">
                                            <option selected>村里</option>
                                        </select>
                                    </div>
                                    <div class="col-auto" style="width: 100px;">
                                        <div class="input-group">
                                            <input type="text" class="form-control" placeholder="鄰">
                                            <span class="input-group-text">鄰</span>
                                        </div>
                                    </div>
                                </div>
                                <div class="row g-2">
                                    <div class="col-12">
                                        <input type="text" class="form-control" placeholder="請輸入">
                                    </div>
                                </div>
                            </div>
                            <!-- 通訊地址 -->
                            <div class="col-12">
                                <label class="form-label required">通訊地址</label>
                                <div class="form-check mb-2 bg-warning bg-opacity-25 p-2">
                                    <input class="form-check-input" id="sameAsRegistered" type="checkbox">
                                    <label class="form-check-label fw-bold" for="sameAsRegistered">
                                        同戶籍地址
                                    </label>
                                </div>
                                <div class="row g-2 mb-2">
                                    <div class="col-auto" style="width: 100px;">
                                        <input type="text" class="form-control" placeholder="0000" disabled>
                                    </div>
                                    <div class="col-auto">
                                        <select class="form-select">
                                            <option selected>縣市</option>
                                        </select>
                                    </div>
                                    <div class="col-auto">
                                        <select class="form-select">
                                            <option selected>鄉鎮市區</option>
                                        </select>
                                    </div>
                                    <div class="col-auto">
                                        <select class="form-select">
                                            <option selected>村里</option>
                                        </select>
                                    </div>
                                    <div class="col-auto" style="width: 100px;">
                                        <div class="input-group">
                                            <input type="text" class="form-control" placeholder="鄰">
                                            <span class="input-group-text">鄰</span>
                                        </div>
                                    </div>
                                </div>
                                <div class="row g-2">
                                    <div class="col-12">
                                        <input type="text" class="form-control" placeholder="請輸入">
                                    </div>
                                </div>
                            </div>
                            <!-- 電話 -->
                            <div class="col-md-6">
                                <label class="form-label required">聯絡電話</label>
                                <div class="input-group">
                                    <input type="text" class="form-control" id="agent1-telephone"
                                        placeholder="請輸入電話">
                                    <span class="input-group-text">
                                        <input class="form-check-input mt-0 me-2"
                                            type="checkbox" id="agent1-notelephone">
                                        無任何電話
                                    </span>
                                </div>
                            </div>
                            <!-- 手機 -->
                            <div class="col-md-6">
                                <label class="form-label required" for="agent1-mobilePhone">手機</label>
                                <input type="text" class="form-control"
                                    id="agent1-mobilePhone" placeholder="請輸入手機">
                            </div>
                        </div>
                    </div>
                    <!-- 領款資料 -->
                    <div class="card col-12 col-xl-10 mx-auto p-0 mt-4">
                        <div class="card-header bg-paleTheme">
                            <h4>
                                <i class="fa-duotone fa-money-check-dollar-pen text-primary me-2"></i>
                                領款資料
                            </h4>
                        </div>
                        <div class="card-body row g-3 p-3">
                            <div class="col-sm-6">
                                <label class="form-label required">領款帳號</label>
                                <input type="text" class="form-control" id="bank-no"
                                    placeholder="局號局號">
                            </div>
                            <div class="col-sm-6">
                                <label class="form-label required">領款人身分證號</label>
                                <input type="text"
                                    class="form-control bg-warning bg-opacity-25"
                                    id="payee-id" placeholder="請輸入身分證號">
                            </div>
                            <div class="col-sm-12">
                                <label class="form-label required">領款人姓名</label>
                                <input type="text"
                                    class="form-control bg-warning bg-opacity-25"
                                    id="payee-name" placeholder="請輸入姓名">
                            </div>
                        </div>
                    </div>
                </article>
                <!-- 上一步 / 下一步 -->
                <footer class="page-footer">
                    <div class="row gy-2">
                        <div class="col-12 col-sm">
                            <a href="<@spring.url '/apply_step01'/>"
                                class="btn btn-light btn-lg w-100">
                                <i class="fa-duotone fa-arrow-left-long me-1"></i>
                                上一步
                            </a>
                        </div>
                        <div class="col-12 col-sm">
                            <a href="<@spring.url '/apply_step03'/>"
                                class="btn btn-paleYellow btn-lg w-100">
                                下一步<i class="fa-duotone fa-arrow-right-long ms-1"></i>
                            </a>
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