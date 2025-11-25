$(document).ready(function() {
    loadWfhRequests();

    $("#wfh-form").submit(function(e) {
        e.preventDefault();
        var fromDate = $("#fromDate").val();
        var toDate = $("#toDate").val();
        var reason = $("#reason").val();

        $.ajax({
            type: "POST",
            url: "/api/wfh/apply",
            headers: { "Authorization": "Bearer " + localStorage.getItem("jwt") },
            data: JSON.stringify({
                fromDate: fromDate,
                toDate: toDate,
                reason: reason
            }),
            contentType: "application/json",
            success: function(response) {
                loadWfhRequests();
                $("#wfh-form")[0].reset();
            },
            error: function(xhr, status, error) {
                alert("Error: " + xhr.responseText);
            }
        });
    });

    function loadWfhRequests() {
        $.ajax({
            type: "GET",
            url: "/api/wfh/my",
            headers: { "Authorization": "Bearer " + localStorage.getItem("jwt") },
            success: function(response) {
                var tableBody = $("#wfh-requests-table");
                tableBody.empty();
                response.forEach(function(wfhRequest) {
                    var row = "<tr>" +
                        "<td>" + wfhRequest.fromDate + "</td>" +
                        "<td>" + wfhRequest.toDate + "</td>" +
                        "<td>" + wfhRequest.days + "</td>" +
                        "<td>" + wfhRequest.status + "</td>" +
                        "</tr>";
                    tableBody.append(row);
                });
            }
        });
    }
});
