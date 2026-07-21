package com.project.controller;

import java.io.IOException;

import org.json.JSONObject;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CreateOrderServlet")
public class CreateOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Replace with your Razorpay Test Keys
    private static final String KEY_ID = System.getenv("KEY_ID_RAZOR");
    private static final String KEY_SECRET = System.getenv("KEY_SECRET_RAZOR");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            RazorpayClient client = new RazorpayClient(KEY_ID, KEY_SECRET);

            JSONObject options = new JSONObject();
            options.put("amount", 99900);          // ₹999 = 99900 paise
            options.put("currency", "INR");
            options.put("receipt", "txn"+System.currentTimeMillis());

            Order order = client.orders.create(options);

            request.setAttribute("orderId", order.get("id"));
            request.setAttribute("keyId", KEY_ID);
            request.getSession().setAttribute("razorpayOrderId", order.get("id"));


            RequestDispatcher rd = request.getRequestDispatcher("Premium.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Unable to create Razorpay Order", e);
        }
    }
}
