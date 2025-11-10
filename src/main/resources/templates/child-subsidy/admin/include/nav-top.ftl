<#ftl output_format="HTML" />
<header class="header" id="header">
    <nav class="navbar navbar-expand">
        <div class="w-100">
            <a class="btn-menu" data-bs-toggle="offcanvas" data-bs-target="#offcanvasScrolling"
               aria-label="手機導覽主選單按鈕">
                <i class="fa-solid fa-bars"></i>
            </a>
            <a class="navbar-brand" href="<@spring.url '/admin/index' />" title="回首頁">
                <h1>
                    <img src="<@spring.url '/images/logo.svg' />" class="logo img-fluid" alt=""/>
                    <span class="d-none d-sm-block">${adminConfig.systemName!}</span>
                </h1>
            </a>
            <ul class="navbar-nav">
                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle position-relative" href="#" id="navbarDropdownMenuLink"
                       role="button" data-bs-toggle="dropdown" aria-expanded="false">
                        <i class="fa-solid fa-circle-user fa-fw me-1 mt-1"></i>
                        <span class="d-none d-lg-block">${(currentUser.name)!}</span>
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="navbarDropdownMenuLink">
                        <li class="dropdown-header">
                            <div class="row g-0">
                                <div class="col-5">使用單位</div>
                                <div class="col-7">${(currentUser.department.name)!}</div>
                                <div class="col-5">使用者</div>
                                <div class="col-7">${(currentUser.name)!}</div>
                                <div class="col-5">登入時間</div>
                                <div class="col-7">${(currentUser.lastLoginTime)!}</div>
                            </div>
                        </li>
                        <li>
                            <hr class="dropdown-divider">
                        </li>
                        <li>
                            <a class="dropdown-item" href="<@spring.url "/admin/profile" />">
                                <i class="fa-solid fa-key fa-fw text-eyeCatch me-1"></i>
                                基本資料
                            </a>
                        </li>
                        <li><a class="dropdown-item" href="#"><i class="fa-solid fa-book fa-fw me-1"></i>操作手冊</a>
                        </li>
                        <li><a class="dropdown-item" href="#"><i
                                class="fa-solid fa-circle-question fa-fw me-1"></i>常見問題</a>
                        </li>
                        <li><a class="dropdown-item" href="#"><i class="fa-solid fa-scroll fa-fw me-1"></i>公告欄</a>
                        </li>
                        <li><a class="dropdown-item" href="#"><i
                                class="fa-solid fa-screwdriver-wrench fa-fw me-1"></i>線上報修</a>
                        </li>
                        <li><a class="dropdown-item" href="#"><i
                                class="fa-solid fa-envelope fa-fw me-1"></i>Email報修</a>
                        </li>
                        <li><a class="dropdown-item" href="#"><i
                                class="fa-solid fa-lock-keyhole fa-fw me-1"></i>密碼變更</a>
                        </li>
                        <li>
                            <hr class="dropdown-divider">
                        </li>
                        <li>
                            <a class="dropdown-item" href="#" data-bs-toggle="modal"
                               data-bs-target="#LogoutModal">
                                登出<i class="fa-solid fa-right-from-bracket fa-fw text-eyeCatch ms-1"></i>
                            </a>
                        </li>
                    </ul>
                </li>
            </ul>
        </div>
    </nav>
    <!--登出確認 Modal -->
    <div class="modal fade" id="LogoutModal" tabindex="0">
        <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable">
            <div class="modal-content">
                <div class="modal-header">
                    <div class="h5 modal-title"></div>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"
                            aria-label="關閉登出確認互動視窗"></button>
                </div>
                <div class="modal-body">
                    <div class="w-100 d-flex justify-content-center align-items-center">
                        <div class="fa-3x">
                            <span class="fa-layers fa-fw">
                                <i class="fa-solid fa-play" style="color:#ffc107"
                                   data-fa-transform="rotate--90 grow-4"></i>
                                <span class="fa-solid fa-exclamation" data-fa-transform="shrink-8 down-1"
                                      style="font-weight:900">27</span>
                            </span>
                        </div>
                        <span class="fs-4">準備離開？</span>
                    </div>
                </div>
                <div class="modal-footer">
                    <form action="<@spring.url "/admin/logout" />" method="post">
                        <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
                        <button type="submit" class="btn btn-success" title="登出">
                            <i class="fa-solid fa-check fa-fw me-1"></i>確定
                        </button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</header>