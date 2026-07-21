package com.project.model;

public class User 
{
	private String name;
	private String email;
	private String pass;
	private String newPass;
	private String conPass;
	private double totalExpense;
	
	public User()
	{
		
	}
	public User(String name,String email,double totalExpense)
	{
		this.name=name;
		this.email=email;
		this.totalExpense=totalExpense;
	}
	public User(String name,String email,String pass)
	{
		this.name=name;
		this.email=email;
		this.pass=pass;
	}
	public User(String email, String pass)
	{
		this.email=email;
		this.pass=pass;
	}
	public User(String email)
	{
		this.email=email;
	}
	public void set(String newPass, String conPass)
	{
		this.newPass=newPass;
		this.conPass=conPass;
	}
	
	public String getName()
	{
		return name;
	}
	public String getEmail()
	{
		return email;
	}
	public String getPass()
	{
		return pass;
	}
	public String getNewPass()
	{
		return newPass;
	}
	public String getConPass()
	{
		return conPass;
	}
	public double getTotalExpense()
	{
		return totalExpense;
	}
	

}
