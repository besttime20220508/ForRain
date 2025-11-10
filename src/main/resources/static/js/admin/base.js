var com = com || {};
com.tist = com.tist || {};
com.tist.BASE_URL = "";

com.tist.util = com.tist.util || {};

let loadingTimer;

String.prototype.pad = function (width, char) {
    char = char || "0";
    return this.length > width ? this : new Array(width - this.length + 1).join(char) + this;
};

Date.prototype.toEeemmdd = function () {
    var eee = new String(this.getFullYear() - 1911).pad(3);
    var mm = new String(this.getMonth() + 1).pad(2);
    var dd = new String(this.getDate()).pad(2);
    return eee + "/" + mm + "/" + dd;
};

RegExp.escape = function (s) {
    return s.replace(/[-\/\\^$*+?.()|[\]{}]/g, '\\$&');
};

/**
 * Bootstrap 動態視窗
 *
 * @author Franky
 */
com.tist.util.ModalDialog = {

    /** 資料來源 */
    source: null,

    /**
     * 建立Modal
     *
     * @param caption 視窗標題
     * @param message 視窗訊息
     * @param callback 按下確定鈕的callback
     */
    create: function (caption, message, callback) {

        callback = callback || function () {
        };

        let createElement = function (tagName, className) {
            let node = document.createElement(tagName);
            if (className) {
                $(node).addClass(className);
            }
            return node;
        };

        let modal = createElement("div", "modal fade");
        $(modal).attr("tabindex", 0);
        let dialog = createElement("div", "modal-dialog modal-lg modal-dialog-centered modal-dialog-scrollable");
        $(dialog).appendTo(modal);
        let content = createElement("div", "modal-content");
        $(content).appendTo(dialog);
        let header = createElement("div", "modal-header");
        $(header).appendTo(content);
        let headerTitle = createElement("div", "h5 modal-title");
        let smallClose = createElement("button", "btn-close");
        $(headerTitle).text(caption).appendTo(header);
        $(smallClose).attr({
            "type": "button",
            "data-bs-dismiss": "modal",
            "aria-label": "關閉確認互動視窗"
        }).appendTo(header);
        let body = createElement("div", "modal-body");
        $(body).appendTo(content);
        let bodyChild = createElement("div", "w-100 d-flex justify-content-center align-items-center");
        $(bodyChild).append(message).appendTo(body);
        let footer = createElement("div", "modal-footer");
        $(footer).appendTo(content);
        let okButton = createElement("button", "btn btn-success");
        $(okButton).attr({
            type: "button"
        }).appendTo(footer);
        let okIcon = createElement("i", "fa-solid fa-check fa-fw me-1");
        $(okIcon).appendTo(okButton);
        $(okButton).append("確定");
        $(okButton).click(function () {
            $(modal).modal("hide");
            callback.apply(com.tist.util.ModalDialog.source);
        });
        let cancelButton = createElement("button", "btn btn-outline-secondary");
        $(cancelButton).attr({
            "type": "button",
            "data-bs-dismiss": "modal"
        }).appendTo(footer);
        let cancelIcon = createElement("i", "fa-solid fa-xmark fa-fw me-1");
        $(cancelIcon).appendTo(cancelButton);
        $(cancelButton).append("關閉");
        return modal;
    },
    confirmDelete: function (callback) {
        this.confirm("確認訊息", "確定要刪除嗎?", callback);
    },
    confirm: function (title, message, callback) {
        var dialog = this.create(title, message, callback);
        $(dialog).modal("show");
    },
    prompt: function (title, message, callback) {
        var text = "<textarea class=\"form-control close-memo\"/>";
        var dialog = this.create(title, message + text, callback);
        var okButton = $(dialog).find(".btn-primary");
        var checkTextarea = function () {
            okButton.prop("disabled", this.value == "");
        };
        $(dialog).find("textarea").change(checkTextarea).keyup(checkTextarea).change();
        $(dialog).modal("show");
    },
    ajaxError: function (error) {
        var message = error.exception.message + "<br />";
        $(error.exception.stackTrace).each(function () {
            message += this.className.substr(this.className.lastIndexOf(".") + 1) + "." + this.methodName;
            message += "(";
            if (this.nativeMethod) {
                message += "Native Method";
            } else {
                message += this.fileName + ":" + this.lineNumber;
            }
            message += ")<br />";
        });
        var dialog = this.create("執行錯誤", message);
        $(dialog).modal("show");
    },
    confirmUnBind: function (callback) {
        this.confirm("確認訊息", "確定要解綁嗎?", callback);
    },
};

/**
 * Bootstrap 動態視窗--警告/提示訊息對話框(僅有確認button)
 *
 * @author light
 */
com.tist.util.AlertDialog = {


    /** 資料來源 */
    source: null,

    /**
     * 建立Modal
     *
     * @param String
     *            caption 視窗標題
     * @param String
     *            message 視窗訊息
     * @param Function
     *            callback 按下確定鈕的callback
     */
    create: function (caption, message, callback) {
        callback = callback || function () {
        };
        var createElement = function (tagName, className) {
            var node = document.createElement(tagName);
            if (className) {
                $(node).addClass(className);
            }
            return node;
        };

        var modal = createElement("div", "modal fade-scale");
        var dialog = createElement("div", "modal-dialog modal-lg");
        $(dialog).appendTo(modal);

        var content = createElement("div", "modal-content");
        $(content).appendTo(dialog);

        var header = createElement("div", "modal-header");
        $(header).appendTo(content);

        var title = createElement("h4", "modal-title");
        $(title).text(caption).appendTo(header);
        var smallClose = createElement("button", "btn-close");
        $(smallClose).attr({
            "type": "button",
            "data-bs-dismiss": "modal",
            "aria-label": "關閉確認互動視窗"
        }).text("").appendTo(header);

        var body = createElement("div", "modal-body");
        $(body).append(message).appendTo(content);

        var footer = createElement("div", "modal-footer");
        $(footer).appendTo(content);

        var okButton = createElement("button", "btn btn-raised btn-success");
        $(okButton).attr({
            type: "button"
        }).text("確定").appendTo(footer);
        $(okButton).click(function () {
            $(modal).modal("hide");
            callback.apply(com.tist.util.ModalDialog.source);
        });


        return modal;
    },
    confirmDelete: function (callback) {
        this.confirm("確認訊息", "確定要刪除嗎?", callback);
    },
    confirm: function (title, message, callback) {
        var dialog = this.create(title, message, callback);
        $(dialog).modal("show");
    },
    prompt: function (title, message, callback) {
        var text = "<textarea class=\"form-control close-memo\"/>"
        var dialog = this.create(title, message + text, callback);
        var okButton = $(dialog).find(".btn-primary");
        var checkTextarea = function () {
            okButton.prop("disabled", this.value == "");
        };
        $(dialog).find("textarea").change(checkTextarea).keyup(checkTextarea).change();
        $(dialog).modal("show");
    },
    ajaxError: function (error) {
        var message = error.exception.message + "<br />";
        $(error.exception.stackTrace).each(function () {
            message += this.className.substr(this.className.lastIndexOf(".") + 1) + "." + this.methodName;
            message += "(";
            if (this.nativeMethod) {
                message += "Native Method";
            } else {
                message += this.fileName + ":" + this.lineNumber;
            }
            message += ")<br />";
        });
        var dialog = this.create("執行錯誤", message);
        $(dialog).modal("show");
    }
};

