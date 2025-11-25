$(document).ready(function() {
    // Check for JWT
    if (!localStorage.getItem("jwt")) {
        window.location.href = "/login.html";
    }

    $("#menu-toggle").click(function(e) {
        e.preventDefault();
        $("#wrapper").toggleClass("toggled");
    });

    $("#logout-link").click(function(e) {
        e.preventDefault();
        localStorage.removeItem("jwt");
        window.location.href = "/login.html";
    });

    $("#leave-link").click(function(e) {
        e.preventDefault();
        $("#main-content").load("leave.html", function() {
            $.getScript("js/leave.js");
        });
    });

    $("#wfh-link").click(function(e) {
        e.preventDefault();
        $("#main-content").load("wfh.html", function() {
            $.getScript("js/wfh.js");
        });
    });

    $("#attendance-link").click(function(e) {
        e.preventDefault();
        $("#main-content").load("attendance.html", function() {
            $.getScript("js/attendance.js");
        });
    });

    $("#admin-link").click(function(e) {
        e.preventDefault();
        $("#main-content").load("admin.html", function() {
            $.getScript("js/admin.js");
        });
    });
});
