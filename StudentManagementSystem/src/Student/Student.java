package Student;

import java.util.*;

public class Student {
	private int id;
    private String name;
    private String age;
    private String email;
    private Date dob;
    private String phone;
    private String address;
    private String branch;
	public Student(int id, String name, String age, String email, Date dob, String phone, String address,
			String branch) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.email = email;
		this.dob = dob;
		this.phone = phone;
		this.address = address;
		this.branch = branch;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", email=" + email + ", dob=" + dob
				+ ", phone=" + phone + ", address=" + address + ", branch=" + branch + "]";
	}
    
}

