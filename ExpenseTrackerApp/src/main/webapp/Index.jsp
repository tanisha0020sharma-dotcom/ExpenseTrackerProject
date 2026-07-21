<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Expense Tracker</title>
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

<section class="hero">
    <div class="money-circle one">₹</div>
    <div class="money-circle two">$</div>
    <div class="money-circle three">💸</div>
    <div class="container">
        <div class="row align-items-center min-vh-100">
            <div class="col-md-6">
                <span class="badge-text">Smart Expense Management</span>
                <h1>Make your money moves smarter.</h1>
                <p>
                    Track your income, control expenses, plan your budget,
                    and understand your spending habits in one beautiful place.
                </p>
                <a href="Signup.jsp" class="main-btn">Start Free</a>
            </div>

            <div class="col-md-6 text-center">
                <div class="money-card">
                    <h4>Monthly Wallet</h4>

                    <div class="wallet-row">
                        <span>Total Income</span>
                        <b class="green">₹50,000</b>
                    </div>

                    <div class="wallet-row">
                        <span>Total Expense</span>
                        <b class="red">₹18,450</b>
                    </div>

                    <div class="wallet-row">
                        <span>Savings</span>
                        <b class="yellow">₹31,550</b>
                    </div>

                    <div class="progress mt-4">
                        <div class="progress-bar" style="width: 70%"></div>
                    </div>

                    <small>70% budget safe this month</small>
                </div>
            </div>
        </div>
    </div>
</section>

<section class="features">
    <div class="container text-center">
        <h2>Why ExpenseX?</h2>
        <div class="row mt-5">
            <div class="col-md-4">
                <div class="feature-card">
                    <h5>⚡ Fast Tracking</h5>
                    <p>Add your daily expenses quickly and never lose track.</p>
                </div>
            </div>

            <div class="col-md-4">
                <div class="feature-card">
                    <h5>📊 Smart Budget</h5>
                    <p>Visualize your money flow and improve your savings.</p>
                </div>
            </div>

            <div class="col-md-4">
                <div class="feature-card">
                    <h5>🔐 Secure Records</h5>
                    <p>Keep your financial records simple and organized.</p>
                </div>
            </div>
        </div>
    </div>
</section>

</body>
</html>