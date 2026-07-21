package com.project.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.project.dao.PasswordResetDAO;

@WebServlet("/VerifyTokenServlet")
public class VerifyTokenServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public VerifyTokenServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
			RequestDispatcher rd=null;
			String token=request.getParameter("token");
			PasswordResetDAO dao=new PasswordResetDAO();
			String email=dao.verifyToken(token);
			if(email!=null)
			{
				request.setAttribute("token",token);
				request.setAttribute("Verification","Email is verified.");
				request.setAttribute("Email_v_type", "success-msg");
				rd=request.getRequestDispatcher("ResetPassword.jsp");
				rd.forward(request,response);
			}
			else
			{
				request.setAttribute("Verification","Invalid Email!");
				request.setAttribute("Email_v_type", "error-msg");
				rd=request.getRequestDispatcher("ForgotPassword.jsp");
				rd.forward(request,response);
			}
			
	
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
