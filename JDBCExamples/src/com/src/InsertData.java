package com.src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertData {
	
	
		public static void main(String[] args) throws ClassNotFoundException, SQLException {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Demodbc","root","root");
			Statement stmt=con.createStatement();
			
			int i =stmt.executeUpdate("update Stud set name='Pavan' where id=2");
			con.close();
		}

	}

