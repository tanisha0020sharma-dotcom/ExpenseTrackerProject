package com.project.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet Filter implementation class AuthFilter
 */
@WebFilter({
    "/Dashboard.jsp",
    "/DashboardServlet",
    "/LeaderBoard.jsp",
    "/LeaderBoardServlet",
    "/Premium.jsp",
    "/CreateOrderServlet",
    "/DeleteExpenseServlet",
    "/UpdateExpenseServlet",
    "/PaymentSuccessServlet",
    "/LogoutServlet"
})
public class AuthFilter extends HttpFilter implements Filter
{
	
    
    public AuthFilter() {
        super();
        
    }

	
	public void destroy() {
		
	}

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException 
	{
		
		System.out.println("AuthFilter Executed");
		HttpServletRequest req=(HttpServletRequest)request;
		HttpServletResponse res=(HttpServletResponse)response;
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("email")==null)
		{
			res.sendRedirect("Login.jsp");
			return;
		}
		chain.doFilter(request, response);
	}


	public void init(FilterConfig fConfig) throws ServletException {
		
	}

}
