$(document).ready(function() {
    loadUsers();

    function loadUsers() {
        $.ajax({
            type: "GET",
            url: "/api/admin/users",
            headers: { "Authorization": "Bearer " + localStorage.getItem("jwt") },
            success: function(response) {
                var tableBody = $("#users-table");
                tableBody.empty();
                response.forEach(function(user) {
                    var row = "<tr>" +
                        "<td>" + user.name + "</td>" +
                        "<td>" + user.email + "</td>" +
                        "<td>" + user.role + "</td>" +
                        "<td>" + user.managerId + "</td>" +
                        "</tr>";
                    tableBody.append(row);
                });
            }
        });
    }
});
