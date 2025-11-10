$(function () {
    $('#edit-button').on('click', function () {
        $('#ce-form').find('input, select, textarea').prop('disabled', false);
        $('.reset-button').prop('disabled', false)
        $('#edit-button').hide()
        $('#export-button').hide()
        $('#update-button').show()
        $('input[name="bType"]').trigger('change')
    })

    $('#ce-form select').on('change', total)
    $('.reset-button').on('click', function () {
        $('input[name="bType"]').prop('checked', false).trigger('change');
    })
    $('input[name="bType"]').on('change', function () {
        let type = $('input[name="bType"]:checked').val()
        $('.b2, .b3, .b4').prop('disabled', false)
        $('.b2n, .b3n, .b4n').prop('readonly', false)
        
        if ($('.b2n').val() === "未辦理餐飲服務") {
            $('.b2n').val("")
        }
        if ($('.b3n').val() === "未辦理問安服務") {
            $('.b3n').val("")
        }
        if ($('.b4n').val() === "未辦理關懷訪視") {
            $('.b4n').val("")
        }

        if (type === "餐飲服務") {
            $('select.b2').val('')
            $('input.b2').val('')
            $('.b2').prop('disabled', true)
            $('.b2n').prop('readonly', true).val("未辦理餐飲服務")
        } else if (type === "問安服務") {
            $('.b3').prop('disabled', true)
            $('select.b3').val('')
            $('input.b3').val('')
            $('.b3n').prop('readonly', true).val("未辦理問安服務")
        } else if (type === "關懷訪視") {
            $('.b4').prop('disabled', true)
            $('select.b4').val('')
            $('input.b4').val('')
            $('.b4n').prop('readonly', true).val("未辦理關懷訪視")
        }
        total()
    })
})

function total() {
    let aTotal = 0
    let bTotal = 0
    let cTotal = 0
    let dTotal = 0
    $('#ce-form select').each(function () {
        let num = Number($(this).val())
        if ($(this).hasClass('a-zone')) {
            aTotal += num
        }
        if ($(this).hasClass('b-zone')) {
            bTotal += num
        }
        if ($(this).hasClass('c-zone')) {
            cTotal += num
        }
        if ($(this).hasClass('d-zone')) {
            dTotal += num
        }
    })
    let type = $('input[name="bType"]:checked').val();
    if (type !== undefined) {
        bTotal = Math.round(Math.round((bTotal * 33 / 28) * 10) / 10)
    }
    let total = aTotal + bTotal + cTotal + dTotal
    $('.a-total').text(aTotal)
    $('#aScore').val(aTotal)
    $('.b-total').text(bTotal)
    $('#bScore').val(bTotal)
    $('.c-total').text(cTotal)
    $('#cScore').val(cTotal)
    $('.d-total').text(dTotal)
    $('#dScore').val(dTotal)
    $('.total-score').text(total)
    $('#score').val(total)
}

function exportReport(url) {
    window.location.href = com.tist.BASE_URL + url
}