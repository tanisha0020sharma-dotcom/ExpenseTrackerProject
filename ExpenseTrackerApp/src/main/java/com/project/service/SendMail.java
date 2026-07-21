package com.project.service;

import java.time.LocalDateTime;
import java.util.Properties;
import java.util.UUID;

import com.project.dao.PasswordResetDAO;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class SendMail {

    public boolean sendResetMail(String re_email) {

        final String username = "tanisha0020sharma@gmail.com";
        final String password = "gvbgkuzbcjtapmqp";

        try 
        {

            // Generate Token
            String token = UUID.randomUUID().toString();

            // Expiry Time
            LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(30);

            // Save Token in Database
            PasswordResetDAO dao = new PasswordResetDAO();
            boolean saved = dao.saveToken(re_email, token, expiryTime);

            if (!saved) {
                return false;
            }

            // SMTP Properties
            Properties prop = new Properties();
            prop.put("mail.smtp.host", "smtp.gmail.com");
            prop.put("mail.smtp.port", "587");
            prop.put("mail.smtp.auth", "true");
            prop.put("mail.smtp.starttls.enable", "true");

            // Mail Session
            Session session = Session.getInstance(prop, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });

            // Create Mail
            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(username));

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(re_email));

            String resetLink =
                    "http://localhost:8066/ExpenseTrackerApp/VerifyTokenServlet?token=" + token;

            message.setSubject("Forgot Password - Expense Tracker");

            message.setText(
                    "Hello,\n\n"
                  + "Click the link below to reset your password:\n\n"
                  + resetLink
                  + "\n\nThis link will expire in 30 minutes."
            );

            // Send Mail
            Transport.send(message);

            System.out.println("Email Sent Successfully!");

            return true;

        } 
        catch (MessagingException e) 
        {
            e.printStackTrace();
            return false;
        }
    }
}