<#ftl output_format="HTML" />
<#import "/spring.ftl" as spring />
<#assign seqId=0 />
<#--
 * breadCrumbs
 * 
 * 後台麵包屑
 * 
 * @param title 標題
 *
-->
<#macro breadCrumbs returnLink="">
    <section class="content-header">
        <#if returnLink != "" >
            <a href="<@spring.url returnLink />" class="btn btn-info">回列表</a>
        </#if>
        <@currentBreadCrumb items=navMenus />
        <ol class="breadcrumb">
            <li><a href="<@spring.url "/admin/index" />" title="回首頁"><i class="fa fa-home fa-fw"></i>首頁</a>
            </li>
            <#if (navMenus)??>
                <@renderbreadCrumb items=navMenus />
            </#if>
        </ol>
    </section>
</#macro>
<#macro renderbreadCrumb items>
    <#list items as item>
        <#if item.selected>
            <#if (item.children)?? && item.children?has_content>
                <#if (item.url)??>
                    <li><a href="<@spring.url item.url />">${(item.label)!}</a></li>
                <#else>
                    <li>${(item.label)!}</li>
                </#if>
                <@renderbreadCrumb items=item.children />
            <#else>
                <li class="active">${(item.label)!}</li>
            </#if>
            <#return />
        </#if>
    </#list>
</#macro>
<#macro currentBreadCrumb items>
    <#list items as item>
        <#if item.selected>
            <#if (item.children)?? && item.children?has_content>
                <@currentBreadCrumb items=item.children />
                <#return />
            <#else>
                <h2>${(item.label)!}</h2>
                <#return />
            </#if>
        </#if>
    </#list>
</#macro>
<#--
 * currentMenuName
 * 
 * 目前選單名稱
 * 
 *
-->
<#macro currentMenuName >
    <#if (navMenus)??>
        <@renderLastSelectedItem items=navMenus />
    </#if>
</#macro>

<#macro renderLastSelectedItem items>
    <#list items as item>
        <#if item.selected>
            <#if (item.children)?? && item.children?has_content>
                <@renderLastSelectedItem items=item.children />
            <#else>
                ${(item.label)!}
            </#if>
        </#if>
    </#list>
</#macro>

<#--
 * returnButton
 * 
 * 回上頁
 *
 * @param href 連結
 * @param title i18n標題的key
-->
<#macro returnButton href="">
    <a href="<@spring.url href />" class="btn btn-raised btn-info no-margin"
       title="<@spring.message "admin.button.return" />">
       <i class="fa-solid fa-arrow-left fa-fw me-1"></i>回上頁
    </a>
</#macro>

<#--
 * text
 *
 * 後台 form text input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro text path attributes="" class="">
    <@spring.formInput path=path attributes=attributes+' class="form-control ${class}"' />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * textarea
 *
 * 後台 form textarea，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro textarea path attributes="" class="">
    <@spring.bind path/>
    <textarea id="${spring.status.expression?replace('[','')?replace(']','')}"
              name="${spring.status.expression}" ${attributes?no_esc} class="form-control ${class}">${spring.status.actualValue!""}</textarea>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * password
 *
 * 後台 form password input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro password path attributes="" class="">
    <@spring.formPasswordInput path=path attributes=attributes+' class="form-control ${class}"' />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * number
 *
 * 後台 form number input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro number path min="" max="" attributes="" class="">
    <#if min?has_content && max?has_content>
        <@spring.formInput path=path attributes=attributes + ' min="' + min +'" max="' + max + '" class="form-control ${class}"' fieldType="number" />
    <#elseif min?has_content>
        <@spring.formInput path=path attributes=attributes + ' min="' + min + '" class="form-control ${class}"' fieldType="number" />
    <#elseif max?has_content>
        <@spring.formInput path=path attributes=attributes + ' max="' + max + '" class="form-control ${class}"' fieldType="number" />
    <#else>
        <@spring.formInput path=path attributes=attributes + ' class="form-control ${class}"' fieldType="number" />
    </#if>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * singleSelect
 * 
 * 單選下拉選單
