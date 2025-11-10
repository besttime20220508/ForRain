<#ftl output_format="HTML" />
<footer class="footer" id="footer">
    <div class="container-fluid small">
        <ul class="list-inline mb-0">
            <li class="list-inline-item">
                Copyright
                <i class="far fa-copyright mx-1"></i>2024
                <a class="mx-1" href="https://www.typd.gov.tw/" title="新竹市政府社會局(另開新視窗)" target="_blank">新竹市政府社會局</a>.
                All rights reserved.
            </li>
        </ul>
        <ul class="list-inline mb-0">
            <li class="list-inline-item">
                <i class="fa-solid fa-window-restore fa-fw me-1"></i>版本更新時間：
                <span class="text-red">20241218 14:31</span>
            </li>
        </ul>
    </div>
</footer>
<#include "*/include/to-top.ftl" />

<!-- select 模糊查詢 -->
<script src="<@spring.url "/js/choices.min.js" />"></script>
<!-- fontawesome -->
<script src="<@spring.url "/libs/fontawesome/js/all.js" />"></script>
<!-- theme -->
<script src="<@spring.url "/js/all.js" />"></script>
<#if exceptionMsg?? >
    <script>
        $(function () {
            com.tist.util.AlertDialog.confirm('提示訊息', '${exceptionMsg}');
        })
    </script>
</#if>