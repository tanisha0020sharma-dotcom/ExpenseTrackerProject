package com.project.service;
import com.project.model.*;



import com.project.dao.*;
public class UserService 
{
	public boolean isPremium(User user) throws Exception
	{
	    UserDAO dao = new UserDAO();
	    return dao.isPremium(user);
	}
	public void register(User user) throws Exception
	{
		validateSignDetails(user);
		UserDAO d=new UserDAO();
		d.insertAll(user);
	}
	public String login(User user) throws Exception
	{
		validateLoginDetails(user);
		UserDAO d=new UserDAO();
		return (d.getDetails(user));
	}
	public int getLoginID(User user) throws Exception
	{
		
		UserDAO d=new UserDAO();
		return (d.readUserID(user));
	}
	public boolean verifyEmail(User user) throws Exception
	{
		validateEmail(user);
		UserDAO d=new UserDAO();
		return (d.checkEmail(user));
	}
	private void validateSignDetails(User user) throws Exception
	{
		if(isBlank(user.getName()))
		{
			throw new Exception("Enter Name!");
		}
		if(isBlank(user.getEmail()))
		{
			throw new Exception("Enter Email!");
		}
		if(!user.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
		{
			throw new Exception("Enter valid email!)");
		}
		if(isBlank(user.getPass()))
		{
			throw new Exception("Enter Password!");
		}
		/*if(!user.getPass().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{6,8}$"))
		{
			throw new Exception("Weark Password!(password must contain one Lowercase, Uppercase, Special character, and letters.)");
		}*/
	}
	private void validateLoginDetails(User user) throws Exception
	{
		if(isBlank(user.getEmail()))
		{
			throw new Exception("Enter Email!");
		}
		else if(isBlank(user.getPass()))
		{
			throw new Exception("Enter Password!");
		}
	}
	private void validateEmail(User user) throws Exception
	{
		if(isBlank(user.getEmail()))
		{
			throw new Exception("Enter Email!");
		}
	}
	//only validation not updation
	public void validateResetDetails(User user) throws Exception
	{
		if(isBlank(user.getNewPass()))
		{
			throw new Exception("Enter Password!");
		}
		/*if(!user.getNewPass().matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{6,8}$"))
		{
			throw new Exception("Weark Password!(password must contain one Lowercase, Uppercase, Special character, and letters.)");
		}*/
		if(isBlank(user.getConPass()))
		{
			throw new Exception("Enter password to confirm!");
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