-->
<#macro singleSelect path options attributes="" class="" divClass="">
    <@spring.bind path=path />
    <#if options?size == 0 && spring.status.value?? >
        <#local options={spring.status.value:""} />
    </#if>
    <div class="selectBtn ${divClass}">
        <@spring.formSingleSelect path=path options=options attributes=attributes+' class="form-select ${class}" style="width:auto"'/>
    </div>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * checkboxs
 *
 * 後台 form checkboxs input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro checkboxs path options separator="" attributes="" colsm="10">
    <@spring.bind path/>
    <div class="col-sm-${colsm} d-flex flex-wrap pt-0 pt-sm-1" style="width: auto;">
        <#list options?keys as value>
            <#assign isSelected = spring.status.value?default("")?contains(value)>
            <#assign seqId++ />
            <div class="form-check form-check-inline">
                <input type="checkbox" name="${spring.status.expression}"
                       id="${spring.status.expression}_${seqId}" value="${value}"
                       <#if isSelected>checked="checked"</#if> class="form-check-input" ${attributes}/>
                <label for="${spring.status.expression}_${seqId}"
                       class="form-check-label">${options[value]}</label>
            </div>
            ${separator}
        </#list>
    </div>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * checkbox
 *
 * 後台 form checkboxs input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro checkbox path key value attributes="">
    <@spring.bind path/>
    <#assign isSelected = (spring.status.value?default("") == key)>
    <#assign seqId++ />
    <input type="checkbox" name="${spring.status.expression}" id="${spring.status.expression}_${seqId}"
           value="${key}" class="form-check-input" <#if isSelected>checked="checked"</#if> ${attributes}/>
    <label for="${spring.status.expression}_${seqId}" class="form-check-label">${value}</label>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * radioButtons
 *
 * 後台 form radio input，直接設定Bootstrap樣式與整合驗證錯誤訊息
-->
<#macro radioButtons path options separator="" attributes="" class="">
    <@spring.bind path/>
    <#list options?keys as value>
        <#assign seqId++ />
        <div class="form-check form-check-inline">
            <input type="radio" name="${spring.status.expression}"
                   id="${spring.status.expression}_${seqId}" value="${value}"
                   <#if (spring.status.value)?? && spring.status.value == value>checked="checked"</#if> ${attributes}
                   class="form-check-input ${class}"/>
            <label for="${spring.status.expression}_${seqId}"
                   class="form-check-label">${options[value]}</label>
       </div>
        ${separator}
    </#list>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#macro switchBox path options separator="" attributes="" iconClass="">
    <@spring.bind path/>
    <div class="btn-group" data-toggle="buttons">
        <#list options?keys as value>
            <label for="${spring.status.expression}_${seqId}"
                   class="btn btn-primary <#if (spring.status.value)?? && spring.status.value == value>active</#if>">
                <input type="radio" name="${spring.status.expression}"
                       id="${spring.status.expression}_${seqId}" value="${value}"
                       <#if (spring.status.value)?? && spring.status.value == value>checked="checked"</#if> ${attributes}/>
                <#if iconClass = "">${options[value]}<#else><i
                    class="${iconClass}">${options[value]}</i></#if>
            </label>
        </#list>
    </div>
</#macro>

<#--
 * singleFile
 *
 * 後台 單檔上傳
-->
<#macro singleFile path attributes="" read='' canDelete=true>
    <div class="fileupload fileupload-new" data-provides="fileupload">
        <@spring.bind path/>
        <#if (spring.status.value)??>
            <#assign attachId=spring.status.value />
            <@spring.bind path+".name"/>
            <#assign attachName=spring.status.value />
            <a href="<@spring.url "/admin/attach/${attachId}" />" class="btn btn-raised btn-success file-exist"
               target="_new">
                ${attachName}
            </a>
            <#if read = ''>
                <button type="button" class="close delete-file" style="display: none;"></button>
            </#if>
            <@spring.formHiddenInput path=path+".id" />
            <@spring.formHiddenInput path=path+".deleted" />
            <span class="fileupload-preview"></span>
            <span class="btn btn-raised btn-file btn-default btn-outline-gray" <#if read=''><#else>style="display: none;"</#if>>
                    <span class="fileupload-new"><@spring.message "admin.file-upload.new" /></span>
                    <span class="fileupload-exists"><@spring.message "admin.file-upload.exists" /></span>
                    <@spring.formInput path=path+".file" fieldType="file" attributes=attributes/>
            </span>
            <#if canDelete >
                <button type="button" class="fileupload-exists btn btn-raised btn-danger file-exist-delete"
                    data-dismiss="fileupload"
                    style="float: none">刪除
                </button>
            </#if>
        <#else>
            <button type="button" class="close delete-file" style="display: none;"></button>
            <span class="fileupload-preview"></span>
            <span class="btn btn-raised btn-file btn-default btn-outline-gray" <#if read=''><#else>style="display: none;"</#if>>
                <span class="fileupload-new"><@spring.message "admin.file-upload.new" /></span>
                <span class="fileupload-exists"><@spring.message "admin.file-upload.exists" /></span>
                <@spring.formInput path=path+".file" fieldType="file" attributes=attributes/>
            </span>
            <#if canDelete >
            <button type="button" class="fileupload-exists btn btn-raised btn-danger"
                    data-dismiss="fileupload"
                    style="float: none">刪除
            </button>
            </#if>
        </#if>
    </div>
