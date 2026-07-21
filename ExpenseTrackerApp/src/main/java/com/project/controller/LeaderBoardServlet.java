package com.project.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.project.dao.UserDAO;
import com.project.model.User;


@WebServlet("/LeaderBoardServlet")
public class LeaderBoardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
     
    public LeaderBoardServlet() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		try
		{
			UserDAO dao=new UserDAO();
			List<User> list = dao.getLeaderBoard();
			/*System.out.println(list.size());
			for (User u : list)
			{
			    System.out.println("Name: " + u.getName());
			    System.out.println("Email: " + u.getEmail());
			    System.out.println("Total: " + u.getTotalExpense());
			}*/
			request.setAttribute("leaderBoard", list);
			request.setAttribute("UsersExpenses", "You can see the total expenses of all users.");
			request.setAttribute("UsersExpensesType", "success-msg");
			request.getRequestDispatcher("LeaderBoard.jsp")
			       .forward(request, response);
		}
		catch(Exception e)
		{
			request.setAttribute("UsersExpenses", "Couldn't load the expenses!");
			request.setAttribute("UsersExpensesType", "error-msg");
			request.getRequestDispatcher("LeaderBoard.jsp")
			       .forward(request, response);
		}
		
		
	}

	
	/*protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}*/

}
