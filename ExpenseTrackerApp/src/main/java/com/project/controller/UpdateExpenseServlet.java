package com.project.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.project.model.UserExpense;
import com.project.service.UserExpenseService;

@WebServlet("/UpdateExpenseServlet")
public class UpdateExpenseServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public UpdateExpenseServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		HttpSession session=request.getSession(false);
		try
		{
			
			String idstr=request.getParameter("id");
			String amountstr=request.getParameter("amount");
			if(idstr==null || idstr.trim().isEmpty() || amountstr.trim().isEmpty())
			{
			    throw new Exception("Error!");
			}
			int id = Integer.parseInt(idstr);
			String title = request.getParameter("title");
			double amount = Double.parseDouble(amountstr);
			String expenseDate = request.getParameter("expenseDate");
			String category = request.getParameter("category");
			UserExpense user=new UserExpense(id,title,amount,expenseDate,category);
			UserExpenseService service=new UserExpenseService();
			if(service.UpdateExpense(user))
			{
				session.setAttribute("UpdateExpense","Expense Updated.");
				session.setAttribute("UpdateExpense_type","success-msg");
				response.sendRedirect("DashboardServlet");	
			}
			else
			{
				session.setAttribute("UpdateExpense", "Something went wrong!");
				session.setAttribute("UpdateExpense_type", "error-msg");
				response.sendRedirect("DashboardServlet");
			}
			
			
		}
		catch(Exception e)
		{
			
			session.setAttribute("UpdateExpense", e.getMessage());
			session.setAttribute("UpdateExpense_type", "error-msg");
			response.sendRedirect("DashboardServlet");
		}
			
		
	}
	

	
	private boolean UpdateExpense(UserExpense user) {
		// TODO Auto-generated method stub
		return false;
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