</#macro>

<#--
 * multiFile
 *
 * 後台 多檔上傳
-->
<#macro multiFile path attributes="" read = "">
    <@spring.bind path/>
    <#if (spring.status.actualValue)?? && spring.status.actualValue?is_sequence && spring.status.actualValue?has_content>
        <#local files=spring.status.actualValue />
    <#else>
        <#local files=[{}]/>
    </#if>
    <#list files as file>
        <@singleFile path=path+"["+file_index+"]" attributes=attributes read=read />
    </#list>
    <#if read ="">
        <button type="button"
                class="btn btn-raised btn-info tist-more-file"><@spring.message "admin.button.more-file" /></button>
    </#if>
</#macro>

<#--
* singleImageFile
*
* 後台 單圖片檔上傳
-->
<#macro singleImageFile path attributes="" read = "">
    <div class="fileupload fileupload-new col-md-12" data-provides="fileupload">
        <@spring.bind path/>
        <#if (spring.status.value)??>
            <div class="col-md-3 image-file-div" style="text-align: center; display: flex; flex-direction: column; align-items: center;">
                <#assign attachId=spring.status.value />
                <@spring.bind path+".contentType"/>
                <#assign contentType=spring.status.value />
                <#if contentType?contains("image/")>
                    <img class="image-preview" style="max-width: 150px; max-height: 150px; width: auto; height: auto;"
                         src="<@spring.url "/admin/attach/${attachId}" />"/>
                <#else>
                    <img class="image-preview" width="150" src="" alt=""/>
                </#if>
                <@spring.bind path+".name"/>
                <#assign attachName=spring.status.value />
                <br>
                <a href="<@spring.url "/admin/attach/${attachId}" />" target="_new" class="btn btn-link">
                    ${attachName}
                </a>
            </div>
            <div class="col-md-3 fileupload-exists image-div">
                <img class="image-preview" style="max-width: 150px; max-height: 150px; width: auto; height: auto;"
                     src="" alt=""/>
                <br>
                <span class="fileupload-preview"></span>
            </div>
            <div class="col-md-3 file-note">
                <#if read == ''>
                    <@spring.formInput path=path+".note" attributes="placeholder='照片說明' class='form-control'"/>
                <#else>
                    <@spring.bind path+".note"/>
                    <#assign attachNote=spring.status.value />
                    ${attachNote}
                </#if>
            </div>
            <#if read == ''>
                <div class="col-md-4">
                    <@spring.formHiddenInput path=path+".id" />
                    <@spring.formHiddenInput path=path+".deleted" />
                    <span class="file-exist"></span>
                    <span class="btn btn-raised btn-file btn-default btn-outline-gray">
                        <span class="fileupload-new"><@spring.message "admin.file-upload.new" /></span>
                        <span class="fileupload-exists"><@spring.message "admin.file-upload.exists" /></span>
                        <@spring.formInput path=path+".file" fieldType="file" attributes=attributes+"class='image-file'"/>
                    </span>
                    <button type="button" class="fileupload-exists btn btn-raised btn-danger file-exist-delete"
                            data-dismiss="fileupload"
                            style="float: none">刪除
                    </button>
                </div>
            </#if>
        <#else>
            <div class="col-md-3 fileupload-exists image-div">
                <img class="image-preview" style="max-width: 150px; max-height: 150px; width: auto; height: auto;"
                     src="" alt=""/>
                <br>
                <span class="fileupload-preview"></span>
            </div>
            <div class="col-md-3 fileupload-exists">
                <@spring.formInput path=path+".note" attributes="placeholder='照片說明' class='form-control'"/>
            </div>
            <#if read == ''>
                <div class="col-md-4">
                    <span class="btn btn-raised btn-file btn-default btn-outline-gray">
                        <span class="fileupload-new"><@spring.message "admin.file-upload.new" /></span>
                        <span class="fileupload-exists"><@spring.message "admin.file-upload.exists" /></span>
                        <@spring.formInput path=path+".file" fieldType="file" attributes=attributes+"class='image-file'"/>
                    </span>
                    <button type="button" class="fileupload-exists btn btn-raised btn-danger"
                            data-dismiss="fileupload"
                            style="float: none">刪除
                    </button>
                </div>
            </#if>
        </#if>
    </div>
