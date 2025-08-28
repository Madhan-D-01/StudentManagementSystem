package StudentDAO;

import DB.StudentDB;
import Student.Student;

import java.sql.*;
import java.sql.Date;
import java.util.*;

public class StudentDAO {
	public boolean createstudent(Student student) {
		String sql = "INSERT INTO student (id, name, age, email, dob, phone, address, branch) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
		try (Connection conn = StudentDB.getConnection(); 
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, student.getId());
			ps.setString(2, student.getName());
			ps.setString(3, student.getAge());
			ps.setString(4, student.getEmail());
			ps.setDate(5, new java.sql.Date(student.getDob().getTime()));
			ps.setString(6, student.getPhone());
			ps.setString(7, student.getAddress());
			ps.setString(8, student.getBranch());

			int rows = ps.executeUpdate();
			return rows > 0;
		} catch (SQLException e) {
			System.out.println("Error creating student: " + e.getMessage());
			return false;
		}
	}

	public Student getstudentbyid(int id) {
		String sql = "SELECT * FROM STUDENT WHERE ID = ?";
		try (Connection conn = StudentDB.getConnection(); 
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				return new Student(rs.getInt("id"), rs.getString("name"), rs.getString("age"), rs.getString("email"),
						rs.getDate("dob"), rs.getString("phone"), rs.getString("address"), rs.getString("branch"));
			}
		} catch (SQLException e) {
			System.err.println("Error fetching student: " + e.getMessage());
		}
		return null;
	}

	public boolean deletestudent(int id) {
		String sql = "DELETE FROM STUDENT WHERE ID = ?";
		try (Connection conn = StudentDB.getConnection(); 
				PreparedStatement ps = conn.prepareStatement(sql)) {
			ps.setInt(1, id);
			int rows = ps.executeUpdate();
			return rows > 0;
		} catch (SQLException e) {
			System.err.println("Error fetching student: " + e.getMessage());
			return false;
		}
	}
	public boolean updateStudent(Student student) {
	    String sql = "UPDATE student SET name=?, age=?, email=?, dob=?, phone=?, address=?, branch=? WHERE id=?";
	    try (Connection conn = StudentDB.getConnection();
	         PreparedStatement ps = conn.prepareStatement(sql)) {

	        ps.setString(1, student.getName());
	        ps.setString(2, student.getAge());
	        ps.setString(3, student.getEmail());
	        ps.setDate(4, new java.sql.Date(student.getDob().getTime()));
	        ps.setString(5, student.getPhone());
	        ps.setString(6, student.getAddress());
	        ps.setString(7, student.getBranch());
	        ps.setInt(8, student.getId());

	        int rows = ps.executeUpdate();
	        return rows > 0;
	    } catch (SQLException e) {
	        System.err.println("Error updating student: " + e.getMessage());
	        return false;
	    }
	}


	public List<Student> getallStudents(){
		List<Student> students = new ArrayList<Student>();
		String sql = "SELECT * FROM STUDENT";
		try (Connection conn = StudentDB.getConnection(); 
				Statement stmt = conn.createStatement()){
			ResultSet rs = stmt.executeQuery(sql);
			while(rs.next()) {
				Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("age"),
                        rs.getString("email"),
                        rs.getDate("dob"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("branch")
                );
                students.add(s);
			}
		}
		catch (SQLException e) {
            System.err.println("Error fetching all students: " + e.getMessage());
        }
        return students;
	}
}
