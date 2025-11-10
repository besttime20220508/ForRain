$(function () {
    [
        ['isBought', 'buyDate'],
        ['isScrapped', 'agreeScrapDate']
    ].forEach(([formName, toName]) => initToggleRequired(formName, toName))
});

/**
 * Radio Button切換時，日期欄位是否必填
 */
function initToggleRequired(formName, toName) {
    const $radioButton = $(`input[name="${formName}"]`);
    const $dateInput = $(`input[name="${toName}"]`);
    const $dateLabel = $(`label[for="${toName}"]`);

    function toggleRequired() {
        const selectedValue = $radioButton.filter(':checked').val();
        if (selectedValue === 'true') {
            $dateInput.attr('required', true);
            $dateLabel.addClass('required');
        } else {
            $dateInput.val('');
            $dateInput.attr('required', false);
            $dateLabel.removeClass('required');
        }
    }

    toggleRequired();
    $radioButton.on('change', toggleRequired);
}