Array.prototype.getUnique = function () {
    var u = {},
        a = [];
    for (var i = 0, l = this.length; i < l; ++i) {
        if (u.hasOwnProperty(this[i])) {
            continue;
        }
        a.push(this[i]);
        u[this[i]] = 1;
    }
    return a;
};

/**
 * 基本作業雜項設定
 *
 * @author Franky
 */
com.tist.util.CrudHelper = {
    init: function () {
        this.initPagination();
        this.initDeleteRowHandler();
        this.initDoubleDeleteRowHandler();
        this.initDeleteFileHandler();
        this.initSortableHandler();
        this.initValidator("form.tist-validate");
        this.initDatePicker();
        this.initAjaxAccessDeniedHandler();
        this.initAjaxErrorHandler();
        this.initAjaxStartHandler();
        this.initAjaxStopHandler();
        this.initMultiFileUpload();
        this.initMultiFileWithTemplateUpload();
        this.initNavTabs();
        this.initSendGovHandler();
        this.initCloseCaseHandler();
        this.initSaveSendHandler();
        this.initButtonModalActiveHandler();
        this.initSingleFileUpload();
        this.initMoneyFieldHandler();
    },
    /** 設定跳頁 */
    initPagination: function () {
        var form = $("ul.pagination").parents("form");
        form.data("page-action", form.attr("action"));

        $("ul.pagination a").click(function () {
            if ($(this).parent().hasClass("disabled")) {
                return;
            }
            var text = $(this).text();
            var current = parseInt($(":hidden[name=page]").val());
            var page = 0;
            if (text === "←") {
                page = current - 1;
            } else if (text === "→") {
                page = current + 1;
            } else {
                page = parseInt(text) - 1;
            }
            if (page >= 0 && page !== current) {
                $(":hidden[name=page]").val(page);
                var form = $(":hidden[name=page]").parents("form");
                var pageAction = form.data("page-action");
                if (pageAction) {
                    form.attr("action", pageAction);
                }
                form.submit();
            }
        });
    },
    /** 設定單筆紀錄刪除 */
    initDeleteRowHandler: function () {
        $(".delete-item").click(function (event) {
            event.preventDefault();
            var button = this;
            com.tist.util.ModalDialog.confirmDelete(function () {
                var url = $(button).attr("formaction");
                $.getJSON(url, function (result) {
                    if (result) {
                        $(button).parent().parent().slideUp(200, function () {
                            $(this).remove();
                            var badge = $("ul.pagination span.badge");
                            badge.text(parseInt(badge.text()) - 1);
                        });
                        com.tist.util.ModalDialog.confirm("提示訊息", "刪除成功");
                    }
                });
            });
        });
    },
    /** 設定單筆紀錄刪除_確認兩次 */
    initDoubleDeleteRowHandler: function () {
        $(".double-delete-item").click(function (event) {
            event.preventDefault();
            var button = this;
            com.tist.util.ModalDialog.confirmDelete(function () {
                com.tist.util.ModalDialog.confirm("確認訊息", "各個月份已申請的所有資料將全數刪除! 確認刪除嗎?", function () {
                    var url = $(button).attr("formaction");
                    $.getJSON(url, function (result) {
                        if (result) {
                            $(button).parent().parent().slideUp(200, function () {
                                $(this).remove();
                                var badge = $("ul.pagination span.badge");
                                badge.text(parseInt(badge.text()) - 1);
                            });
                        }
                    });
                })
            });
        });
    },
    /** 設定檔案刪除 */
    initDeleteFileHandler: function () {
        $(".delete-file").click(function (event) {
            event.preventDefault();
            $(this).parent().siblings(":hidden[name$='deleted']").val("true");
            $(this).parent().hide();
            $(this).closest('div').nextAll("button.tist-more-file-template").first().trigger("click"); // 更新檔案時，刪除檔案後添加一筆新的可以選
            $(this).closest('div').find("span.btn-default").find("input").prop("required", false);
            $(this).closest('div').nextAll("button.tist-more-file-data").first().trigger("click");
        });
    },
    /** 設定排序 */
    initSortableHandler: function () {
        $(":hidden[name^='sorts[']").each(function () {
            var direction = $(this).val();
            $(this).siblings("i").remove();
            $(this).parent().css("cursor", "pointer");
            if ("asc" === direction) {
                $(this).parent().append("<i class='fa fa-sort-asc' />");
            } else if ("desc" === direction) {
                $(this).parent().append("<i class='fa fa-sort-desc' />");
            } else {
                $(this).parent().append("<i class='fa fa-sort' />");
            }
        }).parent().click(function () {
            var hidden = $(this).find(":hidden[name^='sorts[']");
            var direction = hidden.val();
            if ("asc" === direction) {
                direction = "desc";
            } else {
                direction = "asc";
            }
            hidden.val(direction);
            $(this).parents("form").submit();
        });
    },
    initValidator: function (selector) {
        $(selector).validate({
            errorClass: "text-danger", // 錯誤訊息的文字樣式
            ignore: [":disabled"], // 忽略被禁用的表單元素

            errorPlacement: function (error, element) {
                // 動態插入錯誤提示文字
                var parent = element.parent();
                var target = element;

                // 如果元素是 checkbox, radioBtn 或 input-group，則錯誤提示添加在父元素後
                if (parent.hasClass("checkbox")
                    || parent.hasClass("radioBtn")
                    || parent.hasClass("input-group")) {
                    target = parent;
                }

                // 添加錯誤提示文字樣式並設定顏色
                error
                    .addClass("text-danger") // 錯誤訊息的樣式
                    .attr("style", "color: #ffffff !important;") // 設定錯誤訊息為白色字體
                    .insertAfter(target); // 插入到目標元素後
            },
            highlight: function (element) {
                // 當驗證失敗時，為元素添加紅色背景和錯誤訊息
                $(element)
                    .addClass("error-border") // 添加紅色邊框
                    .css("background-color", "#ff0000") // 設定紅色背景

                console.log("未通過驗證的欄位：", element.name); // 顯示未通過驗證的欄位名稱

            },
            unhighlight: function (element) {
                // 當驗證通過時，移除紅色背景和邊框，刪除錯誤訊息
                $(element)
                    .removeClass("error-border") // 移除紅色邊框
                    .css("background-color", "") // 清除紅色背景
                    .css("color", "#000000");

                $(element).siblings(".text-danger").remove(); // 刪除錯誤訊息
            },
            success: function (label, element) {
                // 驗證成功時移除錯誤訊息
                $(element).siblings(".text-danger").remove();
            },
        });
    },
    initDatePicker: function () {
        $(".date-picker").datepicker({
            format: 'yyy/mm/dd',
            language: 'zh-TW',
            todayHighlight: true
        })
        if (jQuery().clockpicker) {
            $(".clock-picker").clockpicker();
        }
        $(".month-picker").datepicker({
            format: "yyy/mm",
            language: "zh-TW",
            startView: 1,
            minViewMode: 1
        });
        $(".year-picker").datepicker({
            format: "yyy",
            language: "zh-TW",
            startView: 2,
            minViewMode: 2
        });
    },
    initAjaxAccessDeniedHandler: function () {
        // 注意不能使用ajaxSuccess，因為會被原本寫的ajax上的success callback function覆蓋無法觸發
        $.ajaxPrefilter(function (options, originalOptions, jqXHR) {
            const oldSuccess = options.success;
            options.success = function (data, textStatus, xhr) {
                // 判斷是不是被拒絕存取了
                if (data === '{"redirectPage": "/security/access/denied"}') {
                    com.tist.util.ModalDialog.confirm('提示訊息', '該功能您未有權限執行，請聯絡系統管理員');
                    return;
                }
                // 呼叫原本的 success（如果有）
                if (typeof oldSuccess === 'function') {
                    oldSuccess.call(this, data, textStatus, xhr);
                }
            };
        });
    },
    initAjaxErrorHandler: function () {
        $(document).ajaxError(function (event, jqxhr, settings, thrownError) {
            try {
                var result = JSON.parse(jqxhr.responseText);
                if (result.exception) {
                    com.tist.util.ModalDialog.ajaxError(result);
                }
                if (!result.debug) {
                    com.tist.util.ModalDialog.confirm('執行錯誤', '請聯絡系統管理員')
                }
            } catch (e) {
                console.log(e);
            }
        });
    },
    initAjaxStartHandler: function () {
        $(document).ajaxStart(function () {
            // 延遲400ms時間顯示，避免存取太快閃爍
            loadingTimer = setTimeout(function () {
                showLoading();
            }, 400);
        })
    },
    initAjaxStopHandler: function () {
        $(document).ajaxStop(function () {
            clearTimeout(loadingTimer);
            hideLoading();
        })
    },
    initMultiFileUpload: function () {
        var moreFile = $(".tist-more-file");

        $(moreFile).each(function () {

            var fileTemplate = $(this).prev("div.fileupload").clone(true);
            var hiddens = fileTemplate.find("input[type=hidden]");
            if (hiddens.length > 0) {
                hiddens.remove();
                fileTemplate.find(".img-responsive").parent().remove();
            } else {
                $(this).prev("div.fileupload").remove();
            }

            $(this).click(function () {
                var newFile = fileTemplate.clone(true);
                newFile.find("a").first().hide();
                newFile.find(".image-file-div").first().hide();
                newFile.find('.file-note').addClass('fileupload-exists')
                newFile.find('.file-note').find('input').val("")
                $(this).before(newFile);
                if ($(this).prev("div.fileupload").length > 0) {
                    $(this).parent().find("div.fileupload").each(function (index) {
                        $("input[name]", this).each(function () {
                            var name = $(this).attr("name");
                            var newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3");
                            $(this).attr({
                                name: newName
                            });
                        });
                    });
                }
            });
        });
    },
    initMultiFileWithTemplateUpload: function () {
        var moreFile = $(".tist-more-file-template");

        $(moreFile).each(function () {

            var fileTemplate = $(this).prev("div.fileupload").clone(true);
            var hiddens = fileTemplate.find("input[type=hidden]");
            if (hiddens.length > 0) {
                hiddens.remove();
                fileTemplate.find(".img-responsive").parent().remove();
            }

            let flagClick = true;
            $(this).click(function () {
                var newFile = fileTemplate.clone(true);
                // newFile.find("a").first().hide();
                newFile.find("a.btn-success").first().hide();
                newFile.find("span.btn-default").first().show();
                if (flagClick) { // 只添加第一筆更多檔案的是 required
                    newFile.find("input[type=file]").attr("required", true);
                    flagClick = false;
                }
                $(this).before(newFile);
                if ($(this).prev("div.fileupload").length > 0) {
                    $(this).parent().find("div.fileupload").each(function (index) {
                        $("input[name]", this).each(function () {
                            var name = $(this).attr("name");
                            var newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3");
                            $(this).attr({
                                name: newName
                            });
                        });
                    });
                }
            });
        });
    },
    initSingleFileUpload: function () {
        let moreFile = $(".tist-more-file-data");
        $(moreFile).each(function () {
            let fileUpload = $(this).prev("div.fileupload").clone(true);
            let hidden = fileUpload.find("input[type=hidden]");
            if (hidden.length > 0) {
                hidden.remove();
                fileUpload.find(".img-responsive").parent().remove();
            }
            let flagClick = true;
            $(this).click(function () {
                let newFile = fileUpload.clone(true);
                // newFile.find("a").first().hide();
                newFile.find("a.btn-success").first().hide();
                newFile.find("span.btn-default").first().show();
                if (flagClick) { // 只添加第一筆更多檔案的是 required
                    newFile.find("input[type=file]").attr("required", true);
                    flagClick = false;
                }
                $(this).before(newFile);
                if ($(this).prev("div.fileupload").length > 0) {
                    $(this).parent().find("div.fileupload").each(function (index) {
                        $("input[name]", this).each(function () {
                            var name = $(this).attr("name");
                            var newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3");
                            $(this).attr({
                                name: newName
                            });
                        });
                    });
                }
            });
        })
    },
    initNavTabs: function () {
        var navTabsSwitch = function () {
            $(this).siblings("li").removeClass("active");
            $(this).addClass("active");
            var index = $(this).parent().find("li").index(this);
            $(".nav-content").hide().eq(index).show();
        };
        var tabs = $(".nav-tabs>li");
        if (tabs.length > 0) {
            tabs.click(navTabsSwitch);
            navTabsSwitch.apply(tabs.filter(".active")[0]);
        }
    },
    initSaveSendHandler: function () {
        $(".save-send").click(function (event) {
            var button = this;
            if (!button._confirmed) {
                event.preventDefault();
                com.tist.util.ModalDialog.confirm("確定儲存並傳送", "請問是否儲存並傳送？", function () {
                    button._confirmed = true;
                    $(button).click();
                });
            }
        });
    },
    initSendGovHandler: function () {
        $(".send-gov").click(function (event) {
            var button = this;
            if (!button._confirmed) {
                event.preventDefault();
                com.tist.util.ModalDialog.confirm("確定拋轉", "請問是否拋轉？", function () {
                    button._confirmed = true;
                    $(button).click();
                });
            }
        });
    },
    initCloseCaseHandler: function () {
        $(".close-case").click(function (event) {
            var button = this;
            if (!button._confirmed) {
                event.preventDefault();
                com.tist.util.ModalDialog.prompt("確定結案", "請輸入結案事由", function () {
                    button._confirmed = true;
                    $("input[name=memo]").val($("textarea.close-memo").val());
                    $(button).click();
                });
            }
        });
    },
    initButtonModalActiveHandler: function () {
        $(".button-modal-active").click(function (event) {
            let button = this;
            let form = $(button).closest("form");
            if (!button._confirmed) {
                event.preventDefault();
                com.tist.util.ModalDialog.confirm(
                    $(button).next().val(),
                    $(button).next().next().val(),
                    function () {
                        // 檢查表單驗證是否通過
                        if (form.length && !form.valid()) { // 未通過
                            button._confirmed = false;
                        } else { // 通過
                            button._confirmed = true;
                            $(button).click();
                        }
                    });
            }
        });
    },
    // 金額欄位格式化為千分位
    initMoneyFieldHandler: function () {
        // 將全形字符轉換為半形字符的函數
        const toHalfWidth = (value) => {
            return value.replace(/[\uFF10-\uFF19]/g, (char) => {
                return String.fromCharCode(char.charCodeAt(0) - 0xFF10 + 0x30);
            }).replace(/[\uFF0C]/g, ','); // 將全形逗號轉為半形逗號
        };

        // 將數值格式化為千分位的函數
        const formatToThousands = (value) => {
            if (value === null || value === undefined || value === '') return '';
            value = value.toString().replace(/[^0-9.]/g, ''); // 移除非數字字符
            let parts = value.split('.'); // 分割整數與小數部分
            parts[0] = parts[0].replace(/\B(?=(\d{3})+(?!\d))/g, ','); // 格式化整數部分
            return parts.join('.'); // 合併小數部分
        };

        // 防抖函數，避免過於頻繁執行處理邏輯
        const debounce = (func, delay) => {
            let timer;
            return function (...args) {
                clearTimeout(timer);
                timer = setTimeout(() => func.apply(this, args), delay);
            };
        };

        // 避免重複綁定事件，先移除舊的事件綁定
        $(document).off('input', '.money-field');
        $(document).off('focus', '.money-field');
        $(document).off('blur', '.money-field');

        // 渲染頁面，已有值時的初始化
        $(".money-field").each(function () {
            let rawValue = toHalfWidth($(this).val());
            let formattedValue = formatToThousands(rawValue);
            $(this).val(formattedValue);
        });

        // 綁定輸入事件，格式化為千分位
        $(document).on('input', '.money-field', debounce(function () {
            const $field = $(this);
            let rawValue = $field.val();
            rawValue = toHalfWidth(rawValue); // 將全形字符轉換為半形
            rawValue = rawValue.replace(/,/g, ''); // 移除千分位逗號

            // 如果包含非數字字符，顯示錯誤提示並清空輸入框
            if (/[^0-9.]/.test(rawValue)) {
                com.tist.util.ModalDialog.confirm("提示訊息", "僅能輸入數字，請勿輸入英文、注音和特殊符號。"); // 顯示提示
                $field.val(''); // 清空輸入框
                return;
            }

            const formattedValue = formatToThousands(rawValue); // 格式化為千分位
            $field.val(formattedValue); // 更新格式化後的值
        }, 300)); // 防抖延遲 300ms

        // 聚焦事件，移除千分位顯示，方便用戶直接編輯
        $(document).on('focus', '.money-field', function () {
            const $field = $(this);
            const rawValue = $field.val();
            $field.val(rawValue.replace(/,/g, '')); // 移除千分位顯示
        });

        // 失去焦點事件，重新格式化為千分位
        $(document).on('blur', '.money-field', function () {
            const $field = $(this);
            let rawValue = $field.val();
            rawValue = toHalfWidth(rawValue); // 將全形字符轉為半形
            rawValue = rawValue.replace(/,/g, ''); // 移除千分位逗號

            // 如果包含非數字字符，顯示錯誤提示並清空輸入框
            if (/[^0-9.]/.test(rawValue)) {
                com.tist.util.ModalDialog.confirm("提示訊息", "僅能輸入數字，請勿輸入英文、注音和特殊符號。"); // 顯示提示
                $field.val(''); // 清空輸入框
                return;
            }

            if (!isNaN(rawValue) && rawValue !== '') {
                $field.val(formatToThousands(rawValue)); // 格式化為千分位
            }
        });

        // 表單提交前，移除千分位格式，確保提交到後端的值是純數字
        $(document).on('submit', 'form', function () {
            $('.money-field').each(function () {
                const $field = $(this);
                let rawValue = $field.val().replace(/,/g, ''); // 移除千分位逗號
                rawValue = toHalfWidth(rawValue); // 確保提交的數字為半形

                // 如果包含非數字字符，顯示錯誤提示並清空輸入框
                if (/[^0-9.]/.test(rawValue)) {
                    com.tist.util.ModalDialog.confirm("提示訊息", "僅能輸入數字，請勿輸入英文、注音和特殊符號。"); // 顯示提示
                    $field.val(''); // 清空輸入框
                    return false; // 阻止表單提交
                }

                $field.val(rawValue); // 設置為純數字格式
            });
        });
    }
};

