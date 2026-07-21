package com.project.service;
import com.project.dao.*;
import com.project.model.*;
public class UserExpenseService 
{
	public boolean addUserExpense(UserExpense user) throws Exception
	{
		validateExpenseDetails(user);
		UserExpenseDAO d=new UserExpenseDAO();
		return (d.addExpenseData(user));	
	}
	public boolean DeleteExpense(String id) throws Exception
	{
		validateDeleteID(id);
		int Delete_id=Integer.parseInt(id);
		UserExpenseDAO d=new UserExpenseDAO();
		return (d.DeleteExpenseData(Delete_id));	
	}
	public boolean UpdateExpense(UserExpense user) throws Exception
	{
		validateExpenseDetails(user);
		UserExpenseDAO d=new UserExpenseDAO();
		return (d.UpdateExpenseData(user));	
	}
	private void validateExpenseDetails(UserExpense user) throws Exception
	{
		if(isBlank(user.getTitle()))
		{
			throw new Exception("Enter Title!");
		}
		if(user.getAmount()<=0)
		{
			throw new Exception("Enter Valid Amount!");
		}
		if(isBlank(user.getExpenseDate()))
		{
			throw new Exception("Enter Expense Date!");
		}
		if(isBlank(user.getCategory()))
		{
			throw new Exception("Enter Category!");
		}
	}
	private void validateDeleteID(String id) throws Exception
	{
		if(isBlank(id))
		{
			throw new Exception("Expense not found!");
		}
	}
	private boolean isBlank(String detail) 
	{
		if(detail==null || detail.trim().isEmpty())
		{
			return true;
		}
		return false;
	}

}
