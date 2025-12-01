$(function () {
    function handleCommunityPersonTypeChange() {
        let text = $('#communityPersonType').find(':selected').text();

        if (text === "專職") {
            $('.type-check').show()
            $('.full-worker').show();
            $('.full-worker input').prop('required', true).prop('disabled', false);

            $('.part-time-worker').hide();
            $('.part-hours').prop('required', false).prop('disabled', true);
        } else if (text === "兼職") {
            $('.type-check').show()
            $('.part-time-worker').show();
            $('.part-hours').prop('required', true).prop('disabled', false);

            $('.full-worker').hide();
            $('.full-worker input').prop('required', false).prop('disabled', true);
        } else {
            $('.type-check').hide()

            // $('.full-worker input, .part-time-worker input').prop('required', false).prop('disabled', true);
        }

        validatePartTimeCheckboxes();
    }

    function validatePartTimeCheckboxes() {
        let checkboxes = $('.part-time-worker input[type="checkbox"]');
        let firstCheckbox = checkboxes.first();
        let isChecked = checkboxes.is(":checked");

        if ($('.part-time-worker').is(':visible')) {
            firstCheckbox.prop('required', !isChecked);
        } else {
            checkboxes.prop('required', false);
        }
    }

    $('.part-time-worker input').on('change', validatePartTimeCheckboxes);

    $('#communityPersonType').on('change', handleCommunityPersonTypeChange);

    handleCommunityPersonTypeChange();
})