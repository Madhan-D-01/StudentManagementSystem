package System;

import DB.StudentDB;
import Student.Student;
import StudentDAO.StudentDAO;

import java.util.*;
import java.sql.*;
import java.sql.Date;
import java.text.*;

public class Main {
	private static final StudentDAO StudentDAO = new StudentDAO();
	private static final SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n--- Student Management System ---");
			System.out.println("1. Create Student");
			System.out.println("2. Update Student");
			System.out.println("3. View Student");
			System.out.println("4. Delete Student");
			System.out.println("5. List All Students");
			System.out.println("6. Exit");
			System.out.print("Enter your choice: ");

			int choice = -1;
			try {
				choice = Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Invalid input, please enter a number.");
				continue;
			}

			switch (choice) {
			case 1 -> createStudent(sc);
			case 2 -> updateStudent(sc);
			case 3 -> viewStudent(sc);
			case 4 -> deleteStudent(sc);
			case 5 -> listAllStudents();
			case 6 -> {
				System.out.println("Exiting...");
				sc.close();
				return;
			}
			default -> System.out.println("Invalid choice. Try again.");
			}
		}
	}

	private static void createStudent(Scanner sc) {
		try {
			System.out.print("Enter ID: ");
			int id = Integer.parseInt(sc.nextLine());

			System.out.print("Enter Name: ");
			String name = sc.nextLine();

			System.out.print("Enter Age: ");
			String age = sc.nextLine();

			System.out.print("Enter Email: ");
			String email = sc.nextLine();

			System.out.print("Enter DOB (dd-MM-yyyy): ");
			String dobStr = sc.nextLine();
			Date dob = parseDate(dobStr);
			if (dob == null) {
				System.out.println("Invalid DOB format.");
				return;
			}

			System.out.print("Enter Phone: ");
			String phone = sc.nextLine();

			System.out.print("Enter Address: ");
			String address = sc.nextLine();

			System.out.print("Enter Branch: ");
			String branch = sc.nextLine();

			Student student = new Student(id, name, age, email, dob, phone, address, branch);
			boolean created = StudentDAO.createstudent(student);
			if (created) {
				System.out.println("Student created successfully!");
			} else {
				System.out.println("Failed to create student.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid number input: " + e.getMessage());
		}
	}

	private static void updateStudent(Scanner sc) {
		try {
			System.out.print("Enter ID of student to update: ");
			int id = Integer.parseInt(sc.nextLine());

			Student student = StudentDAO.getstudentbyid(id);
			if (student == null) {
				System.out.println("Student not found.");
				return;
			}

			boolean updating = true;
			while (updating) {
				System.out.println("\n--- Select field to update ---");
				System.out.println("1. ID");
				System.out.println("2. Name");
				System.out.println("3. Age");
				System.out.println("4. Email");
				System.out.println("5. DOB (dd-MM-yyyy)");
				System.out.println("6. Phone");
				System.out.println("7. Address");
				System.out.println("8. Branch");
				System.out.println("9. Save and Exit");
				System.out.print("Enter choice: ");
				int choice = Integer.parseInt(sc.nextLine());

				switch (choice) {
				case 1 -> {
					System.out.print("Enter new ID: ");
					int newId = Integer.parseInt(sc.nextLine());
					student.setId(newId);
				}
				case 2 -> {
					System.out.print("Enter new Name: ");
					student.setName(sc.nextLine());
				}
				case 3 -> {
					System.out.print("Enter new Age: ");
					student.setAge(sc.nextLine());
				}
				case 4 -> {
					System.out.print("Enter new Email: ");
					student.setEmail(sc.nextLine());
				}
				case 5 -> {
					System.out.print("Enter new DOB (dd-MM-yyyy): ");
					String dobStr = sc.nextLine();
					Date newDob = parseDate(dobStr);
					if (newDob != null) {
						student.setDob(newDob);
					} else {
						System.out.println("Invalid date format. Skipped.");
					}
				}
				case 6 -> {
					System.out.print("Enter new Phone: ");
					student.setPhone(sc.nextLine());
				}
				case 7 -> {
					System.out.print("Enter new Address: ");
					student.setAddress(sc.nextLine());
				}
				case 8 -> {
					System.out.print("Enter new Branch: ");
					student.setBranch(sc.nextLine());
				}
				case 9 -> {
					boolean updated = StudentDAO.updateStudent(student);
					if (updated) {
						System.out.println("Student updated successfully!");
					} else {
						System.out.println("Failed to update student.");
					}
					updating = false;
				}
				default -> System.out.println("Invalid choice.");
				}
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid input: " + e.getMessage());
		}
	}

	private static void viewStudent(Scanner sc) {
		try {
			System.out.print("Enter ID of student to view: ");
			int id = Integer.parseInt(sc.nextLine());

			Student student = StudentDAO.getstudentbyid(id);
			if (student != null) {
				System.out.println(student);
			} else {
				System.out.println("Student not found.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid ID format.");
		}
	}

	private static void deleteStudent(Scanner sc) {
		try {
			System.out.print("Enter ID of student to delete: ");
			int id = Integer.parseInt(sc.nextLine());

			boolean deleted = StudentDAO.deletestudent(id);
			if (deleted) {
				System.out.println("Student deleted successfully!");
			} else {
				System.out.println("Student not found or could not be deleted.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid ID format.");
		}
	}

	private static void listAllStudents() {
		List<Student> students = StudentDAO.getallStudents();
		if (students.isEmpty()) {
			System.out.println("No students found.");
		} else {
			students.forEach(System.out::println);
		}
	}

	private static Date parseDate(String dateStr) {
		try {
			java.util.Date utilDate = dateFormat.parse(dateStr);
			return new Date(utilDate.getTime());
		} catch (ParseException e) {
			return null;
		}
	}
}