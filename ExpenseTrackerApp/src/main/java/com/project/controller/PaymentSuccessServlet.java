package com.project.controller;

import java.io.IOException;

import com.project.model.UserPayment;
import com.project.service.UserPaymentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/payment-success")
public class PaymentSuccessServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String paymentID = request.getParameter("payment_id");
        String Browser_OrderID = request.getParameter("order_id");
        String signature =request.getParameter("signature");
        
        
        
        HttpSession session=request.getSession(false);
        String email=(String)session.getAttribute("email");
        String originalOrderID =(String) session.getAttribute("razorpayOrderId");
        
        //verification and validation
        UserPayment user=new UserPayment(paymentID,Browser_OrderID,signature,originalOrderID,email);
        System.out.println(paymentID);
        System.out.println(Browser_OrderID);
        System.out.println(signature);
        System.out.println(originalOrderID);
        System.out.println(email);
        UserPaymentService service=new UserPaymentService();
        try
        {
        	if(service.Payment(user))
            {
        		session.setAttribute("isPremium", 1);
                session.setAttribute("paymentId", paymentID);
                //session.setAttribute("orderId", originalOrderID); already set
                
            	session.setAttribute("paymentMessege", "Enjoy premium.");
                session.setAttribute("paymentMessegeType", "success-msg");
                
                response.sendRedirect("DashboardServlet?premium=success");
            }
        	else
        	{
        		session.setAttribute("paymentMessege", "Payment details couldn't saved!");
                session.setAttribute("paymentMessegeType", "error-msg");
                response.sendRedirect("DashboardServlet?premium=failed");
        	}
        }
        catch(Exception e)
        {
        	session.setAttribute("paymentMessege", e.getMessage());
            session.setAttribute("paymentMessegeType", "error-msg");
            response.sendRedirect("DashboardServlet");
        }
    }
}