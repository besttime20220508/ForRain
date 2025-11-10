var addCommunityElderPhysiologyOtherIndex = 0;

var addCommunityElderPhysiologyOther = function () {
    addCommunityElderPhysiologyOtherIndex = addCommunityElderPhysiologyOtherIndex + 1;
    var tdHtml = `
        <td>
            <input type="text" id="communityElderPhysiologyOthers${addCommunityElderPhysiologyOtherIndex}.name" name="communityElderPhysiologyOthers[${addCommunityElderPhysiologyOtherIndex}].name" value="" placeholder="請輸入..." class="form-control" aria-invalid="false" style="color: rgb(0, 0, 0);">
        </td>
        <td>
            <input type="text" id="communityElderPhysiologyOthers${addCommunityElderPhysiologyOtherIndex}.value" name="communityElderPhysiologyOthers[${addCommunityElderPhysiologyOtherIndex}].value" value="" placeholder="請輸入..." class="form-control ">
        </td>
        <td>
            <button class="btn btn-danger" type="button" onclick="delCommunityElderPhysiologyOther(${addCommunityElderPhysiologyOtherIndex})">
                刪除
            </button>
        </td>`;
    var newTR = $(`<tr id="others_table_${addCommunityElderPhysiologyOtherIndex}">`);
    newTR.html(tdHtml);
    $('#communityElderPhysiologyOthers').append(newTR);
};


var delCommunityElderPhysiologyOther = function (index) {
    addCommunityElderPhysiologyOtherIndex = addCommunityElderPhysiologyOtherIndex - 1;
    $(`#others_table_${index}`).remove();
};