</#macro>

<#--
* multiImageFile
*
* 後台 多圖片檔上傳
-->
<#macro multiImageFile path attributes="" read="">
    <@spring.bind path/>
    <#if (spring.status.actualValue)?? && spring.status.actualValue?is_sequence && spring.status.actualValue?has_content>
        <#local files=spring.status.actualValue />
    <#else>
        <#local files=[{}]/>
    </#if>
    <#list files as file>
        <@singleImageFile path=path+"["+file_index+"]" attributes=attributes read=read />
    </#list>
    <#if read ="">
        <button type="button" class="btn btn-raised  btn-info tist-more-file">
            <@spring.message "admin.button.more-file" />
        </button>
    </#if>
</#macro>

<#--
* singleImageFile1
*
* 後台 單圖片檔上傳
-->
<#macro singleImageFile1 path attributes="" read = "">
    <div class="fileupload fileupload-new col-md-12" data-provides="fileupload">
        <@spring.bind path/>
        <#if (spring.status.value)??>
            <div class="col-md-3 image-file-div" style="text-align: center; display: flex; flex-direction: column; align-items: center;">
                <#assign attachId=spring.status.value />
                <@spring.bind path+".contentType"/>
                <#assign contentType=spring.status.value />
                <#if contentType?contains("image/")>
                    <img class="image-preview" style="max-width: 150px; max-height: 150px; width: auto; height: auto;"
                         src="<@spring.url "/admin/attach/${attachId}" />"/>
                <#else>
                    <img class="image-preview" width="150" src="" alt=""/>
                </#if>
                <@spring.bind path+".name"/>
                <#assign attachName=spring.status.value />
                <br>
                <a href="<@spring.url "/admin/attach/${attachId}" />" target="_new" class="btn btn-link">
                    ${attachName}
                </a>
            </div>
            <div class="col-md-3 fileupload-exists image-div">
                <img class="image-preview" style="max-width: 150px; max-height: 150px; width: auto; height: auto;"
                     src="" alt=""/>
                <br>
                <span class="fileupload-preview"></span>
            </div>
            <div class="col-md-3 file-note">
                <#if read == ''>
                    <@spring.formInput path=path+".note" attributes="placeholder='照片說明' class='form-control valid-note'"/>
                <#else>
                    <@spring.bind path+".note"/>
                    <#assign attachNote=spring.status.value />
                    ${attachNote}
                </#if>
            </div>
            <#if read == ''>
                <div class="col-md-4">
                    <@spring.formHiddenInput path=path+".id" />
                    <@spring.formHiddenInput path=path+".deleted" />
                    <span class="file-exist"></span>
                    <span class="btn btn-raised btn-file btn-default btn-outline-gray">
                        <span class="fileupload-new"><@spring.message "admin.file-upload.new" /></span>
                        <span class="fileupload-exists"><@spring.message "admin.file-upload.exists" /></span>
                        <@spring.formInput path=path+".file" fieldType="file" attributes=attributes+"class='image-file'"/>
                    </span>
                    <button type="button" class="fileupload-exists btn btn-raised btn-danger file-exist-delete"
                            data-dismiss="fileupload"
                            style="float: none">刪除
                    </button>
                </div>
            </#if>
        <#else>
            <div class="col-md-3 fileupload-exists image-div">
                <img class="image-preview" style="max-width: 150px; max-height: 150px; width: auto; height: auto;"
                     src="" alt=""/>
                <br>
                <span class="fileupload-preview"></span>
            </div>
            <div class="col-md-3 fileupload-exists">
                <@spring.formInput path=path+".note" attributes="placeholder='照片說明' class='form-control'"/>
            </div>
            <#if read == ''>
                <div class="col-md-4">
                    <span class="btn btn-raised btn-file btn-default btn-outline-gray">
                        <span class="fileupload-new"><@spring.message "admin.file-upload.new" /></span>
                        <span class="fileupload-exists"><@spring.message "admin.file-upload.exists" /></span>
                        <@spring.formInput path=path+".file" fieldType="file" attributes=attributes+"class='image-file'"/>
                    </span>
                    <button type="button" class="fileupload-exists btn btn-raised btn-danger"
                            data-dismiss="fileupload"
                            style="float: none">刪除
                    </button>
                </div>
            </#if>
        </#if>
    </div>
</#macro>

