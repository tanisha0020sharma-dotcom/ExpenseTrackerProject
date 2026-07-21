package com.project.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.project.util.*;
import com.project.model.*;
public class UserDAO 
{
	Connection con=DB_Connection.getConnection();
	public void insertAll(User user) throws Exception
	{
		String query="INSERT INTO users(name,email,password) VALUES(?,?,?)";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,user.getName());
		ps.setString(2,user.getEmail());
		ps.setString(3,user.getPass());
		ps.executeUpdate();
	}
	
	public String getDetails(User user) throws Exception
	{
		String query="SELECT password FROM users WHERE email=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, user.getEmail());
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			return rs.getString("password");
		}
		else
		{
			return "";
		}
	}
	public int readUserID(User user) throws Exception
	{
		String query="SELECT id FROM users WHERE email=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, user.getEmail());
		ResultSet rs=ps.executeQuery();
		if(rs.next())
		{
			return rs.getInt("id");
		}
		else
		{
			return -1;
		}
		
	}
	public boolean isPremium(User user) throws Exception
	{
	    String query = "SELECT is_premium FROM users WHERE email=?";

	    PreparedStatement ps = con.prepareStatement(query);
	    ps.setString(1, user.getEmail());
	    

	    ResultSet rs = ps.executeQuery();

	    if(rs.next())
	    {
	        return rs.getBoolean("is_premium");
	        
	    }
	    System.out.println("hie"+rs.next());
	    return false;
	}
	public boolean checkEmail(User user) throws Exception
	{
		String query="SELECT * FROM users WHERE email=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, user.getEmail());
		ResultSet rs=ps.executeQuery();
		return rs.next();
	}
	public boolean updatePass(User user, String email) throws Exception
	{
		String query="UPDATE users SET password=? WHERE email=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1, user.getNewPass());
		ps.setString(2, email);
		int rows=ps.executeUpdate();
		return rows>0;
	}
	public List<User> getLeaderBoard() throws Exception
	{
		List<User> users=new ArrayList<>();
		String query="SELECT name, email, totalExpense FROM users ORDER BY totalExpense DESC";
		PreparedStatement ps=con.prepareStatement(query);
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
			User u=new User(
					rs.getString("name"),
					rs.getString("email"),
					rs.getDouble("totalExpense")
					);
			users.add(u);
		}
		return users;
	}
	
	
	
	
}
