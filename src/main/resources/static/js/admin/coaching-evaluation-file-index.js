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
})
