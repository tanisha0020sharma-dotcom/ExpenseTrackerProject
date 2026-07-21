<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>LeaderBoard | ExpenseFlow</title>

<link rel="stylesheet" href="CSS/leaderboard.css">

<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="CSS/Index_Sign_log.css">
</head>
<body>
<c:if test="not empty ${Dwnld}">
	<div class="mini-popup ${Dwnld_type}">
        ${Dwnld}
    </div>
</c:if>
<c:if test="not empty ${UserExpense}">
	<div class="mini-popup ${UserExpenseType}">
        ${UserExpense}
    </div>
</c:if>

<nav>

    <div class="logo">
        Expense<span>Flow</span>
    </div>

    <div class="nav-links">

        <a href="DashboardServlet">Dashboard</a>

        <a href="LogoutServlet">Logout</a>
        
        <div class="download-wrapper">

        <button type="button"
                class="download-btn"
                onclick="toggleDownloadMenu()">

            ⬇ Download Expenses
        </button>

        <div id="downloadMenu" class="download-menu">

            <a href="DownloadExpenseServlet?format=pdf">
                📄 Download PDF
            </a>

            <a href="DownloadExpenseServlet?format=excel">
                📊 Download Excel
            </a>

            <a href="DownloadExpenseServlet?format=csv">
                📃 Download CSV
            </a>

            <a href="DownloadExpenseServlet?format=json">
                🧾 Download JSON
            </a>

        </div>

    </div>

</nav>

<div class="container">

    <div class="heading">

        <h1>🏆 Premium LeaderBoard</h1>

        <p>
            Compare your spending with other premium members.
        </p>

    </div>

    <div class="table-card">

        <table>

            <thead>

                <tr>

                    <th>Rank</th>

                    <th>Name</th>

                    <th>Email</th>

                    <th>Total Expense</th>

                    <th>Status</th>

                </tr>

            </thead>

            <tbody>
    			<c:forEach var="u" items="${leaderBoard}" varStatus="status">
        		<tr>
		            <td>
    					<c:choose>

					        <c:when test="${status.count == 1}">
					            🥇 1
					        </c:when>
					
					        <c:when test="${status.count == 2}">
					            🥈 2
					        </c:when>
					
					        <c:when test="${status.count == 3}">
					            🥉 3
					        </c:when>
					
					        <c:otherwise>
					            ${status.count}
					        </c:otherwise>

    					</c:choose>
					</td>
		            <td>${u.name}</td>
		            <td>${u.email}</td>
		            <td>₹${u.totalExpense}</td>
		            <td>
		                <c:choose>
		                    <c:when test="${status.count == 1}">
		                        <span class="elite">👑 Elite</span>
		                    </c:when>
		
		                    <c:when test="${status.count == 2}">
		                        <span class="gold">⭐ Gold</span>
		                    </c:when>
		
		                    <c:when test="${status.count == 3}">
		                        <span class="silver">💎 Silver</span>
		                    </c:when>
		
		                    <c:otherwise>
		                        <span class="member">Member</span>
		                    </c:otherwise>
		                </c:choose>
		            </td>
        		</tr>
    			</c:forEach>
			</tbody>

        </table>

    </div>

    <div class="leaderboard-actions">

    <a href="DashboardServlet" class="back-btn">
        ← Back to Dashboard
    </a>

    </div>

</div>
    

</div>
<script type="text/javascript" src="JS/LeaderBoard.js"></script>
</body>
</html>