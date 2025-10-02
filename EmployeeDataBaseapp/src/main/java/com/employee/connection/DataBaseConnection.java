package com.employee.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DataBaseConnection {

		private static Connection connection;
		 public  static Connection getConnection() {
			 try {
				 if(connection==null) {
					 Class.forName("com.mysql.cj.jdbc.Driver");
					 connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employdata","root","root");
					 
				 }
				 
			 }catch(Exception e) {
				 e.getMessage();
			 }
			return  connection;
		}
		public PreparedStatement prepareStatement(String sql) {
			// TODO Auto-generated method stub
			return null;
		}

		
		
	
}
