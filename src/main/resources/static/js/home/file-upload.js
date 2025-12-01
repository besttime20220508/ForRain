$(function () {
    $('.file-exist').each(function () { // 修改頁面呈現 更換的按鈕
        $(this).siblings('span.btn-file').find('.fileupload-exists').show()
        $(this).siblings('span.btn-file').find('.fileupload-new').hide()
        if ($(this).siblings('span.btn-file').css('display') === 'none') { // 檢視畫面 隱藏刪除按鈕
            $(this).siblings('.fileupload-exists').hide()
        } else {
            $(this).siblings('.fileupload-exists').show()
        }
    });
    $('.file-exist-delete').on('click', function () { // 修改頁面 刪除用
        let inputName = $(this).siblings('input[id$=".deleted"]').attr('name')
        let spanFile = $(this).siblings('span.btn-file')
        if (inputName.indexOf('[') !== -1) { // 多檔
            $(this).siblings('button.delete-file').click()
            $(this).siblings('input[id$=".deleted"]').val("true");
        } else { // 單檔
            $(this).siblings('input[id$=".deleted"]').val("true");
            spanFile.find('.fileupload-exists').hide()
            spanFile.find('.fileupload-new').show()
            $(this).siblings('a').hide()
            $(this).hide()
        }
    })
    $('.fileupload-new').each(function () {
        let fileInput = $(this).siblings('input[type="file"]');

        fileInput.on('change', function () { // 修改/新增頁面 呈現按鈕
            let newFile = $(this).siblings('.fileupload-new')
            let exist = $(this).siblings('.fileupload-exists');
            let deleteButton = $(this).parent().siblings('button.fileupload-exists');

            if ($(this).val() !== "") {
                newFile.hide()
                exist.show();
                deleteButton.show();
            } else {
                newFile.show()
                exist.hide();
                deleteButton.hide();
            }
        });
    })
    $(document).on('change', '.image-file', function (event) { // 新增時顯示圖檔
        let file = event.target.files[0]
        if (file) {
            let reader = new FileReader()
            let img = $(this).parent().parent().siblings('div.image-div').find('img')
            reader.onload = function (e) {
                img.attr('src', e.target.result).show();
            };
            reader.readAsDataURL(file);
        }
        $(this).parent().parent().siblings('div.image-file-div').hide() // 更新時隱藏原檔案
        $(this).parent().parent().siblings('div.file-note').addClass('fileupload-exists')
    })

    $(document).on('click', 'button.btn-danger.fileupload-exists', function (event) {
        let fileUploadDiv = $(event.target).closest('.fileupload');
        let moreFileButton = fileUploadDiv.siblings('button.tist-more-file'); // 檔案情況
        if (moreFileButton.length > 0) {
            fileUploadDiv.hide()
        }
    })
})