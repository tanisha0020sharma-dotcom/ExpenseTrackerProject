<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard - ExpenseX</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="CSS/Index_Sign_log.css">
<script src="https://cdn.jsdelivr.net/npm/axios@1.18.1/dist/axios.min.js"></script>
</head>

<body>

<c:if test="${not empty sessionScope.Login}">
    <div class="mini-popup ${sessionScope.Login_type}">
        ${sessionScope.Login}
    </div>
    <c:remove var="Login" scope="session"/>
    <c:remove var="Login_type" scope="session"/>
</c:if>

<c:if test="${not empty sessionScope.UserExpenseData}">
    <div class="mini-popup ${sessionScope.ExpenseData_type}">
        ${sessionScope.UserExpenseData}
    </div>
    <c:remove var="UserExpenseData" scope="session"/>
    <c:remove var="ExpenseData_type" scope="session"/>
</c:if>

<c:if test="${not empty sessionScope.DeleteID}">
    <div class="mini-popup ${sessionScope.DeleteID_type}">
        ${sessionScope.DeleteID}
    </div>
    <c:remove var="DeleteID" scope="session"/>
    <c:remove var="DeleteID_type" scope="session"/>
</c:if>

<c:if test="${not empty sessionScope.UpdateExpense}">
    <div class="mini-popup ${sessionScope.UpdateExpense_type}">
        ${sessionScope.UpdateExpense}
    </div>
    <c:remove var="UpdateExpense" scope="session"/>
    <c:remove var="UpdateExpense_type" scope="session"/>
</c:if>
<c:if test="${not empty sessionScope.paymentMessege}">
    <div class="mini-popup ${sessionScope.paymentMessegeType}">
        ${sessionScope.paymentMessege}
    </div>
    <c:remove var="paymentMessege" scope="session"/>
    <c:remove var="paymentMessegeType" scope="session"/>
</c:if>

<nav class="navbar navbar-expand-lg fixed-top main-navbar">
    <div class="container">
        <a class="navbar-brand brand" href="DashboardServlet">💰 ExpenseX</a>

        <div class="ms-auto d-flex align-items-center gap-3">
        	
            <%
                Boolean premium = (Boolean) session.getAttribute("isPremium");
       
                if(premium != null && premium)
                {
            %>
                <span class="premium-user-badge">👑 Premium User</span>
                <button onclick="location.href='LeaderBoardServlet'" class="leaderboard-btn">
    					🏆 LeaderBoard
    					<span class="premium-tag">PRO</span>
				</button>
            <%
                }
                else
                {
            %>
                <a class="top-btn light-btn" href="CreateOrderServlet">
				    Premium
				</a>
            <%
                }
            %>

            <a href="LogoutServlet" class="top-btn dark-btn">Logout</a>
        </div>
    </div>
</nav>

<section class="dashboard-section">

    <div class="money-circle one">₹</div>
    <div class="money-circle two">$</div>
    <div class="money-circle three">💸</div>

    <div class="container">

        <div class="dashboard-heading">
            <span class="badge-text">Welcome to your dashboard</span>
            <h1>Manage your money like a pro.</h1>
            <p>
                Add your daily transactions, track spending patterns,
                and keep your savings under control.
            </p>
        </div>

        <div class="dashboard-card">

            <h3>Add New Transaction</h3>

            <form action="DashboardServlet" method="post">
                <div class="row mt-4">

                    <div class="col-md-3 mb-3">
                        <label>Expense Title</label>
                        <input id="expenseTitleID" type="text" name="title"
                               class="form-control" placeholder="e.g. Grocery">
                    </div>

                    <div class="col-md-3 mb-3">
                        <label>Amount</label>
                        <input type="number" step="any" name="amount"
                               class="form-control" placeholder="e.g. 1200">
                    </div>

                    <div class="col-md-3 mb-3">
                        <label>Date</label>
                        <input type="date" name="expensedate" class="form-control">
                    </div>

                    <div class="col-md-3 mb-3">
                        <label>Category</label>
                        <input id="categoryID" type="text" name="category"
                               class="form-control" placeholder="e.g. Food">
                    </div>

                </div>

                <button type="submit" class="submit-btn mt-2">
                    Add Transaction
                </button>
            </form>

        </div>

        <div class="table-card mt-5">

            <div class="row g-3 mt-3 mb-4">

                <div class="col-md-4">
                    <input type="text"
                           id="searchExpense"
                           class="form-control"
                           placeholder="Search by title...">
                </div>

                <div class="col-md-4">
                    <select id="categoryFilter" class="form-control">
                        <option value="">All Categories</option>
                        <option value="Food">Food</option>
                        <option value="Transport">Transport</option>
                        <option value="Shopping">Shopping</option>
                        <option value="Entertainment">Entertainment</option>
                        <option value="Healthcare">Healthcare</option>
                        <option value="Education">Education</option>
                        <option value="Utilities">Utilities</option>
                        <option value="Travel">Travel</option>
                        <option value="Bills">Bills</option>
                        <option value="Groceries">Groceries</option>
                        <option value="Personal Care">Personal Care</option>
                        <option value="Salary">Salary</option>
                        <option value="Investment">Investment</option>
                        <option value="Rent">Rent</option>
                        <option value="Others">Others</option>
                    </select>
                </div>

                <div class="col-md-4">
                    <input type="date"
                           id="dateFilter"
                           class="form-control">
                </div>

            </div>

            <div class="table-heading">
                <h3>Recent Transactions</h3>
                <span>Monthly Records</span>
            </div>

            <div class="table-responsive mt-4">
                <table class="table dashboard-table">
                    <thead>
                        <tr>
                            <th>Sr.</th>
                            <th>Title</th>
                            <th>Amount</th>
                            <th>Date</th>
                            <th>Category</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>
                        <c:forEach var="e" items="${UserExpense}" varStatus="status">
                            <tr class="expense-row" data-id="${e.ID}">
                                <td>${status.count}</td>
                                <td class="title">${e.title}</td>
                                <td class="amount">${e.amount}</td>
                                <td class="date">${e.expenseDate}</td>
                                <td class="category">${e.category}</td>
                                <td>
                                <div class="action-buttons">
                                    <button type="button"
                                            class="edit-btn"
                                            onclick="editRow(this)">
                                        Edit
                                    </button>

                                    <form action="DeleteExpenseServlet"
                                          method="post"
                                          style="display:inline;">
                                        <input type="hidden"
                                               name="Expenseid"
                                               value="${e.ID}">
                                        <button type="submit"
                                                class="delete-btn">
                                            Delete
                                        </button>
                                    </form>
                                   </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>

                </table>
            </div>

        </div>

    </div>

</section>

<script src="JS/AJAX.js"></script>
<script src="JS/EditExpense.js"></script>
<script src="JS/ExpenseFilter.js"></script>

</body>
</html>