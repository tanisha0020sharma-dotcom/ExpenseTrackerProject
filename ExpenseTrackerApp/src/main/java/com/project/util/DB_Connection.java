package com.project.util;
import java.sql.*;
public class DB_Connection 
{
		public static Connection getConnection()
		{
			Connection con=null;
			try
			{
				Class.forName("com.mysql.cj.jdbc.Driver");
				con=DriverManager.getConnection(
						"jdbc:mysql://localhost:3306/ExpenseTracker",
	                   	"root",
	                    "root@1234"
						);
				if(con!=null)
				{
					System.out.println("Connection Successfull.");
				}
			}
			catch(Exception e)
			{
				System.out.println("Connection Failed."+e);
			}
		return con;
		}

}
