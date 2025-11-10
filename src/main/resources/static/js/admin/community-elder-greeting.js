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
    checkOther('communityElderGreetingSituationType');
    checkOther('communityElderGreetingOralExpressionType');
    checkOther('communityElderGreetingInteractionType');
    checkOther('communityElderGreetingMentalType');
    if ($(`input[name="communityElderGreetingHealthTypes"][value="其他"]`).is(':checked')) {
        $(`input[name="communityElderGreetingHealthTypeOther"]`).prop('disabled', false);
    } else {
        $(`input[name="communityElderGreetingHealthTypeOther"]`).prop('disabled', true);
    }
    if ($(`input[name="communityElderGreetingLivingTypes"][value="其他"]`).is(':checked')) {
        $(`input[name="communityElderGreetingLivingTypeOther"]`).prop('disabled', false);
    } else {
        $(`input[name="communityElderGreetingLivingTypeOther"]`).prop('disabled', true);
    }

    $('input[name="communityElderGreetingSituationType"]').change(function () {
        checkOther('communityElderGreetingSituationType');
    });
    $('input[name="communityElderGreetingOralExpressionType"]').change(function () {
        checkOther('communityElderGreetingOralExpressionType');
    });
    $('input[name="communityElderGreetingInteractionType"]').change(function () {
        checkOther('communityElderGreetingInteractionType');
    });
    $('input[name="communityElderGreetingMentalType"]').change(function () {
        checkOther('communityElderGreetingMentalType');
    });
    $('input[name="communityElderGreetingHealthTypes"]').change(function () {
        if ($(`input[name="communityElderGreetingHealthTypes"][value="其他"]`).is(':checked')) {
            $(`input[name="communityElderGreetingHealthTypeOther"]`).prop('disabled', false);
        } else {
            $(`input[name="communityElderGreetingHealthTypeOther"]`).prop('disabled', true);
        }
    });
    $('input[name="communityElderGreetingLivingTypes"]').change(function () {
        if ($(`input[name="communityElderGreetingLivingTypes"][value="其他"]`).is(':checked')) {
            $(`input[name="communityElderGreetingLivingTypeOther"]`).prop('disabled', false);
        } else {
            $(`input[name="communityElderGreetingLivingTypeOther"]`).prop('disabled', true);
        }
    });
});