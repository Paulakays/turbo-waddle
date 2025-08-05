package application;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

	private static Connection conn;
	private static final String url = "jdbc:postgresql://localhost:5432/todolistapp";
	private static final String user = "postgres";
	private static final String password = "2001";

	public static Connection connect() throws SQLException {
		if (conn == null || conn.isClosed()) {
			conn = DriverManager.getConnection(url, user, password);
			System.out.println("Connection is established");

		}
		return conn;
	}

	public static void disconect() throws SQLException {
		if (conn != null && !conn.isClosed()) {
			conn.close();
			System.out.println("Connection is terminated");
		}
	}
}
