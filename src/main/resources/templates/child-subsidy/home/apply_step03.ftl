<#ftl output_format="HTML" encoding="UTF-8">
  <!DOCTYPE html>
  <html lang="zh-Hant-TW">

  <head>
    <title>幼兒資料｜育兒津貼加碼補助平台-新竹市政府</title>
    <#include "*/include/meta.ftl" />
    <script>
        document.addEventListener('DOMContentLoaded', () => {
            const addressMappings = [
                {
                    checkbox: 'residentialAddCheck',
                    fromCity: 'registrationCity.id',
                    toCity: 'contactCity.id',
                    fromTown: 'registrationTown.id',
                    toTown: 'contactTown.id',
                    fromVillage: 'registrationVillage.id',
                    toVillage: 'contactVillage.id',
                    fromLin: 'registrationLin',
                    toLin: 'contactLin',
                    fromAddress: 'registrationAddress',
                    toAddress: 'contactAddress'
                },
            ];

            addressMappings.forEach(map => {
                const cb = document.getElementById(map.checkbox);
                if (!cb) return;

                cb.addEventListener('change', () => {
                    const checked = cb.checked;

                    // 全欄位處理
                    Object.keys(map).forEach(key => {
                        if (!key.startsWith("from")) return;

                        const fromName = map[key]; // registrationCity2.id
                        const toNameKey = key.replace("from", "to"); // toCity

                        const toName = map[toNameKey]; // contactity2.id
                        if (!toName) return;

                        const fromEl = document.querySelector('[name="' + fromName + '"]');
                        const toEl   = document.querySelector('[name="' + toName + '"]');

                        if (!fromEl || !toEl) return;

                        if (checked) {
                            // 複製值
                            toEl.value = fromEl.value;

                            // 觸發 change（支援 JS + jQuery）
                            toEl.dispatchEvent(new Event('change', { bubbles: true }));
                            if (window.jQuery) $(toEl).trigger('change');

                        } else {
                            // 解除鎖定
                            toEl.readOnly = false;
                            toEl.disabled = false;
                        }
                    });
                });
            });

            const birthdayInput = $("input[name='birthday']");
            birthdayInput.datepickerTW({
              changeYear: true,
              changeMonth: true,
              dateFormat: 'yy/mm/dd',
              showSecond: true,
              showButtonPanel: true,
              defaultDate: birthdayInput.val(),
              beforeShow: function (input, inst) {
                let $input = $(input);
                let offset = $input.offset();
                let inputHeight = $input.outerHeight();
                let dpHeight = inst.dpDiv.outerHeight();
                let windowHeight = $(window).height();
                let scrollTop = $(window).scrollTop();
                let topHeight = $('header').outerHeight() || 0; // 頁首高度
                setTimeout(function () {
                  let topPosition, adjusted = false;
                  // 預設顯示在下方
                  topPosition = offset.top + inputHeight;
                  // 如果下方空間不足，嘗試顯示在上方
                  if (topPosition + dpHeight > windowHeight + scrollTop) {
                    let potentialTopPosition = offset.top - dpHeight;
                    if (potentialTopPosition >= scrollTop + topHeight) {
                      topPosition = potentialTopPosition;
                      adjusted = true;
                    }
                  }
                  if (!adjusted) {
                    topPosition = offset.top + inputHeight + 2; // 留 2px 間距
                  }
                  inst.dpDiv.css({
                    top: topPosition + 'px',
                    left: offset.left + 'px',
                    zIndex: 1050 // 確保顯示在最前
                  });
                }, 0);
              },
              yearRange: '1:150',
              onSelect: function (dateText, inst) {
                  console.log(dateText);
                  // const birthDate = convertTWStringPlus1911ToDate(dateText);

                  const [year, month, day] = dateText.split("/").map(Number);
                  const birthDate =  new Date(year, month - 1, day);

                  const today = new Date();
                  let age = today.getFullYear() - birthDate.getFullYear();

                  const mdToday = (today.getMonth() + 1) * 100 + today.getDate();
                  const mdBirth = (birthDate.getMonth() + 1) * 100 + birthDate.getDate();

                  if (mdToday < mdBirth) {
                      age--;
                  }

                  $('#age').val(age);
                }
            });
        });
    </script>
  </head>

  <body>
    <header class="header" id="header">
      <#include "*/page/header.ftl">
    </header>
    <main class="main">
      <a href="#C" id="AC" accesskey="C" class="visually-hidden-focusable">:::</a>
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
              <li class="nav-item active">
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
          <h2 class="text-center text-darkTheme d-lg-none">幼兒資料</h2>
        </header>
        <!-- 表單開始 -->
        <#assign action="/home/apply_step04" />
        <form id="form1" action="<@spring.url action />" method="post" class="tist-validate" enctype="multipart/form-data">
          <input type="hidden" name="${(_csrf.parameterName)!}" value="${(_csrf.token)!}"/>
          <article class="row">
            <div class="alert card border border-theme bg-white col-12 col-xl-10 mx-auto p-0">
              <div class="card-header bg-paleTheme">
                <h4><i class="fa-duotone fa-user-hair-long text-primary me-2"></i>受補助兒童</h4>
                <button type="button" class="btn-close mt-1" data-bs-dismiss="alert"></button>
              </div>
              <div class="card-bady row g-3 p-3">
                <!-- 姓名 -->
                <div class="col-md-6">
                  <label class="form-label required" for="child1-name">姓名</label>
                  <@tist.text path="newCase.name" attributes='required' />
                </div>
                <!-- 身分證號 -->
                <div class="col-md-6">
                  <label for="child1-IDnumber" class="form-label required">身分證號</label>
                  <div class="input-group">
                    <@tist.text path="newCase.idNumber" attributes='required' addClass='valid-tw-id' />
                  </div>
                  <label class="form-label text-danger">${(message)!}</label>
                </div>
                <!-- 性別 -->
                <div class="col-md-6">
                  <label class="form-label required">性別</label>
                  <@tist.switchBox path="newCase.gender" options=gender attributes='required' />
                </div>
                <!-- 生日 -->
                <div class="col-sm-8 col-lg-4">
                  <label class="form-label required">生日</label>
                  <div class="input-group">
                    <div class="input-group-text">
                      民國年
                    </div>
                    <@tist.dateText path="newCase.birthday" attributes='required' />
                  </div>
                </div>
                <!-- 足齡 -->
                <div class="col-sm-4 col-lg-2">
                  <label class="form-label">足齡</label>
                  <div class="input-group">
                    <input type="text" class="form-control"
                      value="0" id="age" disabled>
                    <span class="input-group-text">歲</span>
                  </div>
                </div>
                <div class="col-12">
                  <label for="child2-household-county" class="form-label required">戶籍地址</label>
                  <@tist.frontAddress
                      onlyHsinchuCity=true
                      cityPath="newCase.registrationCity.id"
                      townPath="newCase.registrationTown.id"
                      villagePath="newCase.registrationVillage.id"
                      linPath="newCase.registrationLin"
                      addressPath="newCase.registrationAddress"
                      attributes='required' />
                </div>
                <div class="col-12">
                  <label for="child2-connection-county" class="form-label required">聯絡地址</label>
                  <div class="row g-1">
                    <div class="form-check form-check-inline">
                      <input id="residentialAddCheck" class="form-check-input" type="checkbox" id="child2-connection-Checkbox1" value="option1">
                      <label class="form-check-label" for="child2-connection-Checkbox1">同戶籍地址</label>
                    </div>
                  </div>
                  <@tist.frontAddress
                      onlyHsinchuCity=true
                      cityPath="newCase.contactCity.id"
                      townPath="newCase.contactTown.id"
                      villagePath="newCase.contactVillage.id"
                      linPath="newCase.contactLin"
                      addressPath="newCase.contactAddress"
                      attributes='required' />
                </div>
              </div>
            </div>
          </article>
          <footer class="page-footer">
            <div class="row gy-2">
                <div class="col-12 col-sm">
                    <a href="<@spring.url "/home/apply_step02" />"
                        class="btn btn-light btn-lg w-100">
                        <i class="fa-duotone fa-arrow-left-long me-1"></i>
                        上一步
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
    <a class="scroll-to-top btn" href="#top">
      <i class="fa-solid fa-angle-up fa-fw"></i>
    </a>
  </body>

  </html>