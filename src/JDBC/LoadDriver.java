package JDBC;

import java.sql.Statement; 
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoadDriver {
	public static void main(String[] args) throws SQLException {
		
		try {
			//step 1 : load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step 2 :connection create
			
			Connection con = DriverManager.getConnection(
					 "jdbc:mysql://localhost:3306/mydatabase", "root", "Vikki@2004");
			
			// step 3 : statement
			
			Statement stmt=(Statement) con.createStatement();
			
			// step 4: execute query 
			 ResultSet rs = ((java.sql.Statement) stmt).executeQuery("SELECT * FROM emp");
			 
			 while(rs.next()) {
				 int id = rs.getInt("eid");
	                String name = rs.getString("ename");
	                int sal = rs.getInt("salary");
	                int dept = rs.getInt("edid");

	                System.out.println(id + " " + name + " " + sal + " " + dept);
			 }
			con.close();
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