<#--
* multiImageFile1
*
* 後台 多圖片檔上傳
-->
<#macro multiImageFile1 path attributes="" read="">
    <@spring.bind path/>
    <#if (spring.status.actualValue)?? && spring.status.actualValue?is_sequence && spring.status.actualValue?has_content>
        <#local files=spring.status.actualValue />
    <#else>
        <#local files=[{}]/>
    </#if>
    <#list files as file>
        <@singleImageFile1 path=path+"["+file_index+"]" attributes=attributes read=read />
    </#list>
    <#if read ="">
        <button type="button" class="btn btn-raised  btn-info tist-more-file">
            <@spring.message "admin.button.more-file" />
        </button>
    </#if>
</#macro>

<#--
 * path
 * attributes
 * 
 * 日期輸入框
-->
<#macro dateText path attributes="">
    <@spring.bind path/>
    <#local flashDate=(spring.status.actualValue)! />
    <input type="text" name="${spring.status.expression}" value="${flashDate}" ${attributes}
           class="form-control datepickerTW" placeholder="YYY/MM/DD" aria-label="民國年3碼/月2碼/日2碼"/>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * path
 * attributes
 *
 * 陣列用民國年輸入框
-->
<#macro dateTextArray path attributes="" className="datepickerTW" dataPair="" index="">
    <@spring.bind path/>
    <#local value = (spring.status.actualValue)!"" />
    <#if value?has_content && value?is_date>
        <#local yyyy = value?string("yyyy")?number - 1911 />
        <#local mmdd = value?string("MM-dd") />
        <#local rocDate = yyyy?string("000") + "/" + mmdd?replace("-", "/") />
    <#else>
        <#local rocDate = value!"">
    </#if>

    <input type="text"
           name="${spring.status.expression}"
           value="${rocDate}"
           ${attributes}
           data-pair="${dataPair}"
           data-index="${index}"
           class="form-control ${className}"
           placeholder="YYY/MM/DD"
           aria-label="民國年3碼/月2碼/日2碼" />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger" />
</#macro>


<#--
* startPath
* endPath
* attributes
*
* 日期輸入框區間
-->
<#macro betweenDateText startPath endPath attributes="">
    <div class="date-range">
        <@spring.bind startPath/>
        <#local flashDate=(spring.status.actualValue)! />
        <input type="text" name="${spring.status.expression}"
               value="${flashDate}" ${attributes}
               class="form-control datepickerTW" placeholder="yyy/mm/dd"/>
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
        <span>-</span>
        <@spring.bind endPath/>
        <#local flashDate=(spring.status.actualValue)! />
        <input type="text" name="${spring.status.expression}"
               value="${flashDate}" ${attributes}
               class="form-control datepickerTW" placeholder="yyy/mm/dd"/>
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
    </div>
</#macro>

<#--
 * path
 * attributes
 *
 * 時間輸入框
-->
<#macro clockPicker path attributes="">
    <div class="input-group clock-picker">
        <@spring.bind path/>
        <#local flashTime=(spring.status.actualValue)! />
        <input type="text" name="${spring.status.expression}" value="${flashTime}" ${attributes}
               class="form-control"/>
        <span class="input-group-addon">
        <i class="glyphicon glyphicon-time"></i>
    </span>
    </div>
</#macro>

<#--
 * path
 * attributes
 *
 * 時間輸入框
-->
<#macro timePicker path attributes="">
    <@spring.bind path/>
    <#local flashTime=(spring.status.actualValue)! />
    <input type="text" name="${spring.status.expression}" value="${flashTime}" ${attributes}
           class="form-control timepicker" placeholder="hh:mm"/>
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#--
 * pagination
 *
 * 跳頁
-->
<#macro pagination page>
    <#if (page.totalElements > 0) >
        <div class="table-footer">
            <nav aria-label="頁面導航" class="pagination-container">
                <ul class="pagination">
                    <li class="page-item <#if page.first>disabled</#if>">
                        <a class="page-link" href="#" aria-label="上一頁">←</a>
                    </li>
                    <#if (page.number > 4)>
                        <li class="page-item">
                            <a class="page-link" href="#">1</a>
                        </li>
                    </#if>
                    <#list page.number-4 .. page.number +4 as pageNumber>
                        <#if (pageNumber >= 0 && pageNumber < page.totalPages)>
                            <li class="page-item <#if page.number == pageNumber>active</#if>">
                                <a class="page-link" href="#">${pageNumber+1}</a>
                            </li>
                        </#if>
                    </#list>
                    <#if (page.number < page.totalPages -5)>
                        <li class="page-item">
                            <a class="page-link" href="#">${page.totalPages}</a>
                        </li>
                    </#if>
                    <li class="page-item <#if page.last>disabled</#if>">
                        <a class="page-link" href="#" aria-label="下一頁">→</a>
                    </li>
                </ul>
                <span class="total-count">
                    <@spring.message "admin.page.total" />
                    <span>${page.totalElements}</span>
                </span>
                <input type="hidden" name="page" value="${page.number}"/>
                <input type="hidden" name="size" value="${page.size}"/>
            </nav>
        </div>
    </#if>
