package com.project.controller;
import com.project.model.*;
import org.mindrot.jbcrypt.BCrypt;
import com.project.service.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public LoginServlet() {
        super();
        
    }	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{	
		System.out.println("hie");
		RequestDispatcher rd=null;
		try
		{
			String emailstr=request.getParameter("email");
			String passstr=request.getParameter("pass");
			User user=new User(emailstr,passstr);
			UserService service=new UserService();
			String dbPassword=service.login(user);
			if(BCrypt.checkpw(passstr, dbPassword))
			{
				HttpSession session=request.getSession();
				if(service.getLoginID(user)!=-1)
				{
					session.setAttribute("uid", service.getLoginID(user));
					session.setAttribute("isPremium", service.isPremium(user));
					session.setAttribute("Login","Login Successfull.");
					session.setAttribute("Login_type", "success-msg");
					//request.setAttribute("email",emailstr);
					
					session.setAttribute("email",emailstr);
					
					response.sendRedirect("DashboardServlet");
					//response.sendRedirect("Dashboard.jsp?msg=Login_Successfull");
				}
				else
				{
					request.setAttribute("Login","Wrong Details!");
					request.setAttribute("Login_type", "error-msg");
					rd=request.getRequestDispatcher("Login.jsp");
					rd.forward(request, response);
				}
				
			}
			else
			{
				request.setAttribute("Login","Wrong Details!");
				request.setAttribute("Login_type", "error-msg");
				rd=request.getRequestDispatcher("Login.jsp");
				rd.forward(request, response);
				//response.sendRedirect("Login.jsp?msg=Sorry_wrong_details_try_again");
			}
		}
		catch(Exception e)
		{
			request.setAttribute("Login",e.getMessage());
			request.setAttribute("Login_type", "error-msg");
			rd=request.getRequestDispatcher("Login.jsp");
			rd.forward(request, response);
			//response.sendRedirect("Login.jsp?msg="+e.getMessage());
		}
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
