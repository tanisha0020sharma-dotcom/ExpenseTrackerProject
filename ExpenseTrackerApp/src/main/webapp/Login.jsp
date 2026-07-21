<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - ExpenseX</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
    <link rel="stylesheet" href="CSS/Index_Sign_log.css">
</head>
<body>
<c:if test="${not empty Registration}">
<div class="mini-popup ${Reg_type}">
    ${Registration}
</div>
</c:if>
<c:if test="${not empty Reset}">
<div class="mini-popup ${Reset_type}">
    ${Reset}
</div>
</c:if>
<c:if test="${not empty Login}">
<div class="mini-popup ${Login_type}">
    ${Login}
</div>
</c:if>

<nav class="navbar navbar-expand-lg fixed-top main-navbar">
    <div class="container">
        <a class="navbar-brand brand" href="Index.jsp">💰 ExpenseX</a>

        <div class="ms-auto">
            <a href="Signup.jsp" class="top-btn dark-btn">Sign Up</a>
            <a href="Login.jsp" class="top-btn light-btn">Login</a>
        </div>
    </div>
</nav>

<section class="auth-section">
    <div class="auth-box">
        <h2>Welcome Back</h2>
        <p>Login and continue managing your expenses.</p>

        <form action="LoginServlet" method="post">
            <div class="mb-3">
                <label>Email ID</label>
                <input type="email" name="email" class="form-control" placeholder="Enter your email">
            </div>

            <div class="mb-4">
    			<label>Password</label>

    			<div class="password-box">
        			<input type="password" id="loginPass" name="pass"
               				class="form-control" placeholder="Enter your password">

        			<i class="bi bi-eye-slash-fill toggle-password"
           			onclick="togglePassword('loginPass', this)"></i>
    			</div>
			</div>
			
            <div class="forgot-box">
    			<a href="ForgotPassword.jsp">Forgot Password?</a>
			</div>

            <button type="submit" class="submit-btn">Login</button>
        </form>

        <div class="switch-text">
            New user? <a href="Signup.jsp">Create account</a>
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