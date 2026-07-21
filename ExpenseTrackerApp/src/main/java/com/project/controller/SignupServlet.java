package com.project.controller;
import org.mindrot.jbcrypt.BCrypt;
import com.project.model.*;
import com.project.service.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import jakarta.servlet.RequestDispatcher;
@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public SignupServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		RequestDispatcher rd=null;
		try
		{
			String namestr=request.getParameter("name");
			String emailstr=request.getParameter("email");
			String passstr=request.getParameter("pass");
			String hashedPassword = BCrypt.hashpw(passstr, BCrypt.gensalt(10));

			User user=new User(namestr,emailstr,hashedPassword);
			UserService s=new UserService();
			s.register(user);
			request.setAttribute("Registration","Registration Successfull.");
			request.setAttribute("Reg_type","success-msg");
			rd=request.getRequestDispatcher("Login.jsp");
			rd.forward(request, response);
		}
		catch(Exception e)
		{
			request.setAttribute("Registration",e.getMessage());
			request.setAttribute("Reg_type","error-msg");
			rd=request.getRequestDispatcher("Signup.jsp");
			rd.forward(request, response);
		}
	
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