/**
 * 地址欄位處理
 *
 * @author Franky
 */
com.tist.util.AddressHelper = function (configs, action) {
    var instance = this;
    var cache = {};
    var defaultConfigs = {
        city: {
            target: ".tist-city-combo",
            tip: "請選擇縣市",
            next: ".tist-town-combo",
            search: "parentId"
        },
        town: {
            target: ".tist-town-combo",
            tip: "請選擇鄉鎮",
            next: ".tist-village-combo",
            search: "parentId"
        },
        village: {
            target: ".tist-village-combo",
            tip: "請選擇村里",
            search: "parentId"
        }
    };
    this.configs = $.extend(defaultConfigs, configs);
    this.action = action ? action : "/admin/country-code/query";

    this.init = function () {
        var configs = this.configs;
        $(["city", "town", "village"]).each(function () {
            if (configs[this]) {
                instance.initAddressCombos(configs[this]);
            }
        });

        if (configs["city"]) {
            $(configs["city"].target).each(function () {
                var combo = this;
                $(document).queue("query", function () {
                    combo._helper.queryData.call(combo, null, function () {
                        $(document).dequeue("query");
                    });
                });
            });
            $(document).dequeue("query");
        }
    };

    this.queryData = function (element, callback) {
        var combo = this;
        var opts = combo.options;
        var config = this._config;
        opts.length = 1;
        var data = {};
        var code = "";
        if (null != element && typeof element !== "undefined") {
            if (element.value === "") {
                if (typeof combo._config.next !== "undefined") {
                    combo._helper.triggerNext.call(combo);
                }
                return;
            }
            data[config.search] = element.value;
            code = element.value;
        }

        var renderOptions = function (result) {
            $(result).each(function () {
                opts.add(new Option(this.name, this.id));
                if (this.id === combo._default) {
                    opts[opts.length - 1].selected = true;
                }
            });

            if (typeof combo._config.next !== "undefined") {
                combo._helper.triggerNext.call(combo);
            }
            if (callback) {
                callback.call(combo);
            }
        };
        if (cache[code]) {
            renderOptions(cache[code]);
        } else {
            $.post(com.tist.BASE_URL + instance.action, data, function (result) {
                cache[code] = result;
                renderOptions(cache[code]);
            }, "json");
        }
    };

    this.triggerNext = function () {
        if (typeof this._config.next === "undefined") {
            return;
        }
        var source = this;
        var nextCombo = $(this).parent().parent().find(this._config.next);
        if (nextCombo.length > 0) {
            nextCombo.each(function () {
                var combo = this;
                combo._helper.queryData.call(combo, source);
            });
        }
    };

    this.initAddressCombos = function (config) {
        var combos = $(config.target);
        combos.each(function () {
            this._config = config;
            this._helper = instance;
            var opts = this.options;
            if (opts.length > 0) {
                this._default = opts[0].value;
            }
            opts.length = 0;
            opts.add(new Option(config.tip, ""));
        });

        if (typeof config.next !== "undefined") {
            combos.change(function () {
                this._helper.triggerNext.call(this, this);
            });
        }
    };
};

