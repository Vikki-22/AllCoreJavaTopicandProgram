package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class prog4th {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		//driver load
		Class.forName("com.mysql.cj.jdbc.Driver");
		// connection create 
		Connection con = DriverManager.getConnection(
				"jdbc:mysql://localhost:3306/backend", "root", "Vikki@2004");
		// create statement
		
		
		Statement st=con.createStatement();
		
//		Statement st2=con.createStatement();
//		execute insert statement
//		int i=st2.executeUpdate("insert into students (id , name , age , rollno) values (5,'Ravikant',25,105),(6,'Maniya',26,106)");
//		System.out.println();
		// execute statement
		ResultSet rs=st.executeQuery("select * from students");
		while(rs.next()) {
			int id=rs.getInt("id");
			String name=rs.getNString("name");
			int age=rs.getInt("age");
			int rollno=rs.getInt("rollno");
			
			System.out.println(id +"\t\t" +name +"\t\t" +age +"\t\t" +rollno +"\t");
			
		}
		// connection close
		
	}

}
