package com.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;

import com.project.util.DB_Connection;

public class PasswordResetDAO 
{

    public boolean saveToken(String email, String token, LocalDateTime expiryTime)
    {
        boolean status = false;

        Connection con = null;
        PreparedStatement ps1 = null;
        PreparedStatement ps2 = null;

        String deleteOldTokenQuery = "DELETE FROM password_reset WHERE email = ?";
        String insertQuery = "INSERT INTO password_reset(email, token, expiry) VALUES(?, ?, ?)";

        try
        {
            con = DB_Connection.getConnection();

            ps1 = con.prepareStatement(deleteOldTokenQuery);
            ps1.setString(1, email);
            ps1.executeUpdate();

            ps2 = con.prepareStatement(insertQuery);
            ps2.setString(1, email);
            ps2.setString(2, token);
            ps2.setTimestamp(3, Timestamp.valueOf(expiryTime));

            int rows = ps2.executeUpdate();

            if(rows > 0)
            {
                status = true;
            }

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }

    public String verifyToken(String token)
    {
        String email = null;
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        String query = "SELECT email, expiry FROM password_reset WHERE token = ?";

        try
        {
            con = DB_Connection.getConnection();

            ps = con.prepareStatement(query);
            ps.setString(1, token);

            rs = ps.executeQuery();

            if(rs.next())
            {
                LocalDateTime expiryTime = rs.getTimestamp("expiry").toLocalDateTime();

                if(expiryTime.isAfter(LocalDateTime.now()))
                {
                    email = rs.getString("email");
                }
            }

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return email;
    }

    public boolean deleteToken(String token)
    {
        boolean status = false;

        Connection con = null;
        PreparedStatement ps = null;

        String sql = "DELETE FROM password_reset WHERE token = ?";

        try
        {
            con = DB_Connection.getConnection();

            ps = con.prepareStatement(sql);
            ps.setString(1, token);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                status = true;
            }

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return status;
    }
}