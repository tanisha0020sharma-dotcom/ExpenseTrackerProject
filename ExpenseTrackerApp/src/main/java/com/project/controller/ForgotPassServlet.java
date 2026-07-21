package com.project.controller;
import com.project.model.*;
import com.project.service.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/ForgotPassServlet")
public class ForgotPassServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public ForgotPassServlet() {
        super();
       
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		try
		{
			PrintWriter out=response.getWriter();
			String emailstr=request.getParameter("email");
			User user=new User(emailstr);
			UserService service=new UserService();
			if(service.verifyEmail(user))
			{
				RequestDispatcher rd=null;
				SendMail sm=new SendMail();
				boolean sent=sm.sendResetMail(emailstr);
				if(sent)
				{
					request.setAttribute("Verification","Email is verified.");
					request.setAttribute("Email_v_type", "success-msg");
					rd=request.getRequestDispatcher("EmailSent.jsp");
					rd.forward(request,response);
					
				}
				else
				{
					request.setAttribute("Error!", "Unable to send reset email.");
					request.setAttribute("Email_v_type", "error-msg");
					rd=request.getRequestDispatcher("ForgotPassword.jsp");
					rd.forward(request,response);
				}
				/*
				//response.sendRedirect("ResetPassword.jsp?email="+emailstr+"&msg=email_verified.");
				request.setAttribute("email",emailstr);
				request.setAttribute("Verification","Email is verified.");
				request.setAttribute("Email_v_type", "success-msg");
				RequestDispatcher rd=request.getRequestDispatcher("ResetPassword.jsp");
				rd.forward(request,response);
				*/
			}
			else
			{
				//response.sendRedirect("ForgotPassword.jsp?.msg=Email_Verification_failed.");
				request.setAttribute("Verification","Invalid Email!");
				request.setAttribute("Email_v_type", "error-msg");
				RequestDispatcher rd=request.getRequestDispatcher("ForgotPassword.jsp");
				rd.forward(request,response);
				
			}
		}
		catch(Exception e)
		{
			//response.sendRedirect("ForgotPassword.jsp?msg="+e.getMessage());
			request.setAttribute("Verification",e.getMessage());
			request.setAttribute("Email_v_type", "error-msg");
			RequestDispatcher rd=request.getRequestDispatcher("ForgotPassword.jsp");
			rd.forward(request,response);
		}
		
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
