

$(function () {
    var isFirst = true;
    var checkLocationType = function () {
        var locationTypes = $(":input[name=locationTypes]");
        for (var i = 0; i < locationTypes.length; i++) {
            var locationType = locationTypes[i];
            if (locationType.value == '長青學苑') {
                $(":input[name=academyType1]").prop("disabled", !locationType.checked);
                $(":input[name=academyType2]").prop("disabled", !locationType.checked);
                $(":input[name=academyType1]").prop("required", locationType.checked);
                $(":input[name=academyType2]").prop("required", locationType.checked);
                if (locationType.checked) {
                    $("#labAcademyType").addClass("required");
                } else {
                    $("#labAcademyType").removeClass("required");
                }
            }
            if (!locationType.checked && !isFirst) {
                $(":input[name=academyType1]").val('');
                $(":input[name=academyType2]").val('');
            }
        }
        isFirst = false;
    }
    $(":input[name=locationTypes]").click(checkLocationType);
    checkLocationType();

    
    var exportFile = function () {
        var yyy = $(":input[name=yyy]");
        var url = "/admin/announcement/export/" + yyy.val();
    }

    CKEDITOR.replace('content');
});