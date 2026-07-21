package com.project.service;

import org.json.JSONObject;

import com.project.dao.PaymentDAO;
import com.project.model.*;
import com.razorpay.Utils;

public class UserPaymentService 
{
	private static final String KEY_SECRET =System.getenv("KEY_SECRET_RAZOR");
	
	public boolean Payment(UserPayment user) throws Exception
	{
		validatePaymentDetails(user);
		
		JSONObject attributes = new JSONObject();

        attributes.put("razorpay_order_id",user.getOriginalOrderID());

        attributes.put("razorpay_payment_id",user.getPaymentID());

        attributes.put("razorpay_signature",user.getSignature());

        boolean valid =Utils.verifyPaymentSignature(attributes,KEY_SECRET);

        if (!valid)
        {
            return false;
        }
        
        PaymentDAO dao=new PaymentDAO();
		int userID=dao.getID(user.getEmail());
		if(userID==-1)
        {
			throw new Exception("User record not found!");
        }
		boolean paymentSaved=dao.savePayment(user,userID,999.00,"success");
        boolean userUpdated=dao.updateUserAsPremium(userID);
        
		return paymentSaved && userUpdated;
	}
	private void validatePaymentDetails(UserPayment user) throws Exception
	{
		if (isBlank(user.getPaymentID())|| isBlank(user.getBrowser_OrderID())||isBlank(user.getSignature()) || isBlank(user.getOriginalOrderID()))
        {
            throw new Exception("Invalid Payment Data!");
        }
		if (!user.getOriginalOrderID().equals(user.getBrowser_OrderID()))
        {
			 System.out.println(user.getOriginalOrderID());
			 System.out.println(user.getBrowser_OrderID());
			 throw new Exception("Something went Wrong!");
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
