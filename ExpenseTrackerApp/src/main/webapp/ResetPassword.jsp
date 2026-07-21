<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reset Password - ExpenseX</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
<link rel="stylesheet" href="CSS/Index_Sign_log.css">

</head>
<body>
<c:if test="${not empty Verification}">
<div class="mini-popup ${Email_v_type}">
    ${Verification}
</div>
</c:if>
<c:if test="${not empty Reset}">
<div class="mini-popup ${Reset_type}">
    ${Reset}
</div>
</c:if>



<nav class="navbar navbar-expand-lg fixed-top main-navbar">
    <div class="container">
        <a class="navbar-brand brand" href="Index.jsp">💰 ExpenseX</a>

        <div class="ms-auto">
            <a href="Signup.jsp" class="top-btn dark-btn">Sign Up</a>
            <a href="Login.jsp" class="top-btn dark-btn">Login</a>
        </div>
    </div>
</nav>

<section class="auth-section">

    <div class="auth-box">

        <div class="reset-lock">
            🔒
        </div>

        <h2>Create New Password</h2>

        <p>
            Your email has been verified successfully.
            Create a strong new password.
        </p>

        <form action="ResetPasswordServlet" method="post">

            <!-- hidden token -->
            <input
                type="hidden"
                name="token"
                value="${token}">

            <div class="mb-3">
    			<label>New Password</label>

    			<div class="password-box">
        			<input type="password" id="newPass" name="newPassword"
               				class="form-control" placeholder="Enter new password">

        			<i class="bi bi-eye-slash-fill toggle-password"
           			onclick="togglePassword('newPass', this)"></i>
    			</div>
			</div>

			<div class="mb-4">
			    <label>Confirm Password</label>
			
			    <div class="password-box">
			        <input type="password" id="confirmPass" name="confirmPassword"
			               class="form-control" placeholder="Confirm password">
			
			        <i class="bi bi-eye-slash-fill toggle-password"
			           onclick="togglePassword('confirmPass', this)"></i>
			    </div>
			</div>

            <button type="submit" class="submit-btn">
                Update Password
            </button>

        </form>

        <div class="switch-text">
            Remember password?
            <a href="Login.jsp">Back to Login</a>
        </div>

    </div>

</section>
<script>
function togglePassword(inputId, icon) {
    const input = document.getElementById(inputId);

    if (input.type === "password") {
        input.type = "text";
        icon.classList.remove("bi-eye-slash-fill");
        icon.classList.add("bi-eye-fill");
    } else {
        input.type = "password";
        icon.classList.remove("bi-eye-fill");
        icon.classList.add("bi-eye-slash-fill");
    }
}
</script>
</body>
</html>