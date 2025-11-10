$(function () {
    let moreFile = $(".more-file");

    $(moreFile).each(function () {
        let fileTemplate = $(this).prev("div.fileupload").clone(true);
        let hidden = fileTemplate.find("input[type=hidden]");
        if (hidden.length > 0) {
            hidden.remove();
            fileTemplate.find(".img-responsive").parent().remove();
        } else {
            $(this).prev("div.fileupload").remove();
        }

        $(this).click(function () {
            let newFile = fileTemplate.clone(true)
            newFile.find("a").first().hide()
            $(this).before(newFile)
            if ($(this).prev("div.fileupload").length > 0) {
                $(this).parent().find("div.fileupload").each(function (index) {
                    $("input[name]", this).each(function () {
                        let name = $(this).attr("name");
                        let newName = name.replace(/([^\[]+)(\[\d*\])(.+)/, "$1[" + index + "]$3");
                        $(this).attr({
                            name: newName
                        });
                    });
                    $("select[name]", this).each(function () {
                        let newName = "fileTitles[" + index + "]";
                        $(this).attr({
                            name: newName
                        });

                    });
                });
            }
        });
    });

    $(document).on('click', 'button.btn-danger.fileupload-exists', function (event) {
        let fileUploadDiv = $(event.target).closest('.fileupload');
        let moreFileButton = fileUploadDiv.siblings('button.more-file');
        if (moreFileButton.length > 0) {
            fileUploadDiv.hide()
        }
    })

    let model = $('#renameModal')

    model.on('show.bs.modal', function (event) {
        let button = $(event.relatedTarget);
        let fileId = button.data('file-id')
        let fileName = button.data('file-name').split('.')[0]

        let modal = $(this)
        modal.find('input[name="id"]').val(fileId);
        modal.find('input[name="name"]').val(fileName);

        modal.removeAttr('inert');
    });

    model.on('hide.bs.modal', function () {
        $(this).attr('inert', 'true');
    });

    $("#renameForm").on("submit", function (event) {
        let fileName = $("#name").val()
        let invalidChars = /[\\\/:*?"<>|]/
        let errorMessage = $("#errorMessage")

        if (fileName === "") {
            errorMessage.text("檔案名稱不能為空");
            errorMessage.show()
            event.preventDefault()
        } else if (invalidChars.test(fileName)) {
            errorMessage.text("檔案名稱不能包含 \\ / : * ? \" < > | 等字符")
            errorMessage.show()
            event.preventDefault()
        } else {
            errorMessage.hide()
        }
    });

    // 定義允許的檔案類型
    const allowedFileTypes = ['pdf', 'doc', 'docx', 'odt','xls', 'xlsx', 'ods', 'jpg', 'jpeg', 'png', 'gif'];

    $("#addForm").on("submit", function (event) {
        $("input[type='file']").each(function (e) {
            let select = $(`select[name="fileTitles[${e}]"]`)
            if (this.files.length !== 0) {
                if (select.val() === "") {
                    com.tist.util.AlertDialog.confirm('提示訊息', '請選擇附件類型');
                    event.preventDefault()
                    return false
                }

                // 檢查檔案類型
                let fileName = this.files[0].name;
                let extension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase().trim();
                
                if (!allowedFileTypes.includes(extension)) {
                    com.tist.util.AlertDialog.confirm('提示訊息', 
                        `不支援的檔案類型: .${extension}\n允許的類型: ${allowedFileTypes.join(', ')}`);
                    event.preventDefault();
                    return false;
                }
            }
        })
    })
});

