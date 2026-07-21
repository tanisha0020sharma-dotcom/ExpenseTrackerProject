<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Premium - ExpenseX</title>

<script src="https://checkout.razorpay.com/v1/checkout.js"></script>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="CSS/Index_Sign_log.css">

</head>

<body>

<nav class="navbar navbar-expand-lg fixed-top main-navbar">
    <div class="container">
        <a class="navbar-brand brand" href="DashboardServlet">💰 ExpenseX</a>

        <div class="ms-auto">
            <a href="DashboardServlet" class="top-btn dark-btn">Dashboard</a>
        </div>
    </div>
</nav>

<section class="auth-section">

    <div class="auth-box premium-box">

        <div class="reset-lock">
            👑
        </div>

        <h2>Go Premium</h2>

        <p>
            Unlock smart money tools, better tracking,
            and premium ExpenseX features.
        </p>

        <div class="premium-price">
            ₹999
        </div>

        <div class="premium-features">
            <p>✔ AI expense category detection</p>
            <p>✔ Advanced monthly reports</p>
            <p>✔ Priority dashboard features</p>
        </div>

        <button id="payBtn" class="submit-btn">
            Pay Now
        </button>

        <div class="switch-text mt-3">
            Not now?
            <a href="DashboardServlet">Back to Dashboard</a>
        </div>

    </div>

</section>

<script>
var options = {
    "key": "${keyId}",
    "amount": "99900",
    "currency": "INR",
    "name": "ExpenseX",
    "description": "Premium Plan",
    "order_id": "${orderId}",

    "handler": function (response) {

        const params = new URLSearchParams();

        params.append(
            "payment_id",
            response.razorpay_payment_id
        );

        params.append(
            "order_id",
            response.razorpay_order_id
        );

        params.append(
            "signature",
            response.razorpay_signature
        );

        window.location.href =
            "payment-success?" + params.toString();
    },

    "theme": {
        "color": "#24ff72"
    }
};

var rzp = new Razorpay(options);

document.getElementById("payBtn").onclick = function(e) {
    rzp.open();
    e.preventDefault();
};
</script>

</body>
</html>