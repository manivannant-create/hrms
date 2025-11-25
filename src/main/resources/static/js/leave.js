$(document).ready(function() {
    loadLeaveRequests();

    $("#leave-form").submit(function(e) {
        e.preventDefault();
        var leaveType = $("#leaveType").val();
        var fromDate = $("#fromDate").val();
        var toDate = $("#toDate").val();
        var reason = $("#reason").val();

        $.ajax({
            type: "POST",
            url: "/api/leave/apply",
            headers: { "Authorization": "Bearer " + localStorage.getItem("jwt") },
            data: JSON.stringify({
                leaveType: leaveType,
                fromDate: fromDate,
                toDate: toDate,
                reason: reason
            }),
            contentType: "application/json",
            success: function(response) {
                loadLeaveRequests();
                $("#leave-form")[0].reset();
            },
            error: function(xhr, status, error) {
                alert("Error: " + xhr.responseText);
            }
        });
    });

    function loadLeaveRequests() {
        $.ajax({
            type: "GET",
            url: "/api/leave/my",
            headers: { "Authorization": "Bearer " + localStorage.getItem("jwt") },
            success: function(response) {
                var tableBody = $("#leave-requests-table");
                tableBody.empty();
                response.forEach(function(leaveRequest) {
                    var row = "<tr>" +
                        "<td>" + leaveRequest.leaveType + "</td>" +
                        "<td>" + leaveRequest.fromDate + "</td>" +
                        "<td>" + leaveRequest.toDate + "</td>" +
                        "<td>" + leaveRequest.days + "</td>" +
                        "<td>" + leaveRequest.status + "</td>" +
                        "<td>";
                    if (leaveRequest.status === "Pending") {
                        row += "<button class='btn btn-danger btn-sm delete-leave' data-id='" + leaveRequest.id + "'>Delete</button>";
                    }
                    row += "</td>" +
                        "</tr>";
                    tableBody.append(row);
                });
            }
        });
    }

    $(document).on("click", ".delete-leave", function() {
        var leaveId = $(this).data("id");
        $.ajax({
            type: "DELETE",
            url: "/api/leave/delete/" + leaveId,
            headers: { "Authorization": "Bearer " + localStorage.getItem("jwt") },
            success: function(response) {
                loadLeaveRequests();
            },
            error: function(xhr, status, error) {
                alert("Error: " + xhr.responseText);
            }
        });
    });
});
