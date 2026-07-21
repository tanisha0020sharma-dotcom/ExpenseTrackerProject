package com.project.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.project.service.UserExpenseService;

@WebServlet("/DeleteExpenseServlet")
public class DeleteExpenseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public DeleteExpenseServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session=request.getSession(false);
		try
		{
			String idstr=request.getParameter("Expenseid");
			UserExpenseService user=new UserExpenseService();
			if(user.DeleteExpense(idstr))
			{
				session.setAttribute("DeleteID","Expense deleted.");
				session.setAttribute("DeleteID_type","success-msg");
				response.sendRedirect("DashboardServlet");	
			}
			else
			{
				session.setAttribute("DeleteID", "Something went wrong!");
				session.setAttribute("DeleteID_type", "error-msg");
				response.sendRedirect("DashboardServlet");
			}
		}
		catch(Exception e)
		{
			
			session.setAttribute("DeleteID", e.getMessage());
			session.setAttribute("DeleteID_type", "error-msg");
			response.sendRedirect("DashboardServlet");
		}
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
