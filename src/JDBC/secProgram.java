package JDBC;

import java.sql.*;

public class secProgram {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		
		//step1 : driver load
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//step2 : connection create
		
	    Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "Vikki@2004");
		//step3 : create statement 
	    Statement stmt = con.createStatement();   
	   
		//step4 : execute Query
	
	    ResultSet rs = stmt.executeQuery("SELECT * FROM employee");  
		
		
		 
		 while(rs.next()) {
			 int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                long mobile = rs.getLong("mobile");
                String dob = rs.getString("dob");
                String location = rs.getString("location");

                System.out.println(id +  " " + name + "  " + age + " " + mobile  + " " + dob +" " +location);
		 
		 }		
	}
}