</#macro>

<#macro pageSize page selectPageSize={"15":"15","25":"25","50":"50","100":"100"}>
    <div class="col-12 col-sm-auto">
        <div class="table-title">
            <span class="h4 mb-0 me-2">
            <i class="fa-solid fa-square-poll-horizontal text-theme fa-fw"></i>查詢結果
            </span>
            <div class="table-info">共<span class="text-red mx-1">${page.totalElements}</span>筆，每頁
            <div class="form-inline mx-1">
                <@spring.formSingleSelect path="queryContext.size" options=selectPageSize
                attributes="class=\"page-size form-select\"
                onchange=\"changePageSize(this.value)\"
                aria-label=\"每頁顯示筆數下拉選單\" "/>
            </div>筆，目前為第${page.number}頁
            </div>
        </div>
    </div>
</#macro>

<#--
 * address
 *
 * 地址欄位
-->
<#macro address cityPath townPath="" villagePath="" linPath=""  addressPath="" attributes="" appendComboClass="">
    <#assign tempClass = ""/>
    <div style="display: flex; flex-wrap: wrap;">
        <@singleSelect path=cityPath options=[] class="tist-city-combo${tempClass} pull-left" attributes=attributes />
        <#if attributes?contains("disabled")>
            <@spring.formHiddenInput path=cityPath />
        </#if>
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
        <#if townPath != "">
            <@singleSelect path=townPath options=[] class="tist-town-combo${tempClass} pull-left" attributes=attributes />
            <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
            <#if attributes?contains("disabled")>
                <@spring.formHiddenInput path=townPath />
            </#if>
        </#if>
        <#if villagePath != "">
            <@singleSelect path=villagePath options=[] class="tist-village-combo${tempClass} pull-left" attributes=attributes />
            <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
            <#if attributes?contains("disabled")>
                <@spring.formHiddenInput path=villagePath />
            </#if>
        </#if>
        <#if linPath != "">
            <div class="col-lg-2">
                <div class="input-group" style="align-items: center;">
                    <@spring.formInput path=linPath attributes=attributes+' class="form-control pull-left tist-lin"' />
                    <#if attributes?contains("disabled")>
                        <@spring.formHiddenInput path=linPath />
                    </#if>
                    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
                    鄰
                </div>
            </div>
        </#if>
        <#if addressPath!= "">
            <@spring.formInput path=addressPath attributes=attributes+' class="form-control pull-left tist-addr" style="width: auto;"' />
            <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
            <#if attributes?contains("disabled")>
                <@spring.formHiddenInput path=addressPath />
            </#if>
        </#if>
    </div>
</#macro>

<#--
 * crudButtons
 *
 * 建置作業主頁按鈕
-->
<#macro crudButtons prefix actions=[]>
    <#if actions?seq_contains("add") && checkUrlMatchRole(prefix + "/add")>
        <a href="<@spring.url "${prefix}/add" />" class="btn btn-warning"
           title="<@spring.message "admin.button.add" />">
            <i class="fa-solid fa-plus fa-fw"></i>
            <@spring.message "admin.button.add" />
        </a>
    </#if>
    <#if actions?seq_contains("search")>
        <button type="submit" class="btn btn-green" formaction="<@spring.url prefix />">
            <i class="fa-solid fa-magnifying-glass fa-fw me-1"></i>
            <@spring.message "admin.button.search" />
        </button>
    </#if>
    <#if actions?seq_contains("clear")>
        <button type="button" class="btn btn-outline-danger" onclick="clearForm()">
            <i class="fa-solid fa-xmark fa-fw me-1"></i>清除
        </button>
    </#if>
    <#if actions?seq_contains("export") && checkUrlMatchRole(prefix + "/export")>
        <button type="submit" class="btn btn-raised btn-info"
                formaction="<@spring.url "${prefix}/export" />">
            <i class="fa-solid fa-file-export fa-fw me-1"></i>
            <@spring.message "admin.button.export" />
        </button>
    </#if>
    <#if actions?seq_contains("import") && checkUrlMatchRole(prefix + "/import")>
        <a href="<@spring.url "${prefix}/import" />" class="btn btn-raised btn-info">
            <i class="fa-solid fa-file-import fa-fw me-1"></i>
            <@spring.message "admin.button.import" />
        </a>
    </#if>
