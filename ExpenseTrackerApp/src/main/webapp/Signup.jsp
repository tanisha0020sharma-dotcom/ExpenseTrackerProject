<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Sign Up - ExpenseX</title>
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



<nav class="navbar navbar-expand-lg fixed-top main-navbar">
    <div class="container">
        <a class="navbar-brand brand" href="Index.jsp">💰 ExpenseX</a>

        <div class="ms-auto">
            <a href="Signup.jsp" class="top-btn light-btn">Sign Up</a>
            <a href="Login.jsp" class="top-btn dark-btn">Login</a>
        </div>
    </div>
</nav>

<section class="auth-section">
    <div class="auth-box">
        <h2>Create Account</h2>
        <p>Start your smart money journey today.</p>

        <form action="SignupServlet" method="post">
            <div class="mb-3">
                <label>Name</label>
                <input type="text" name="name" class="form-control" placeholder="Enter your name">
            </div>

            <div class="mb-3">
                <label>Email ID</label>
                <input type="email" name="email" class="form-control" placeholder="Enter your email">
            </div>

            <div class="mb-4">
				 <label>Password</label>
				
				 <div class="password-box">
				     <input type="password" id="signupPass" name="pass"
				            class="form-control" placeholder="Create password">
				
				     <i class="bi bi-eye-slash-fill toggle-password"
				        onclick="togglePassword('signupPass', this)"></i>
				 </div>
			</div>

            <button type="submit" class="submit-btn">Sign Up</button>
        </form>

        <div class="switch-text">
            Existing user? <a href="Login.jsp">Login here</a>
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