/**
 * 鄉鎮市區與村里二階下拉選單，目前只能用在3層，Todo 待調整
 * .parent().parent().parent()
 * select -> 1.div -> 2.td -> 3.tr
 */
com.tist.util.TownAndVillageHelper = function () {
    var instance = this;
    var towns;
    var cache = {
        "": []
    };

    var townAction = "/admin/country-code/taipei-towns";
    var villageAction = "/admin/country-code/taipei-villages";

    var renderOptions = function (combo, data, tip) {
        var opts = combo.options;
        opts.length = 0;
        if (tip) {
            opts.add(new Option(tip, ""));
        }
        $(data).each(function (i, apply) {
            opts.add(new Option(apply.name, apply.id));
            if (combo._default === apply.id) {
                opts.selectedIndex = opts.length - 1;
            }
        });
        if (opts.selectedIndex > 0) {
            $(combo).change();
        }

    };

    this.init = function () {
        var townCombos = $(".tist-taipei-town-combo");
        var villageCombos = $(".tist-taipei-village-combo");
        if (villageCombos.length > 0) {
            villageCombos.each(function (i, element) {
                element._default = $(element).val();
            })
        }
        if (townCombos.length > 0) {
            townCombos.change(function (evt) {
                var villageCombo = $(this).parent().parent().parent().find(".tist-taipei-village-combo");
                var townId = $(this).val();
                if (cache[townId]) {
                    renderOptions(villageCombo[0], cache[townId], "請選擇村里");
                } else {
                    var url = com.tist.BASE_URL + villageAction;
                    $.post(url, {
                        townId: townId
                    }, function (data) {
                        cache[townId] = data;
                        renderOptions(villageCombo[0], cache[townId], "請選擇村里");
                    });
                }
            });

            var url = com.tist.BASE_URL + townAction;
            $.post(url, function (data) {
                towns = data;
                townCombos.each(function (i, element) {
                    element._default = $(element).val();
                    if (towns.length > 1) {
                        renderOptions(element, towns, "請選擇鄉鎮市區");
                    } else {
                        renderOptions(element, towns, null);
                    }
                });
            });

            // option預設有值就直接執行一次ajax
            townCombos.each(function (i, element) {
                if ($(element).val()) {
                    var villageCombo = $(this).parent().parent().parent().find(".tist-taipei-village-combo");
                    var townId = $(element).val();
                    if (cache[townId]) {
                        renderOptions(villageCombo[0], cache[townId], "請選擇村里");
                    } else {
                        var url = com.tist.BASE_URL + villageAction;
                        $.post(url, {
                            townId: townId
                        }, function (data) {
                            cache[townId] = data;
                            renderOptions(villageCombo[0], cache[townId], "請選擇村里");
                        });
                    }
                }
            });
        }
    };
};

