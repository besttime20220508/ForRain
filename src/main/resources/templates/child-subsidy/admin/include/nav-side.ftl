<#ftl output_format="HTML" />
<aside id="layoutSidenav_nav">
    <div class="accordion accordion-flush" id="accordionFlushExample">
        <#list navMenus as navMenu>
            <#if !navMenu.invisible>
                <div class="accordion-item">
                    <#if !navMenu.children?has_content>
                        <a class="generally-button" type="button" href="<@spring.url "${(navMenu.url)!}" />">
                            <i class="fa-solid fa-${(navMenu.icon)!} fa-fw fa-lg me-2"></i>${(navMenu.label)!}
                        </a>
                    <#else>
                        <#if navMenu.selected >
                            <#assign headerSelected = "show" />
                            <#assign bodySelected = "show" />
                        <#else>
                            <#assign headerSelected = "collapsed" />
                            <#assign bodySelected = "collapse" />
                        </#if>
                        <div class="accordion-header">
                            <button class="accordion-button ${headerSelected}" type="button" data-bs-toggle="collapse"
                                    data-bs-target="#flush-collapse${navMenu_index}">
                                <i class="fa-solid fa-${(navMenu.icon)!} fa-fw fa-lg me-2"></i>${(navMenu.label)!}
                            </button>
                        </div>
                        <div id="flush-collapse${navMenu_index}" class="accordion-collapse ${bodySelected}"
                             data-bs-parent="#accordionFlushExample">
                            <div class="accordion-body">
                                <#list navMenu.children as item>
                                    <#if !item.invisible>
                                        <a class="nav-link"
                                           href="<#if (item.url)??><@spring.url "${(item.url)!}" /><#else>#</#if>">${(item.label)!}</a>
                                    </#if>
                                </#list>
                            </div>
                        </div>
                    </#if>
                </div>
            </#if>
        </#list>
    </div>
</aside>
