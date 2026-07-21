package com.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.project.model.UserPayment;
import com.project.util.DB_Connection;

public class PaymentDAO 
{
	Connection con=DB_Connection.getConnection();
	public int getID(String email)
	{
		int userID=-1;
		try
		{
			String query="SELECT id FROM users WHERE email=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setString(1,email);
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
				userID=rs.getInt("id");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return userID;
	}
	public boolean savePayment(UserPayment user,int userID,double amount,String status)
	{
		try
		{
			String query="INSERT INTO payments(user_id,order_id,payment_id,amount,status)VALUES(?,?,?,?,?)";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1,userID);
			ps.setString(2,user.getOriginalOrderID());
			ps.setString(3, user.getPaymentID());
			ps.setDouble(4,amount);
			ps.setString(5,status);
			int row=ps.executeUpdate();
			return row>0;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return false;
		}
		
	}
	public boolean updateUserAsPremium(int userID)
	{
		try
		{
			String query="UPDATE users SET is_premium= TRUE WHERE id=?";
			PreparedStatement ps=con.prepareStatement(query);
			ps.setInt(1,userID);
			int row=ps.executeUpdate();
			return row>0;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return false;
		}
		
	}
	
	
}
