function changePageSize(pageSize) {
    $("form [name='size']").val(pageSize);
    $("form").submit();
}