/**
 * 單位與人員二階下拉選單
 *
 * @author Franky
 */
com.tist.util.PublicServantHelper = function () {
    var instance = this;
    var departments;
    var cache = {
        "": []
    };
    var departmentAction = "/admin/public-servant/departments";
    var employeeAction = "/admin/public-servant/employee";

    var renderOptions = function (combo, data, tip) {
        var opts = combo.options;
        opts.length = 0;
        opts.add(new Option(tip, ""));
        $(data).each(function (i, depart) {
            opts.add(new Option(depart.name, depart.id));
            if (combo._default == depart.id) {
                opts.selectedIndex = opts.length - 1;
            }
        });
        if (opts.selectedIndex > 0) {
            $(combo).change();
        }

    };

    this.init = function () {
        var departCombos = $(".tist-department-combo");
        var employeeCombos = $(".tist-employee-combo");
        if (employeeCombos.length > 0) {
            employeeCombos.each(function (i, element) {
                element._default = $(element).val();
            })
        }
        if (departCombos.length > 0) {
            departCombos.change(function (evt) {
                var employeeCombo = $(this).parent().parent().find(".tist-employee-combo");
                var departmentId = $(this).val();
                if (cache[departmentId]) {
                    renderOptions(employeeCombo[0], cache[departmentId], "請選擇人員");
                } else {
                    var url = com.tist.BASE_URL + employeeAction;
                    $.post(url, {
                        departmentId: departmentId
                    }, function (data) {
                        cache[departmentId] = data;
                        renderOptions(employeeCombo[0], cache[departmentId], "請選擇人員");
                    });
                }
            });

            var url = com.tist.BASE_URL + departmentAction;
            $.getJSON(url, function (data) {
                departments = data;
                departCombos.each(function (i, element) {
                    element._default = $(element).val();
                    renderOptions(element, departments, "請選擇單位");
                });
            });
        }
    };
};

/**
 * 系統參數通用二階下拉選單
 */
com.tist.util.Select2LevelHelper = function () {
    let instance = this;
    let cache = {
        "": []
    };
    let level2Action = "/admin/sys-config/get-sub-categories";
    let renderOptions = function (combo, data, tip, isFromSelect1) {
        let opts = combo.options;
        opts.length = 0;
        if (!isFromSelect1) {
            opts.add(new Option(tip, ""));
        }
        $.each(data, function (key, value) {
            opts.add(new Option(value, key));
            if (combo._default === key) {
                opts.selectedIndex = opts.length - 1;
            }
        });
        if (opts.selectedIndex > 0) {
            $(combo).change();
        }
    };

    this.init = function () {
        let level1Combos = $('.tist-select-2level-1');
        let level2Combos = $('.tist-select-2level-2');
        if (level2Combos.length > 0) {
            level2Combos.each(function (i, element) {
                element._default = $(element).val();
            })
        }
        if (level1Combos.length > 0) {
            level1Combos.change(function (evt) {
                let level2Combo = $(this).parent().parent().find(".tist-select-2level-2");
                let level1Id = $(this).val();
                if (cache[level1Id]) {
                    renderOptions(level2Combo[0], cache[level1Id], "請選擇", false);
                } else {
                    let url = com.tist.BASE_URL + level2Action;
                    $.post(url, {
                        id: level1Id
                    }, function (data) {
                        cache[level1Id] = data;
                        renderOptions(level2Combo[0], cache[level1Id], "請選擇", false);
                    });
                }
            });

            level1Combos.each(function (i, element) {
                element._default = $(element).val();
                let level1ComboData = {};
                $(element).find('option').each(function () {
                    let value = $(this).val();
                    level1ComboData[value] = $(this).text();
                })
                renderOptions(element, level1ComboData, "請選擇", true);
            });
        }
    };
};

/**
 * 戶政小幫手
 *
 * @author Franky
 */
com.tist.util.HouseholdHelper = function () {
    this.init = function () {
        $(".btn-household").click(function () {
            var personId = $(this).parent().prev(":text").val();
            if (personId.length != 10) {
                return;
            }
            var button = this;
            $(button).prop("disabled", true);
            var url = com.tist.BASE_URL + "/admin/household/query";
            $.post(url, {
                personId: personId
            }, function (result) {
                $(button).prop("disabled", false);
                if (result.personId == personId) {
                    var birthday = new Date(result.birthday);
                    if ($("input[name='appPerson.name']").length > 0) {
                        $("input[name='appPerson.name']").val(result.name);
                        $("input[name='appPerson.birthday']").val(birthday.toEeemmdd());
                        $("select[name='appPerson.zapTown.id']")[0]._default = result.zapTown.id;
                        $("select[name='appPerson.zapVill.id']")[0]._default = result.zapVill.id;
                        $("input[name='appPerson.zapTown.id']").val(result.zapTown.id);
                        $("input[name='appPerson.zapVill.id']").val(result.zapVill.id);
                        $("input[name='appPerson.zapLin']").val(result.zapLin);
                        $("input[name='appPerson.zapAddr']").val(result.zapAddr);
                        $("select[name='appPerson.zapCity.id']").val(result.zapCity.id).change();
                        $("input[name='appPerson.zapCity.id']").val(result.zapCity.id);
                        if ((result.gender) == '男') {
                            $("label[value='男']").addClass('active');
                            $("input[value='男']").attr('checked', true);
                        } else {
                            $("label[value='女']").addClass('active');
                            $("input[value='女']").attr('checked', true);
                        }
                    }
                    if ($("input[name='socPsns[0].cname']").length > 0) {
                        $("input[name='socPsns[0].cname']").val(result.name);
                        $("input[name='socPsns[0].birthday']").val(birthday.toEeemmdd());
                        $("input[name='houseNo']").val(result.houseNo);
                        $("input[name='zapLin']").val(result.zapLin);
                        $("input[name='zapAddr']").val(result.zapAddr);
                        $("select[name='zapTown']")[0]._default = result.zapTown.code;
                        $("select[name='zapVill']")[0]._default = result.zapVill.code;
                        $("select[name='zapCity']").val(result.zapCity.code).change();
                        if ((result.gender) == '男') {
                            $("label[value='男']").addClass('active');
                            $("input[value='男']").attr('checked', true);
                        } else {
                            $("label[value='女']").addClass('active');
                            $("input[value='女']").attr('checked', true);
                        }
                    }
                }
            }, "json");

        });
    };

};

