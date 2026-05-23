package JDBC;

import java.sql.*;

public class Prog3rd {
      public static void main(String[] args) throws ClassNotFoundException, SQLException {
		  // driver load
    	  Class.forName("com.mysql.cj.jdbc.Driver");
    	  // create connection
    	  Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/mydatabase", "root", "Vikki@2004");
    	  // create statement 
    	  Statement stmt= con.createStatement();
    	  
    	  //execute query
    	  ResultSet rs= stmt.executeQuery("select * from college");
    	  while(rs.next()) {
    		  int id=rs.getInt("sid");
    		  String name=rs.getString("sname");
    		  int age=rs.getInt("sage");
    		  Long mobile=rs.getLong("smo");
    		  String city=rs.getString("scity");
    		  
    		  System.out.println(id +" " +name +" " +age +" "+mobile +" "+city);
    	  }
    	  
    	  //close connection
	}
}
