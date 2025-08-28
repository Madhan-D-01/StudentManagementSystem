package DB;

import java.sql.*;
public class StudentDB {
	private static final String Url = "jdbc:mysql://localhost:3306/student_db";
	private static final String User = "root";
	private static final String Password = "Madhan";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(Url,User,Password);
	}
}