$(function () {
    jQuery.ajaxSettings.traditional = true;
    com.tist.util.CrudHelper.init();

    let addressHelper = new com.tist.util.AddressHelper();
    addressHelper.init();

    let taipeiAddressHelper = new com.tist.util.AddressHelper({
        city: {
            target: ".tist-city-combo-taipei-address",
            tip: "請選擇縣市",
            next: ".tist-town-combo-taipei-address",
            search: "parentId"
        },
        town: {
            target: ".tist-town-combo-taipei-address",
            tip: "請選擇鄉鎮",
            next: ".tist-village-combo-taipei-address",
            search: "parentId"
        },
        village: {
            target: ".tist-village-combo-taipei-address",
            tip: "請選擇村里",
            search: "parentId"
        }
    }, "/admin/country-code/queryTaipeiCity");
    taipeiAddressHelper.init()

    let publicServantHelper = new com.tist.util.PublicServantHelper();
    publicServantHelper.init();

    let householdHelper = new com.tist.util.HouseholdHelper();
    householdHelper.init();

    let select2LevelHelper = new com.tist.util.Select2LevelHelper();
    select2LevelHelper.init();

    let townAndVillageHelper = new com.tist.util.TownAndVillageHelper();
    townAndVillageHelper.init();

    $(".money-field").each(function () {
        $(this).addClass("form-control"); // 確保千分位樣式在 DOM 加載後立即應用
    });
});

com.tist.util.Ajax = {
    get: function (url, callback) {
        com.tist.util.LoadSpinner.show();
        $.getJSON(url, callback);
    },
    post: function (url, data, callback) {
        com.tist.util.LoadSpinner.show();
        $.post(url, data, callback);
    }
}

com.tist.util.LoadSpinner = {
    originalBodyPadding: null,
    create: function () {
        var srcPath = com.tist.BASE_URL + "/css/images/ajax-loader.gif";
        $('body').append('<div class="modal fade load-spinner" id="load-spinner"></div>');
        var spinnerModal = $('#load-spinner');
        spinnerModal.append('<div class="modal-dialog modal-dialog-centered modal-dialog-scrollable"></div>');
        $('#load-spinner .modal-dialog').append('<div class="modal-content"></div>');
        spinnerModal.find('.modal-content').append('<div class="modal-body d-flex justify-content-center"></div>');
        spinnerModal.find('.modal-body').append('<img src="' + srcPath + '" id="spinner-gif" alt="loading..." />');
    },
    show: function () {
        if (!this.originalBodyPadding && document.body.style.paddingRight === '') {
            this.originalBodyPadding = document.body.style.paddingRight || '';
        }
        if ($('#load-spinner').length === 0) {
            this.create();
            $('#load-spinner').modal({backdrop: 'static'}).modal('show');
        }
    },
    hide: function () {
        var dialog = $('#load-spinner');
        if (Boolean(dialog[0])) {
            $(dialog).modal('hide');
            $(dialog).remove();
            $('.modal-backdrop').remove();
            $(document.body).removeClass('modal-open');
            $(document.body).css('padding-right', this.originalBodyPadding);
        }
    }
}

/**
 * 表單清空，依需求可擴充選擇
 * @param plusSelector 額外追加元素
 */
function clearForm(plusSelector = '') {
    const baseSelector = 'input[type="text"], textarea, select:not(.page-size)';
    const selector = plusSelector ? `${baseSelector}, ${plusSelector}` : baseSelector;
    document
        .querySelectorAll(selector)
        .forEach(el => el.value = '');

    // 清空 radio button
    document.querySelectorAll('input[type="radio"]').forEach(el => el.checked = false);
}

/**
 * <p>自動儲存功能</p>
 * <p>注意事項<p/>
 * <ul>
 *     <li>五分鐘暫存之表單需使有 POST方法</li>
 *     <li>新增即為草稿</li>
 * </ul>
 *
 * @param formId 自訂表單Id
 * @param confirmExecution 依條件是否要執行
 * @param postUrl 儲存API，不填預設表單中的action屬性值
 */
com.tist.util.AutoTempUpdate = function (formId, confirmExecution, postUrl) {
    let idleTime = 0; // 計算閒置時間
    if (!confirmExecution) { // 是否確定執行
        return;
    }
    setInterval(function () {
        idleTime++; // 每分鐘計一次
        if (idleTime >= 30) return // 閒置超過30分鐘就不送暫存
        if (idleTime % 10 === 0 && idleTime !== 0) { // 每10分鐘送一次暫存
            let myForm = $(`#${formId}`)
            let url = postUrl || myForm.attr("action");
            if (url === undefined) return
            let myFormData = myForm.serialize()
            tempAutoSave(url, myFormData)
        }
    }, 60 * 1000);
}

function tempAutoSave(url, data) {
    let $saveStatus = $('<div id="saveStatus"></div>').css({
        position: 'fixed',
        top: '15%',
        left: '50%',
        transform: 'translate(-50%, -50%)',
        backgroundColor: 'rgba(0, 0, 0, 0.8)',
        color: 'white',
        padding: '15px 20px',
        borderRadius: '8px',
        fontSize: '16px',
        display: 'none', // 預設隱藏
        zIndex: 9999
    }).appendTo('body');

    $saveStatus.text('自動儲存中...').css('background-color', 'orange').fadeIn();
    $.ajax({
        url: com.tist.BASE_URL + url,
        type: 'POST',
        async: true,
        data: data,
        success: function (response) {
            if (response) {
                $saveStatus.text('自動儲存成功').css('background-color', 'green');
                setTimeout(() => $saveStatus.fadeOut(), 2000); // 2 秒後隱藏
            } else {
                $saveStatus.text('自動暫存失敗').css('background-color', 'red');
                setTimeout(() => $saveStatus.fadeOut(), 2000); // 2 秒後隱藏
            }
        },
        error: function () {
            $saveStatus.text('自動暫存失敗').css('background-color', 'red');
            setTimeout(() => $saveStatus.fadeOut(), 2000); // 2 秒後隱藏
        }
    });
}

