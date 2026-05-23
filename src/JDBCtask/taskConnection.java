package JDBCtask;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class taskConnection {

	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String URL = "jdbc:mysql://localhost:3306/backend";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Vikki@2004";

	public static Connection getConnection() {

		Connection con = null;

		try {

			Class.forName(DRIVER);

			con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			System.out.println("Connection Success....");

		} catch (ClassNotFoundException | SQLException e) {

			e.printStackTrace();
		}

		return con;
	}

	public static void main(String[] args) {

		getConnection();
	}
}
