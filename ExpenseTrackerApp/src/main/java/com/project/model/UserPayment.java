package com.project.model;
public class UserPayment 
{
	private String paymentID;
	private String Browser_OrderID;
	private String signature;
	private String email;
	private String originalOrderID; 
	public UserPayment(String paymentID,String Browser_OrderID,String signature,String originalOrderID,String email)
	{
		this.paymentID=paymentID;
		this.Browser_OrderID=Browser_OrderID;
		this.signature=signature;
		this.email=email;
		this.originalOrderID=originalOrderID;
	}
	public String getPaymentID()
	{
		return paymentID;
	}
	public String getBrowser_OrderID()
	{
		return Browser_OrderID;
	}
	public String getSignature()
	{
		return signature;
	}
	public String getEmail()
	{
		return email;
	}
	public String getOriginalOrderID()
	{
		return originalOrderID;
	}

}
