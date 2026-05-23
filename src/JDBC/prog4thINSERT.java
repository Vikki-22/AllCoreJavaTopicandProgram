package JDBC;

import java.sql.*;

public class prog4thINSERT {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		  // driver load
  	  Class.forName("com.mysql.cj.jdbc.Driver");
  	  // create connection
  	  Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/backend", "root", "Vikki@2004");
  	  // create statement 
  	  Statement stmt= con.createStatement();
  	 Statement stmt2= con.createStatement();
  	  //execute query
  	  int i= stmt.executeUpdate("insert into students(id,name,age,rollno ) values(4,'Prince',20,104)");
  	  try {
		System.out.println(i !=0 ?"success" :"something went wrong");
	} catch (Exception e) {
		e.printStackTrace();
	}
  	  
  	int a= stmt.executeUpdate("delete from students where id=2");
	  try {
		System.out.println(a !=0 ?"success" :"something went wrong");
	} catch (Exception e) {
		e.printStackTrace();
	}
	}

}
