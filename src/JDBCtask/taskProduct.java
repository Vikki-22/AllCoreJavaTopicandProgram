package JDBCtask;



import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class taskProduct {

	static Scanner sc = new Scanner(System.in);

	// ================= MENU =================

	public static int menu() {

		System.out.println("\n========= PRODUCT MANAGEMENT =========");

		System.out.println("Enter 1 : Insert Product");
		System.out.println("Enter 2 : Read Product");
		System.out.println("Enter 3 : Update Product");
		System.out.println("Enter 4 : Delete Product");
		System.out.println("Enter 5 : Sort By Price");
		System.out.println("Enter 6 : Exit");

		System.out.println("--------------------------------------");

		return sc.nextInt();
	}

	// ================= INSERT =================

	public static void insert() {

		try {

			Connection con = taskConnection.getConnection();

			Statement stmt = con.createStatement();

			System.out.println("Enter Product Id : ");
			int id = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter Product Name : ");
			String name = sc.nextLine();

			System.out.println("Enter Rating : ");
			double rating = sc.nextDouble();

			System.out.println("Enter Price : ");
			int price = sc.nextInt();
			sc.nextLine();

			System.out.println("Enter Description : ");
			String description = sc.nextLine();

			System.out.println("Enter Stocks : ");
			int stocks = sc.nextInt();

			String query = String.format(
					"insert into product values(%d,'%s',%f,%d,'%s',%d)",
					id, name, rating, price, description, stocks);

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

			String query = "select * from product";

			ResultSet rs = stmt.executeQuery(query);

			System.out.println("\n========== PRODUCT DATA ==========");

			while (rs.next()) {

				System.out.println("Id          : " + rs.getInt("id"));
				System.out.println("Name        : " + rs.getString("name"));
				System.out.println("Rating      : " + rs.getDouble("rating"));
				System.out.println("Price       : " + rs.getInt("price"));
				System.out.println("Description : " + rs.getString("description"));
				System.out.println("Stocks      : " + rs.getInt("stocks"));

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

			System.out.println("Enter Product Id : ");
			int id = sc.nextInt();

			System.out.println("Enter New Price : ");
			int price = sc.nextInt();

			String query = String.format(
					"update product set price=%d where id=%d",
					price, id);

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

			System.out.println("Enter Product Id : ");
			int id = sc.nextInt();

			String query = String.format(
					"delete from product where id=%d",
					id);

			int i = stmt.executeUpdate(query);

			System.out.println(i != 0 ? "DELETED SUCCESSFULLY" : "NOT DELETED");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	// ================= SORT BY PRICE =================

	public static void sortByPrice() {

		try {

			Connection con = taskConnection.getConnection();

			Statement stmt = con.createStatement();

			String query = "select * from product order by price asc";

			ResultSet rs = stmt.executeQuery(query);

			System.out.println("\n====== SORTED BY PRICE ======");

			while (rs.next()) {

				System.out.println("Id          : " + rs.getInt("id"));
				System.out.println("Name        : " + rs.getString("name"));
				System.out.println("Rating      : " + rs.getDouble("rating"));
				System.out.println("Price       : " + rs.getInt("price"));
				System.out.println("Description : " + rs.getString("description"));
				System.out.println("Stocks      : " + rs.getInt("stocks"));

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
				sortByPrice();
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