/**
 * 附件上傳時觸發的驗證
 * @param inputElement this
 * @param validExtensions 僅允許那些副檔名
 * @param maxFileSize 允許的最大上限
 * Freemarker範例：
 * <@tist.multiFile path="main.attaches"
 * attributes='onchange="validateFileInput(this, [\'jpg\', \'jpeg\', \'png\'], 10 * 1024 * 1024)"' />
 */
function validateFileInput(inputElement, validExtensions, maxFileSize) {
    const files = inputElement.files;
    const fileList = Array.from(files);
    const extPattern = new RegExp(`\\.(${validExtensions.join('|')})$`, 'i');

    for (const file of fileList) {
        const fileName = file.name;
        const fileSize = file.size;
        const fileSizeMB = (fileSize / 1024 / 1024).toFixed(2); // 顯示兩位小數的MB大小

        // 檢查副檔名
        if (!extPattern.test(fileName)) {
            com.tist.util.AlertDialog.confirm("提示訊息", `請上傳 ${validExtensions.join('、')} 格式的檔案`);
            inputElement.value = ''; // 清空
            return false;
        }

        // 檢查大小
        if (fileSize > maxFileSize) {
            const maxMB = (maxFileSize / 1024 / 1024).toFixed(2);
            com.tist.util.AlertDialog.confirm("提示訊息", `檔案 "${fileName}" 太大 (${fileSizeMB}MB)，上限為 ${maxMB}MB`);
            inputElement.value = ''; // 清空
            return false;
        }
    }

    return true; // 通過驗證
}

/**
 * 匯出報表基礎Function
 * @param url GET Method API，只透過簡單的Path Variable當條件
 * @param fileName 可指定下載後檔名，不使用則預設後端提供檔名
 */
function exportFile(url, fileName) {
    fetch(url)
        .then(res => {
            if (!res.ok) {
                return res.text().then(errorMessage => {
                    throw errorMessage;
                });
            }
            const contentDisposition = res.headers.get("Content-Disposition");
            // 方法沒輸入檔名，則使用後端輸入檔名
            if (!fileName && contentDisposition) {
                // 先抓 filename*=utf-8'' 檔名（最常見、支援 UTF-8）
                let filenameMatch = contentDisposition.match(/filename\*=\s*utf-8''([^;\n]*)/i);
                if (filenameMatch && filenameMatch.length > 1) {
                    fileName = decodeURIComponent(filenameMatch[1]);
                }

                // fallback 抓 filename="xxx"
                if (!fileName) {
                    filenameMatch = contentDisposition.match(/filename\s*=\s*"([^"]+)"/i);
                    if (filenameMatch && filenameMatch.length > 1) {
                        fileName = decodeURIComponent(filenameMatch[1]);
                    }
                }
            }

            // 若還是抓不到 filename，就丟錯（不使用預設名）
            if (!fileName) {
                throw "未提供匯出檔案名稱，請聯絡系統管理員。";
            }

            return res.blob().then(blob => ({blob, fileName}));
        })
        .then(({blob, fileName}) => {
            const url = URL.createObjectURL(blob);
            const a = document.createElement("a");
            a.href = url;
            a.download = fileName; // 實際檔名
            a.click();
            URL.revokeObjectURL(url); // 回收 URL
        })
        .catch(errorMessage => {
            com.tist.util.AlertDialog.confirm('錯誤訊息', errorMessage);
        });
}

/**
 * 匯出報表基礎Function
 * @param url GET Method API，只透過簡單的Path Variable當條件
 * @param fileName 可指定下載後檔名，不使用則預設後端提供檔名
 */
function exportFile2(url, fileName) {
    url = com.tist.BASE_URL + url
    fetch(url)
        .then(res => {
            if (!res.ok) {
                return res.text().then(errorMessage => {
                    throw errorMessage;
                });
            }
            const contentDisposition = res.headers.get("Content-Disposition");
            // 方法沒輸入檔名，則使用後端輸入檔名
            if (!fileName && contentDisposition) {
                // 先抓 filename*=utf-8'' 檔名（最常見、支援 UTF-8）
                let filenameMatch = contentDisposition.match(/filename\*=\s*utf-8''([^;\n]*)/i);
                if (filenameMatch && filenameMatch.length > 1) {
                    fileName = decodeURIComponent(filenameMatch[1]);
                }

                // fallback 抓 filename="xxx"
                if (!fileName) {
                    filenameMatch = contentDisposition.match(/filename\s*=\s*"([^"]+)"/i);
                    if (filenameMatch && filenameMatch.length > 1) {
                        fileName = decodeURIComponent(filenameMatch[1]);
                    }
                }
            }

            // 若還是抓不到 filename，就丟錯（不使用預設名）
            if (!fileName) {
                throw "未提供匯出檔案名稱，請聯絡系統管理員。";
            }

            return res.blob().then(blob => ({blob, fileName}));
        })
        .then(({blob, fileName}) => {
            const url = URL.createObjectURL(blob);
            const a = document.createElement("a");
            a.href = url;
            a.download = fileName; // 實際檔名
            a.click();
            URL.revokeObjectURL(url); // 回收 URL
        })
        .catch(errorMessage => {
            com.tist.util.AlertDialog.confirm('錯誤訊息', errorMessage);
        });
}

/**
 * 匯出勾選報表 Function (POST)
 * @param url 匯出 API 路徑（POST）
 * @param fileName 可指定下載後檔名，不指定則使用後端提供檔名
 */
function exportSelectedFile2(url, fileName) {
    const selectedIds = [];
    document.querySelectorAll('.checkbox-group:checked').forEach(chk => {
        selectedIds.push(chk.value);
    });

    if (selectedIds.length === 0) {
        com.tist.util.AlertDialog.confirm('提示', '請至少勾選一筆資料！');
        return;
    }

    const csrfInput = document.querySelector('input[name="_csrf"]');
    const csrfToken = csrfInput ? csrfInput.value : null;
    const fullUrl = com.tist.BASE_URL + url;

    fetch(fullUrl, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
            ...(csrfToken ? { 'X-CSRF-TOKEN': csrfToken } : {})
        },
        body: new URLSearchParams({ ids: selectedIds.join(',') })
    })
        .then(res => {
            if (!res.ok) {
                return res.text().then(errorMessage => {
                    throw errorMessage;
                });
            }

            const contentDisposition = res.headers.get("Content-Disposition");
            if (!fileName && contentDisposition) {
                // 嘗試解析 UTF-8 檔名
                let filenameMatch = contentDisposition.match(/filename\*=\s*utf-8''([^;\n]*)/i);
                if (filenameMatch && filenameMatch.length > 1) {
                    fileName = decodeURIComponent(filenameMatch[1]);
                }

                // fallback: filename="xxx"
                if (!fileName) {
                    filenameMatch = contentDisposition.match(/filename\s*=\s*"([^"]+)"/i);
                    if (filenameMatch && filenameMatch.length > 1) {
                        fileName = decodeURIComponent(filenameMatch[1]);
                    }
                }
            }

            if (!fileName) {
                throw "未提供匯出檔案名稱，請聯絡系統管理員。";
            }

            return res.blob().then(blob => ({ blob, fileName }));
        })
        .then(({ blob, fileName }) => {
            const downloadUrl = URL.createObjectURL(blob);
            const a = document.createElement("a");
            a.href = downloadUrl;
            a.download = fileName;
            a.click();
            URL.revokeObjectURL(downloadUrl);
        })
        .catch(errorMessage => {
            com.tist.util.AlertDialog.confirm('錯誤訊息', errorMessage);
        });
}

