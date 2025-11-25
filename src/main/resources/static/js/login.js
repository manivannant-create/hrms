$(document).ready(function() {
    $("#login-form").submit(function(e) {
        e.preventDefault();
        var email = $("#inputEmail").val();
        var password = $("#inputPassword").val();

        $.ajax({
            type: "POST",
            url: "/api/authenticate",
            data: JSON.stringify({ email: email, password: password }),
            contentType: "application/json",
            success: function(response) {
                localStorage.setItem("jwt", response.jwt);
                window.location.href = "/";
            },
            error: function(xhr, status, error) {
                alert("Error: " + xhr.responseText);
            }
        });
    });
});