</#macro>

<#--
 * copyButton
 *
 * 回上頁
 *
 * @param href 連結
 * @param title i18n標題的key
-->
<#macro copyButton prefix modal text="複製">
    <#if checkUrlMatchRole(prefix + "/copy")>
        <a href="#" onclick="$('#${modal}').modal('show');" class="btn btn-raised btn-info">
            ${text}
        </a>
    </#if>
</#macro>

<#--
 * baseRowButtons
 *
 * 查詢列表操作功能鈕
-->
<#macro baseRowButtons updateUrl="" reportUrl="" deleteUrl="" viewUrl="" approveUrl="">
    <#if updateUrl != "" && checkUrlMatchRole(updateUrl)>
        <button type="button" class="btn btn-theme btn-sm"
                onclick="location.href='<@spring.url updateUrl />'">
            <i class="fa-solid fa-pen-to-square fa-fw me-1"></i>
            修改
        </button>
    </#if>
    <#if viewUrl != "" && checkUrlMatchRole(viewUrl)>
        <button type="button" class="btn btn-teal btn-sm"
                onclick="location.href='<@spring.url viewUrl />'">
            <i class="fa-solid fa-eye fa-fw me-1"></i>
            檢視
        </button>
    </#if>
    <#if reportUrl != "">
        <!--<button type="button" class="btn btn-sm btn-raised btn-info no-margin" onclick="location.href='<@spring.url reportUrl />'">
        <i class="glyphicon glyphicon-print"></i>
        <@spring.message "admin.button.report" />
        </button>-->
    </#if>
    <#if deleteUrl != "" && checkUrlMatchRole(deleteUrl) >
        <button type="button" class="btn btn-outline-danger btn-sm delete-item"
                formaction="<@spring.url deleteUrl />">
            <i class="fa-solid fa-ban fa-fw me-1"></i>
            <@spring.message "admin.button.delete" />
        </button>
    </#if>
    <#if approveUrl != "" && checkUrlMatchRole(approveUrl)>
        <button type="button" class="btn btn-primary btn-sm"
                onclick="location.href='<@spring.url approveUrl />'">
             <i class="fa-solid fa-clock fa-fw me-1"></i>
            審核
        </button>
    </#if>
</#macro>

<#macro noResult>
    <div class="alert alert-dismissible alert-warning ">
        <#--        <button type="button" class="close" data-dismiss="alert">×</button>-->
        <h4><@spring.message "admin.index.no-result" /></h4>
    </div>
</#macro>

<#macro processButtons baseUrl appHelp >
    <#if permitHelper.isGrantedModifyPermissionFor(appHelp)>
        <button formaction="<@spring.url "${baseUrl}/add" />" type="submit"
                class="btn btn-raised btn-info">暫存
        </button>
    </#if>
    <#if appHelp.allowResendToTownshipOffice >
        <button formaction="<@spring.url "${baseUrl}/send-township-office" />" type="submit"
                class="btn btn-raised btn-info">補件重送
        </button>
    </#if>
    <#if appHelp.allowSendToTownshipOffice>
        <button formaction="<@spring.url "${baseUrl}/send-township-office" />" type="submit"
                class="btn btn-raised btn-info save-send">儲存並送件
        </button>
    </#if>
    <#if appHelp.allowTownshipAgree >
        <button formaction="<@spring.url "${baseUrl}/send-central-gov" />" type="submit"
                class="btn btn-raised btn-success send-gov">拋轉
        </button>
        <button formaction="<@spring.url "${baseUrl}/township-office-agree" />" type="submit"
                class="btn btn-raised btn-success close-case">結案
        </button>
    </#if>
    <#if appHelp.allowTownshipReject >
        <!--<button formaction="<@spring.url "${baseUrl}/township-office-reject" />" type="submit" class="btn btn-raised btn-danger">退件</button>-->
    </#if>
</#macro>

<#macro employee departmentPath employeePath attributes="">
    <@singleSelect path=departmentPath options=[] class="tist-department-combo pull-left" attributes=attributes />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
    <@singleSelect path=employeePath options=[] class="tist-employee-combo pull-left" attributes=attributes />
    <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
</#macro>

<#macro answerOptionIsSelected feedback answerIndex optionId outPut>
    <#if (feedback)??>
        <#if feedback.answers?has_content>
            <#if feedback.answers[answerIndex].options?has_content>
                <#if (feedback.answers[answerIndex].options[0].id)??>
                    <#if feedback.answers[answerIndex].options[0].id == optionId>${outPut}</#if>
                </#if>
            </#if>
        </#if>
    </#if>
