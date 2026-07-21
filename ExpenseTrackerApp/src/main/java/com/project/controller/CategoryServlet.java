package com.project.controller;
import jakarta.servlet.annotation.WebServlet;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/CategoryServlet")
public class CategoryServlet extends HttpServlet 
{
	private static final String AIlink = "https://api.groq.com/openai/v1/chat/completions";
	private static final List<String> VALID_CATEGORIES =
			List.of(
					"Food",
					"Transport",
					"Shopping",
					"Entertainment",
					"Healthcare",
					"Education",
					"Utilities",
					"Travel",
					"Bills",
					"Groceries",
					"Personal Care",
					"Salary",
					"Investment",
					"Rent",
					"Others"
					);

    private String apiKey;
    
    @Override
    public void init() throws ServletException {
        //environment variable (secuirty purposes)
    	apiKey = System.getenv("MyApiKey");
    	
        if (apiKey != null) {
            apiKey = apiKey.trim();
        }
        //testing 
        System.out.println("KEY IS: [" + apiKey + "]");
        System.out.println("KEY LENGTH: " + (apiKey != null ? apiKey.length() : "null"));
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/plain");
        response.setCharacterEncoding("UTF-8");

        if (apiKey == null || apiKey.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("API Key not found");
            return;
        }

        String expense = request.getParameter("expense");
        if (expense == null || expense.trim().isEmpty()) {
        	//http code  
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("Invalid Expense");
            return;
        }

        String prompt =
        	    "You are an AI expense classifier.\n\n" +
        	    "Given an expense title, classify it into exactly one of the following categories:\n" +
        	    "Food, Transport, Shopping, Entertainment, Healthcare, Education, Utilities, " +
        	    "Travel, Bills, Groceries, Personal Care, Salary, Investment, Rent, Others.\n\n" +
        	    "Rules:\n" +
        	    "- Return exactly one category.\n" +
        	    "- No explanation.\n" +
        	    "- No punctuation.\n" +
        	    "- If uncertain, return Others.\n\n" +
        	    "Expense: " + expense.trim();
        HttpURLConnection conn = null;
        try {
            URL url = new URL(AIlink);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + apiKey);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(10000);
            conn.setDoOutput(true);

            String requestBody = buildRequestBody(prompt);

            try (OutputStream os = conn.getOutputStream()) {
                os.write(requestBody.getBytes(StandardCharsets.UTF_8));
            }

            int statusCode = conn.getResponseCode();
            String result = readResponse(conn, statusCode);

            if (statusCode != 200) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write("API Error: " + result);
                return;
            }

            String category = parseCategory(result);
            response.getWriter().write(category);

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("Server Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (conn != null) conn.disconnect();
        }
    }
    private String buildRequestBody(String prompt) {
        JsonObject message = new JsonObject();
        message.addProperty("role", "user");
        message.addProperty("content", prompt);

        JsonArray messages = new JsonArray();
        messages.add(message);

        JsonObject body = new JsonObject();
        
        body.addProperty("model", "llama-3.3-70b-versatile");
        body.add("messages", messages);
        body.addProperty("max_tokens", 10);

        return body.toString();
    }
    private String readResponse(HttpURLConnection conn, int statusCode) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(
                statusCode == 200 ? conn.getInputStream() : conn.getErrorStream(),
                StandardCharsets.UTF_8));

        StringBuilder result = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            result.append(line);
        }
        br.close();
        return result.toString();
    }
    private String parseCategory(String jsonResponse) {
        try {
            JsonObject json = JsonParser.parseString(jsonResponse).getAsJsonObject();
            String category = json.getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content")
                    .getAsString()
                    .trim()
                    .split("\\s+")[0];

            return VALID_CATEGORIES.contains(category)
            	       ? category
            	       : "Others";
        } catch (Exception e) {
            e.printStackTrace();
            return "Other";
        }
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	
}
