package JDBC;

import java.beans.Statement;
import java.sql.Connection;
import java.util.Scanner;
import java.sql.*;

public class methodJDBC {
	
	 static Scanner sc  =new Scanner(System.in);
	
	public static int menu () {
		System.out.println("Enter 1 : for reed data....");
		System.out.println("Enter 2 : for update data....");
		System.out.println("Enter 3 : for delete data....");
		System.out.println("Enter 4 : for insert data....");
		System.out.println("Enter 5 : for exit....");
		System.out.println("------------------------------------------------");
		return sc.nextInt();
	}
	
	public static void insert(){
		
		sc.nextLine();
		System.out.println("enter id");
		int id=sc.nextInt();
		System.out.println("enter name ");
		String name = sc.nextLine();
		sc.nextLine();
		System.out.println(" enter Age  ");
		int age=sc.nextInt();
		sc.nextLine();
		System.out.println("enter roll no");
		int rollno=sc.nextInt();
		sc.nextLine();
		
		try {
			Connection con =main1prog.getConnection();
			Statement stmt=(Statement) con.createStatement();
			String query= String.format("insert into students (id , name , age , rollno) values (%d,%s,%d,%d)", id,name,age,rollno);
			int i=((java.sql.Statement) stmt).executeUpdate(query);
			System.out.println(i !=0 ?"SUCCES" : "something wwent wrong");
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public static void start()
	{
		while(true) {
			int choice= menu();
			switch (choice) {
			case 1:
				System.out.println("reed all data");
				break;
			case 2:
				System.out.println("update data");
				break;
			case 3:
				System.out.println("delete data");
				break;
			case 4:
				insert();
				break;
			case 5:
				System.out.println("exit....");
				return;
			default:
				System.out.println("");
			}
		}
	}
	
	public static void main(String[] args) {
		start();
	}
}
