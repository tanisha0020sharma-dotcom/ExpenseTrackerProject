package com.project.controller;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.util.*;
import com.project.dao.*;
import java.io.IOException;

import com.project.model.*;
import com.project.service.UserExpenseService;


@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet 
{
	
	private static final long serialVersionUID = 1L;
       
       public DashboardServlet() {
        super();
       
    }
      
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
    	try
    	{
    	
    		HttpSession session=request.getSession(false);
    		int uid=(Integer)session.getAttribute("uid");
    		UserExpenseDAO dao=new UserExpenseDAO();
    		List<UserExpense> userExpenseList=dao.getExpenseDetails(uid);
    		request.setAttribute("UserExpense",userExpenseList);
    		request.getRequestDispatcher("Dashboard.jsp").forward(request, response);
    	}
    	catch(Exception e)
    	{
			request.setAttribute("UserExpenseData","Something went wrong!");
			request.setAttribute("ExpenseData_type","error-msg");
			request.getRequestDispatcher("Dashboard.jsp").forward(request, response);
    	}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		RequestDispatcher rd=null;
		try
		{
			HttpSession session=request.getSession(false);
			int uid=(Integer)session.getAttribute("uid");
			String emailstr=(String)session.getAttribute("email");//email null hoga nhi loginservlet se aaya hai login hua to vhi email aayi hai.
			String titlestr=request.getParameter("title");
			String amountstr=request.getParameter("amount"); 
			//System.out.println(amountstr);
			if(amountstr == null || amountstr.trim().isEmpty())
			{
			    throw new Exception("Enter Title!");
			}
			double amount=Double.parseDouble(amountstr);
			
			String Expensedatestr=request.getParameter("expensedate");
			String categorystr=request.getParameter("category");
			UserExpense user=new UserExpense(uid,titlestr,amount,Expensedatestr,categorystr,emailstr);
			UserExpenseService service=new UserExpenseService();
			if(service.addUserExpense(user))//Add expense of user in UserExpense Table in db
			{
				session.setAttribute("UserExpenseData","Expense Added Successfully.");
				session.setAttribute("ExpenseData_type","success-msg");
				response.sendRedirect("DashboardServlet");	
			}
			else
			{
				rd=request.getRequestDispatcher("Dashboard.jsp");
				session.setAttribute("UserExpenseData","Something went wrong!");
				session.setAttribute("ExpenseData_type","error-msg");
				rd.forward(request, response);	
			}
		}
		catch(Exception e)
		{
			HttpSession session=request.getSession(false);
			rd=request.getRequestDispatcher("Dashboard.jsp");
			session.setAttribute("ExpenseData_type","error-msg");
			session.setAttribute("UserExpenseData",e.getMessage());
			rd.forward(request, response);
		}
	}

}
