package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestExDemo15 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		System.out.println("main method started !");
//		Step1  : Loading the Driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver class loaded successfully !!");

//		Step2  : Establish the Connection to DB 
		// Unhandled exception type SQLException
		//Attempts to establish a connection to the given database URL. 
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sbdata", "root1", "root");

//		Step3  :  Create a Statement Object 
		//Creates a Statement object for sending SQL statements to the database. 
		Statement stmt = con.createStatement();

//		Step4  :  Create a ResultSet Object and retrieve the data 
		String sql = "select * from user1";
		ResultSet rs = stmt.executeQuery(sql);

		while (rs.next()) {

			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));

			System.out.println(rs.getInt(3));
			System.out.println(rs.getString(4));
			System.out.println(rs.getString(5));
			System.out.println("**************************");

		}

//		Step5  :  Close all the connections 
	}
}
