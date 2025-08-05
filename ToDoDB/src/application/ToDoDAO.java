package application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ToDoDAO {
	public static void addTask(String task) throws SQLException {
		Connection conn = DBUtil.connect();
		PreparedStatement stmt = conn.prepareStatement("INSERT INTO tasks (task_name) VALUES (?)");
		stmt.setString(1, task);
		stmt.executeUpdate();

	}
	
	// Select
	// Retrieve all tasks
	public static List<String> getAllTasks() throws SQLException {
	    Connection conn = DBUtil.connect();
	    PreparedStatement stmt = conn.prepareStatement("SELECT task_name FROM tasks");
	    ResultSet rs = stmt.executeQuery();

	    List<String> tasks = new ArrayList<>();
	    while (rs.next()) {
	        tasks.add(rs.getString("task_name"));
	    }

	    return tasks;
	}

	
	// delete selected tasks
	public static void deleteTask(String task) throws SQLException{
		Connection conn = DBUtil.connect();
		PreparedStatement stmt = conn.prepareStatement("DELETE FROM tasks WHERE task_name = ?");
		stmt.setString(1, task);
		stmt.executeUpdate();
	}
	
	// delete all tasks
	public static void deleteAllTasks()throws SQLException{
		Connection conn = DBUtil.connect();
		PreparedStatement stmt = conn.prepareStatement("DELETE FROM tasks");
		stmt.executeUpdate();
	}
}
