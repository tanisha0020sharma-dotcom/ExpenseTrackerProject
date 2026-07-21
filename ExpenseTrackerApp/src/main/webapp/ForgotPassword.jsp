<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Forgot Password - ExpenseX</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="CSS/Index_Sign_log.css">
</head>
<body>
<c:if test="${not empty Verification}">
<div class="mini-popup ${Email_v_type}">
    ${Verification}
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

        <h2>Reset Password</h2>

        <p>
            Enter your registered email address.
            We'll help you reset your password.
        </p>

        <form action="ForgotPassServlet" method="post">

            <div class="mb-4">
                <label>Email ID</label>
                <input
                    type="email"
                    name="email"
                    class="form-control"
                    placeholder="Enter registered email">
            </div>

            <button type="submit" class="submit-btn">
                Verify Email
            </button>

        </form>

        <div class="switch-text">
            Remember your password?
            <a href="Login.jsp">Back to Login</a>
        </div>

    </div>

</section>

</body>
</html>