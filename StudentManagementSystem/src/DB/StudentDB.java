package DB;

import java.sql.*;
public class StudentDB {
	private static final String Url = "jdbc:mysql://localhost:3306/*****";
	private static final String User = "****";
	private static final String Password = "****";
	
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(Url,User,Password);
	}
}
