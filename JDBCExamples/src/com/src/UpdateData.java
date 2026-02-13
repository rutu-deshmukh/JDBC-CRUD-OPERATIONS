package com.src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateData {
	
		
			public static void main(String[] args) throws ClassNotFoundException, SQLException {
				Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/Demodbc","root","root");
				Statement stmt=con.createStatement();
				
				int i =stmt.executeUpdate("insert into Stud  values('Rutu',2,'Pune')");
				int j =stmt.executeUpdate("insert into Stud  values('Aishu',3,'Pune')");
				int k =stmt.executeUpdate("insert into Stud  values('Kalpana',4,'Pune')");
				con.close();
			}

		}


