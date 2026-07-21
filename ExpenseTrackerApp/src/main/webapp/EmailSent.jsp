<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>
<html>
<head>
    <title>Email Sent - Expense Tracker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="CSS/Index_Sign_log.css">
</head>
<body>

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

    <div class="money-circle one">₹</div>
    <div class="money-circle two">$</div>
    <div class="money-circle three">💸</div>

    <div class="auth-box text-center">

        <div class="reset-lock">📩</div>

        <h2>Email Sent!</h2>

        <p>
            We have sent a password reset link to your registered email address.
        </p>

        <div class="wallet-row">
            <span>Link Status</span>
            <b class="green">Active</b>
        </div>

        <div class="wallet-row">
            <span>Valid For</span>
            <b class="yellow">30 minutes</b>
        </div>

        <div class="wallet-row">
            <span>Next Step</span>
            <b class="green">Check Inbox</b>
        </div>

        <p class="mt-4 mb-3">
            Please check your inbox or spam folder and click the reset link to create a new password.
        </p>

        <a href="Login.jsp" class="main-btn">Back to Login</a>

        <div class="switch-text">
            Did not receive the email?
            <a href="ForgotPassword.jsp">Try Again</a>
        </div>

    </div>

</section>

</body>
</html>