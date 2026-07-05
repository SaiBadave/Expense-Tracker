package com.twd.expensetracker.connection;


import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	
	public static Connection con=null;
	
	public static Connection dbConnection()
	{
		try {
		Class.forName("com.mysql.jdbc.Driver");
        con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","123456789");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		
		return con;
	}
	

}