/**
 * 匯出勾選報表 (POST JSON, 回傳 ZIP)
 * 用於批次匯出核定表等需要 application/json 傳送的情境
 * @param url 匯出 API 路徑
 * @param fileName 下載檔名 (預設：核定表批次匯出.zip)
 */
function exportSelectedFileJsonZip(url, fileName) {
    const selectedIds = [];
    document.querySelectorAll('.checkbox-group:checked').forEach(chk => {
        selectedIds.push(chk.value);
    });

    if (selectedIds.length === 0) {
        com.tist.util.AlertDialog.confirm('提示', '請至少勾選一筆資料！');
        return;
    }

    const csrfInput = document.querySelector('input[name="_csrf"]');
    const csrfToken = csrfInput ? csrfInput.value : null;
    const fullUrl = com.tist.BASE_URL + url;

    console.log("▶ 開始批次匯出，送出筆數：", selectedIds.length);

    fetch(fullUrl, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json', // 用 JSON 格式
            'X-CSRF-TOKEN': csrfToken
        },
        body: JSON.stringify(selectedIds)
    }).then(response => {
        if (!response.ok) throw new Error("匯出失敗：" + response.statusText);
        return response.blob();
    }).then(blob => {
        const downloadUrl = window.URL.createObjectURL(blob);
        const a = document.createElement("a");
        a.href = downloadUrl;
        a.download = fileName || "批次匯出核定表.zip";
        document.body.appendChild(a);
        a.click();
        a.remove();
        window.URL.revokeObjectURL(downloadUrl);
        console.log("✔ 批次匯出完成");
    }).catch(err => {
        console.error("✘ 匯出發生錯誤：", err);
        com.tist.util.AlertDialog.alert('錯誤', '批次匯出核定表失敗，請稍後再試。\n' + err.message);
    });
}

/**
 * 匯出勾選報表 (POST JSON, 回傳 ZIP)
 * 用於批次匯出核定表等需要 application/json 傳送的情境
 * @param url 匯出 API 路徑
 * @param fileName 下載檔名 (預設：核定表批次匯出.zip)
 */
function exportSelectedFileJsonZip2(url, fileName) {
    const selectedIds = [];
    document.querySelectorAll('.checkbox-group:checked').forEach(chk => {
        selectedIds.push(chk.value);
    });

    if (selectedIds.length === 0) {
        com.tist.util.AlertDialog.confirm('提示', '請至少勾選一筆資料！');
        return;
    }

    const csrfInput = document.querySelector('input[name="_csrf"]');
    const csrfToken = csrfInput ? csrfInput.value : null;
    const fullUrl = com.tist.BASE_URL + url;

    console.log("▶ 開始批次匯出，送出筆數：", selectedIds.length);

    fetch(fullUrl, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json', // 用 JSON 格式
            'X-CSRF-TOKEN': csrfToken
        },
        body: JSON.stringify(selectedIds)
    }).then(response => {
        if (!response.ok) throw new Error("匯出失敗：" + response.statusText);
        return response.blob();
    }).then(blob => {
        const downloadUrl = window.URL.createObjectURL(blob);
        const a = document.createElement("a");
        a.href = downloadUrl;
        a.download = fileName || "批次匯出各表.zip";
        document.body.appendChild(a);
        a.click();
        a.remove();
        window.URL.revokeObjectURL(downloadUrl);
        console.log("✔ 批次匯出完成");
    }).catch(err => {
        console.error("✘ 匯出發生錯誤：", err);
        com.tist.util.AlertDialog.alert('錯誤', '批次匯出各表失敗，請稍後再試。\n' + err.message);
    });
}

/**
 * 全選 / 取消全選
 */
document.addEventListener("DOMContentLoaded", function () {
    const selectAll = document.getElementById("select-all");
    const checkboxes = document.querySelectorAll(".checkbox-group");

    if (selectAll) {
        selectAll.addEventListener("change", function () {
            checkboxes.forEach(chk => (chk.checked = selectAll.checked));
        });
    }
});

/**
 * 匯出報表基礎Function
 * @param url GET Method API，只透過簡單的Path Variable當條件
 * @param fileName 可指定下載後檔名，不使用則預設後端提供檔名
 */
function exportSearchFile(url, fileName, formId) {
    const formData = $(formId).serialize();
    fetch(url, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/x-www-form-urlencoded',
        },
        body: formData
    })
        .then(res => {
            if (!res.ok) {
                return res.text().then(errorMessage => {
                    throw errorMessage;
                });
            }
            const contentDisposition = res.headers.get("Content-Disposition");
            // 方法沒輸入檔名，則使用後端輸入檔名
            if (!fileName && contentDisposition) {
                // 先抓 filename*=utf-8'' 檔名（最常見、支援 UTF-8）
                let filenameMatch = contentDisposition.match(/filename\*=\s*utf-8''([^;\n]*)/i);
                if (filenameMatch && filenameMatch.length > 1) {
                    fileName = decodeURIComponent(filenameMatch[1]);
                }

                // fallback 抓 filename="xxx"
                if (!fileName) {
                    filenameMatch = contentDisposition.match(/filename\s*=\s*"([^"]+)"/i);
                    if (filenameMatch && filenameMatch.length > 1) {
                        fileName = decodeURIComponent(filenameMatch[1]);
                    }
                }
            }

            // 若還是抓不到 filename，就丟錯（不使用預設名）
            if (!fileName) {
                throw "未提供匯出檔案名稱，請聯絡系統管理員。";
            }

            return res.blob().then(blob => ({blob, fileName}));
        })
        .then(({blob, fileName}) => {
            const url = URL.createObjectURL(blob);
            const a = document.createElement("a");
            a.href = url;
            a.download = fileName; // 實際檔名
            a.click();
            URL.revokeObjectURL(url); // 回收 URL
        })
        .catch(errorMessage => {
            com.tist.util.AlertDialog.confirm('錯誤訊息', errorMessage);
        });
}

/**
 * 自製顯示Loading畫面，不使用原本提供的 com.tist.util.LoadSpinner
 * 在網速較慢情況下會影響body無法進行滾動Bug
 */
function showLoading() {
    let $mask = $('#loading-mask');
    let srcPath = com.tist.BASE_URL + "/images/ajax-loading.gif";

    // 如果還沒建立，才建立 DOM
    if ($mask.length === 0) {
        $mask = $(`
            <div id="loading-mask" style="
                display: flex;
                position: fixed;
                z-index: 9999;
                top: 0;
                left: 0;
                width: 100%;
                height: 100%;
                background-color: rgba(0, 0, 0, 0.5);
                flex-direction: column;
                align-items: center;
                justify-content: center;
                color: white;
                font-size: 20px;
                font-weight: bold;
                text-align: center;
            ">
                <img src="${srcPath}" alt="載入中..." style="
                    width: 64px; 
                    height: 64px; 
                    margin-bottom: 16px;
                    border-radius: 50%;
                    object-fit: cover;
                ">
                <div>載入中，請稍候...</div>
            </div>
        `);
        $('body').append($mask);
    }

    $mask.fadeIn(200);
}

/**
 * 關閉Loading畫面
 */
function hideLoading() {
    const $mask = $('#loading-mask');
    if ($mask.length > 0) {
        $mask.fadeOut(200, function () {
            $('body').css('overflow', '');
        });
    }
}

