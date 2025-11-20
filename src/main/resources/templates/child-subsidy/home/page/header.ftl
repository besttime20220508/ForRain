<nav class="navbar navbar-expand-xl navbar-light" aria-label="網站主選單">
  <div class="container-fluid">
    <a href="#C" class="visually-hidden-focusable" title="跳到主要內容區塊">跳至主要內容</a>
    <a class="navbar-brand" href="/home/" id="top">
      <h1>
        <img src="/img/logo.svg" class="img-fluid" alt="育兒津貼加碼補助平台">
        <span class="visually-hidden">育兒津貼加碼補助平台</span>
      </h1>
    </a>
    <button class="navbar-toggler" type="button"
      data-bs-toggle="collapse" data-bs-target="#navbarNav" aria-expanded="false"
      aria-label="手機導覽主選單按鈕">
      <i class="fa-regular fa-bars fa-fw"></i>
      <span class="visually-hidden">主選單</span>
    </button>
    <div class="collapse navbar-collapse" id="navbarNav">
      <ul class="navbar-nav ms-auto">
        <li class="nav-item">
          <a href="#U" id="AU" name="U" accesskey="U" title="右上方功能區塊" class="visually-hidden-focusable">:::</a>
        </li>
        <li class="nav-item"><a class="nav-link" href="/home/sitemap">網站導覽</a></li>
        <li class="nav-item"><a class="nav-link" href="/home/faq">問答集</a></li>
        <li class="nav-item"><a class="nav-link" href="/home/link">相關連結</a></li>
        <li class="nav-item">
          <a class="nav-link" href="/home/docs/XXX.pdf" download target="_blank" title="[另開新視窗下載檔案]">操作手冊</a>
        </li>
      </ul>
    </div>
  </div>
</nav>

<script>
  var navbar = document.getElementById('navbarNav');
  var mobileBtn = document.getElementById('AC');
  if (mobileBtn) {
    mobileBtn.addEventListener('focus', function () {
      if (navbar.classList.contains('show')) {
        navbar.classList.remove('show');
      }
    });
  }
</script>
