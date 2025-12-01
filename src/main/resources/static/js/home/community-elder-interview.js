var otherArr = [];

var checkOther = function (inputName) {
    $(`input[name="${inputName}Other"]`).prop('disabled', true);
    for (var k in otherArr) {
        if ($(`input[name="${inputName}"][value="${otherArr[k]}"]`).is(':checked')) {
            $(`input[name="${inputName}Other"]`).prop('disabled', false);
        }
    }
};

$(function () {
    checkOther('communityElderInterviewHomeType');
    checkOther('communityElderInterviewAppearanceType');
    checkOther('communityElderInterviewAttentionType');
    checkOther('communityElderInterviewFeelingType');
    if ($(`input[name="communityElderInterviewServiceTypes"][value="其他"]`).is(':checked')) {
        $(`input[name="communityElderInterviewServiceTypeOther"]`).prop('disabled', false);
    } else {
        $(`input[name="communityElderInterviewServiceTypeOther"]`).prop('disabled', true);
    }

    $('input[name="communityElderInterviewHomeType"]').change(function () {
        checkOther('communityElderInterviewHomeType');
    });
    $('input[name="communityElderInterviewAppearanceType"]').change(function () {
        checkOther('communityElderInterviewAppearanceType');
    });
    $('input[name="communityElderInterviewAttentionType"]').change(function () {
        checkOther('communityElderInterviewAttentionType');
    });
    $('input[name="communityElderInterviewFeelingType"]').change(function () {
        checkOther('communityElderInterviewFeelingType');
    });
    $('input[name="communityElderInterviewServiceTypes"]').change(function () {
        if ($(`input[name="communityElderInterviewServiceTypes"][value="其他"]`).is(':checked')) {
            $(`input[name="communityElderInterviewServiceTypeOther"]`).prop('disabled', false);
        } else {
            $(`input[name="communityElderInterviewServiceTypeOther"]`).prop('disabled', true);
        }
    });
});