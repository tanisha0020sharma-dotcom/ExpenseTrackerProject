package com.project.controller;
import com.project.dao.PasswordResetDAO;
import com.project.dao.UserDAO;
import com.project.model.*;
import com.project.service.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;


@WebServlet("/ResetPasswordServlet")
public class ResetPasswordServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public ResetPasswordServlet() {
        super();
        
    }
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		RequestDispatcher rd=null;
		try
		{
			String newpassstr=request.getParameter("newPassword");
			String confirmpassstr=request.getParameter("confirmPassword");
			
			if(!newpassstr.equals(confirmpassstr))
			{
				throw new Exception("Password and Confirm password do not match!");
			}
			String hashedPassword = BCrypt.hashpw(newpassstr, BCrypt.gensalt(10));
			String hashedConPassword = BCrypt.hashpw(confirmpassstr, BCrypt.gensalt(10));
			
			String token=request.getParameter("token");
			
			//validating pass and confirm pass
			User user=new User();
			user.set(hashedPassword,hashedConPassword);
			UserService service=new UserService();
			service.validateResetDetails(user);
			
			//verifying token again and then getting the email related to that token
			System.out.println(token);
			PasswordResetDAO requestDao = new PasswordResetDAO();
			String email=requestDao.verifyToken(token);
			System.out.println("Email = " + email);
			
			//updating the pass of user through userDAO
			UserDAO dao=new UserDAO();
			
			if(dao.updatePass(user,email))
			{
				requestDao.deleteToken(token);
				request.getSession().setAttribute("Reset", "Password was reset.");
				request.getSession().setAttribute("Reset_type", "success-msg");
				response.sendRedirect("Login.jsp");
				return;
			}
			else
			{
				request.setAttribute("token",token);
				request.setAttribute("Verification", "Password was not reset, try again!");
				request.setAttribute("Email_v_type", "error-msg");
				rd=request.getRequestDispatcher("ResetPassword.jsp");
				rd.forward(request,response);
			}
			
			
			
		}
		catch(Exception e)
		{
			rd=request.getRequestDispatcher("ResetPassword.jsp");
			request.setAttribute("Reset_type","error-msg");
			request.setAttribute("Reset",e.getMessage());
			rd.forward(request, response);
		}
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
