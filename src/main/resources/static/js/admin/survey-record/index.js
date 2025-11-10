let surveyRecordId = "";

function getStations(id) {
    surveyRecordId = id;
    let $modal = $('#modal');
    let $tbody = $modal.find('#modal-tbody');
    $tbody.empty();
    $.ajax({
        url: com.tist.BASE_URL + '/admin/survey-record/get-stations',
        type: "GET",
        success: function (response) {
            $.ajax({
                url: com.tist.BASE_URL + '/admin/survey-record/get-station/' + id,
                type: "GET",
                success: function (response1) {
                    let i = 0;
                    let rows = "";
                    response.forEach(station => {
                        i++;
                        rows += `
                        <tr>
                            <td>
                                <div class="form-check form-check-inline">
                                    <input type="radio" name="id" id="id_` + i + `" value="` + station.id + 
                                    `" class="form-check-input " aria-required="true" ` + (station.id == response1.id ? 'checked' : '') + `>
                                </div>
                            </td>
                            <td>` + station.serialNum + `</td>
                            <td>` + station.unitName + `</td>
                        </tr>
                        `;
                    })
                    $tbody.html(rows);
                    $modal.modal('show');
                }
            });
        }
    });
}

function getStationsByUnitName() {
    let $modal = $('#modal');
    let $tbody = $modal.find('#modal-tbody');
    $tbody.empty();
    let unitName = $('#unitName').val();
    $.ajax({
        url: com.tist.BASE_URL + '/admin/survey-record/get-stations-unit-name/' + unitName,
        type: "GET",
        success: function (response) {
            $.ajax({
                url: com.tist.BASE_URL + '/admin/survey-record/get-station/' + surveyRecordId,
                type: "GET",
                success: function (response1) {
                    let i = 0;
                    let rows = "";
                    response.forEach(station => {
                        i++;
                        rows += `
                        <tr>
                            <td>
                                <div class="form-check form-check-inline">
                                    <input type="radio" name="id" id="id_` + i + `" value="` + station.id + 
                                    `" class="form-check-input " aria-required="true" ` + (station.id == response1.id ? 'checked' : '') + `>
                                </div>
                            </td>
                            <td>` + station.serialNum + `</td>
                            <td>` + station.unitName + `</td>
                        </tr>
                        `;
                    })
                    $tbody.html(rows);
                    $modal.modal('show');
                }
            });
        }
    });
}

function saveStation() {
    var selectedValue = $('input[name="id"]:checked').val();
    $.ajax({
        url: com.tist.BASE_URL + '/admin/survey-record/save-station/' + surveyRecordId + '/' + selectedValue,
        type: "GET",
        success: function (response) {
            window.location.href = com.tist.BASE_URL + '/admin/survey-record';
        }
    });
}