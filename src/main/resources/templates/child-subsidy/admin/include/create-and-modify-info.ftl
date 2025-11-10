<#ftl output_format="HTML" />
<#if main.id??>
    <div class="row mb-3">
        <div class="d-flex justify-content-center">
            <label for="name" class="col-sm-2 col-form-label">
                建立時間
            </label>
            <div class="col-sm-4">
                <#if main.createTime??>
                    <label class="form-control-plaintext border-bottom text-center">
                        ${(main.createTime)?substring(0, 9)} ${(main.createTime)?substring(9)}
                    </label>
                </#if>
            </div>
            <label for="name" class="col-sm-2 col-form-label">
                更新時間
            </label>
            <div class="col-sm-4">
                <#if main.modifyTime??>
                    <label class="form-control-plaintext border-bottom text-center">
                        ${(main.modifyTime)?substring(0, 9)} ${(main.modifyTime)?substring(9)}
                    </label>
                </#if>
            </div>
        </div>
    </div>
    <div class="row mb-3">
        <div class="d-flex justify-content-center">
            <label for="name" class="col-sm-2 col-form-label">
                建立人員
            </label>
            <div class="col-sm-4">
                <#if main.createUserId??>
                    <label class="form-control-plaintext border-bottom text-center">
                        ${(main.createUserId)!}
                    </label>
                </#if>
            </div>
            <label for="name" class="col-sm-2 col-form-label">
                更新人員
            </label>
            <div class="col-sm-4">
                <#if main.modifyUserId??>
                    <label class="form-control-plaintext border-bottom text-center">
                        ${(main.modifyUserId)!}
                    </label>
                </#if>
            </div>
        </div>
    </div>
</#if>