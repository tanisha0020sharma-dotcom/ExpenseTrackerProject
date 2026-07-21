package com.project.dao;

import com.project.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.project.util.DB_Connection;

public class UserExpenseDAO 
{
	Connection con=DB_Connection.getConnection();
	public boolean addExpenseData(UserExpense user) throws Exception
	{
		String insertQuery="INSERT INTO UserExpenses(uid,title,amount,expense_date,category,email) VALUES(?,?,?,?,?,?)";
		String updateQuery="UPDATE users SET totalExpense = totalExpense + ? WHERE id = ?";
		
		PreparedStatement insertPs=null;
		PreparedStatement updatePs=null;
		try
		{
			con.setAutoCommit(false);
			insertPs=con.prepareStatement(insertQuery);
			insertPs.setInt(1,user.getID());
			insertPs.setString(2,user.getTitle());
			insertPs.setDouble(3,user.getAmount());
			insertPs.setString(4,user.getExpenseDate());
			insertPs.setString(5,user.getCategory());
			insertPs.setString(6,user.getEmail());
			int expenseRow=insertPs.executeUpdate();
			if(expenseRow==0)
			{
				throw new Exception("Unable to add Expense!");
			}
			updatePs=con.prepareStatement(updateQuery);
			updatePs.setDouble(1, user.getAmount());
			updatePs.setInt(2, user.getID());
			int updatedRow=updatePs.executeUpdate();
			if(updatedRow==0)
			{
				throw new Exception("Unable to update total expense!");
			}
			con.commit();
			return true;
			
			
		}
		catch(Exception e)
		{
			try
			{
				con.rollback();
			}
			catch(Exception rollbackException)
			{
				rollbackException.printStackTrace();
			}
			throw e;
		}
		finally
	    {
	        if(insertPs!=null)
	        {
	            insertPs.close();
	        }

	        if(updatePs!=null)
	        {
	            updatePs.close();
	        }
	        con.setAutoCommit(true);
	    }	
		
	}
	public List<UserExpense> getExpenseDetails(int uid) throws Exception
	{
		List<UserExpense> userExpenseList=new ArrayList<>();
		String query="SELECT * FROM UserExpenses WHERE uid=? ORDER BY id DESC";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1, uid);
		ResultSet rs=ps.executeQuery();
		while(rs.next())
		{
			UserExpense e=new UserExpense(
					rs.getInt("id"),
					rs.getString("title"),
					rs.getDouble("amount"),
					rs.getString("expense_date"),
					rs.getString("category")
					);
			userExpenseList.add(e);
		}
		return userExpenseList;
	}
	public boolean DeleteExpenseData(int id) throws Exception
	{
		String query="DELETE FROM UserExpenses where id=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setInt(1,id);
		int row=ps.executeUpdate();
		return (row>0);
	}
	public boolean UpdateExpenseData(UserExpense user) throws Exception
	{
		String query="UPDATE UserExpenses SET title=?,amount=?,expense_date=?,category=? WHERE id=?";
		PreparedStatement ps=con.prepareStatement(query);
		ps.setString(1,user.getTitle());
		ps.setDouble(2,user.getAmount());
		ps.setString(3,user.getExpenseDate());
		ps.setString(4,user.getCategory());
		ps.setInt(5,user.getID());
		int row=ps.executeUpdate();
		return (row>0);
	}
	

}
