package DB;

import java.sql.*;
public class StudentDB {
	private static final String Url = "jdbc:mysql://localhost:3306/student_db";
	private static final String User = "your_username";
	private static final String Password = "your_password";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(Url,User,Password);
	}
}
