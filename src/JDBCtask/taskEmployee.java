package JDBCtask;




import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;
public class taskEmployee {

	static Scanner sc = new Scanner(System.in);

	// ================= MENU =================

	public static int menu() {

		System.out.println("\n========= EMPLOYEE MANAGEMENT =========");

		System.out.println("Enter 1 : Insert Employee");
		System.out.println("Enter 2 : Read Employee");
		System.out.println("Enter 3 : Update Employee");
		System.out.println("Enter 4 : Delete Employee");
		System.out.println("Enter 5 : Sort By Salary");
		System.out.println("Enter 6 : Exit");

		System.out.println("--------------------------------------");

		return sc.nextInt();
	}

	// ================= INSERT =================

	public static void insert() {

		try {

			Connection con = taskConnection.getConnection();

			Statement stmt = con.createStatement();

			System.out.println("Enter Id : ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter Name : ");
			String name = sc.nextLine();

			System.out.println("Enter Age : ");
			int age = sc.nextInt();

			System.out.println("Enter Salary : ");
			int salary = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter Email : ");
			String email = sc.nextLine();

			String query = String.format(
					"insert into employee values(%d,'%s',%d,%d,'%s')",
					id, name, age, salary, email);

			int i = stmt.executeUpdate(query);

			System.out.println(i != 0 ? "INSERTED SUCCESSFULLY" : "NOT INSERTED");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	// ================= READ =================

	public static void readData() {

		try {

			Connection con = taskConnection.getConnection();

			Statement stmt = con.createStatement();

			String query = "select * from employee";

			ResultSet rs = stmt.executeQuery(query);

			System.out.println("\n========== EMPLOYEE DATA ==========");

			while (rs.next()) {

				System.out.println("Id      : " + rs.getInt("id"));
				System.out.println("Name    : " + rs.getString("name"));
				System.out.println("Age     : " + rs.getInt("age"));
				System.out.println("Salary  : " + rs.getInt("salary"));
				System.out.println("Email   : " + rs.getString("email"));

				System.out.println("----------------------------------");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	// ================= UPDATE =================

	public static void updateData() {

		try {

			Connection con = taskConnection.getConnection();

			Statement stmt = con.createStatement();

			System.out.println("Enter Employee Id : ");
			int id = sc.nextInt();

			System.out.println("Enter New Salary : ");
			int salary = sc.nextInt();

			String query = String.format(
					"update employee set salary=%d where id=%d",
					salary, id);

			int i = stmt.executeUpdate(query);

			System.out.println(i != 0 ? "UPDATED SUCCESSFULLY" : "NOT UPDATED");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	// ================= DELETE =================

	public static void deleteData() {

		try {

			Connection con = taskConnection.getConnection();

			Statement stmt = con.createStatement();

			System.out.println("Enter Employee Id : ");
			int id = sc.nextInt();

			String query = String.format(
					"delete from employee where id=%d",
					id);

			int i = stmt.executeUpdate(query);

			System.out.println(i != 0 ? "DELETED SUCCESSFULLY" : "NOT DELETED");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	// ================= SORT BY SALARY =================

	public static void sortBySalary() {

		try {

			Connection con = taskConnection.getConnection();

			Statement stmt = con.createStatement();

			String query = "select * from employee order by salary asc";

			ResultSet rs = stmt.executeQuery(query);

			System.out.println("\n====== SORTED BY SALARY ======");

			while (rs.next()) {

				System.out.println("Id      : " + rs.getInt("id"));
				System.out.println("Name    : " + rs.getString("name"));
				System.out.println("Age     : " + rs.getInt("age"));
				System.out.println("Salary  : " + rs.getInt("salary"));
				System.out.println("Email   : " + rs.getString("email"));

				System.out.println("----------------------------------");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	// ================= START =================

	public static void start() {

		while (true) {

			int choice = menu();

			switch (choice) {

			case 1:
				insert();
				break;

			case 2:
				readData();
				break;

			case 3:
				updateData();
				break;

			case 4:
				deleteData();
				break;

			case 5:
				sortBySalary();
				break;

			case 6:
				System.out.println("EXIT SUCCESSFULLY");
				return;

			default:
				System.out.println("Invalid Choice");
			}
		}
	}

	// ================= MAIN =================

	public static void main(String[] args) {

		start();
	}
}