</#macro>

<#macro locationSingleSelect path options headerLabel headerValue="" attributes="">
    <@spring.bind path/>
    <#assign id = spring.status.expression>
    <#if id == "">
        <select id="${spring.status.expression}" name="${spring.status.expression}" ${attributes}>
    <#else>
        <select id="${id}" name="${spring.status.expression}" ${attributes}>
    </#if>
    <#if headerLabel??>
        <option value="${headerValue}">${headerLabel}</option>
    </#if>
    <#if options?size gt 0>
        <#if spring.status.value?? && spring.status.value?is_boolean>
            <#assign stringStatusValue = spring.status.value?string>
        <#else>
            <#assign stringStatusValue = spring.status.value!"">
        </#if>
        <#if (stringStatusValue)??>
            <#list options?keys as value>
                <option value="${value}"<@spring.checkSelected value />>${options[value]}</option>
            </#list>
        <#else>
            <#list options?keys as val>
                <option value="${value}">${options[value]}</option>
            </#list>
        </#if>
    </#if>
    </select>
</#macro>

<#macro monthPicker path attributes="">
    <div class="input-group pull-left month-picker-container">
        <@spring.bind path/>
        <#local flashMonth=(spring.status.actualValue)! />
        <input type="text" name="${spring.status.expression}" value="${flashMonth}" ${attributes}
               class="form-control month-picker"/>
        <i class="input-group-addon glyphicon glyphicon-calendar"></i>
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
    </div>
</#macro>

<#-- 按鈕 or a標籤 進行權限控管使用，檢查當前url是否符合角色擁有 -->
<#function checkUrlMatchRole(targetUrl) >
    <#assign matchFound = false >
    <#if targetUrl?has_content >
        <#list navMenus as navMenu>
            <#if navMenu.children?has_content>
                <#list navMenu.children as menu>
                    <#if menu?? && menu.url?? && targetUrl?contains(menu.url) && menu.actions?has_content>
                        <#list menu.actions as action>
                            <#if action?? && targetUrl?contains(action)>
                                <#assign matchFound = true >
                                <#break>
                            </#if>
                        </#list>
                    </#if>
                </#list>
            </#if>
        </#list>
    </#if>
    <#return matchFound>
</#function>

<#-- 簡易擁有modal視窗的button submit方法 -->
<#macro modalSubmitButton formactionUrl modalTitle modalMessage action btnText btnClass="">
    <button formaction="<@spring.url formactionUrl />" type="submit"
            class="button-modal-active ${btnClass}">
            <#switch action>
                <#case "save">
                <#case "saveAll">
                    <i class="fa-solid fa-check fa-fw me-1"></i>
                    <#break>
                <#case "update">
                    <i class="fa-solid fa-edit fa-fw me-1"></i>
                    <#break>
                <#case "failed">
                    <i class="fa-solid fa-times fa-fw me-1"></i>
                    <#break>
                <#case "delete">
                    <i class="fa-solid fa-ban fa-fw me-1"></i>
                    <#break>
                <#case "rollback">
                    <i class="fa-solid fa-repeat fa-fw me-1"></i>
                    <#break>
            </#switch>
            ${btnText}
    </button>
    <input type="hidden" name="modal-title" value="${modalTitle}">
    <input type="hidden" name="modal-message" value="${modalMessage}">
</#macro>

<#-- 生成擁有模糊查詢功能的下拉選單，必須放在footer.ftl之後 -->
<#macro setChoicesSelectors choicesSelectors>
    <script>
    // 使用 FreeMarker 迭代生成多個 Choices 實例
        <#list choicesSelectors as selector>
            new Choices(document.querySelector("${selector}"), {
                noResultsText: "未找到結果"
            });
        </#list>
    </script>
</#macro>

<#--
 * select-2level
 *
 * 通用二階下拉
-->
<#macro select2Level select1Path select2Path select1Options attributes="">
    <div style="display: flex; flex-wrap: wrap;">
        <@singleSelect path=select1Path options=select1Options class="tist-select-2level-1 pull-left" attributes=attributes />
        <#if attributes?contains("disabled")>
            <@spring.formHiddenInput path=select1Path />
        </#if>
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
        <@singleSelect path=select2Path options=[] class="tist-select-2level-2 pull-left" attributes=attributes />
        <@spring.showErrors separator="<br/>" classOrStyle="text-danger"/>
        <#if attributes?contains("disabled")>
            <@spring.formHiddenInput path=select2Path />
        </#if>
    </div>
</#macro>