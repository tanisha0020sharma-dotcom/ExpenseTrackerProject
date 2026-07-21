package com.project.model;

public class UserExpense 
{
	private String email;
	private String title;
	private double amount;
	private String expenseDate;
	private String category;
	private int uid;
	
	public UserExpense(int uid,String title, double amount, String expenseDate,String category,String email)
	{
		this.uid=uid;
		this.title=title;
		this.amount=amount;
		this.expenseDate=expenseDate;
		this.category=category;
		this.email=email;
	}
	public UserExpense(int user_expense_id,String title, double amount, String expenseDate,String category)
	{
		this.uid=user_expense_id;
		this.title=title;
		this.amount=amount;
		this.expenseDate=expenseDate;
		this.category=category;
	}
	public String getEmail()
	{
		return email;
	}
	public String getTitle()
	{
		return title;
	}
	public double getAmount()
	{
		return amount;
	}
	public String getExpenseDate()
	{
		return expenseDate;
	}
	public String getCategory()
	{
		return category;
	}
	public int getID()
	{
		return uid;
	}

}
