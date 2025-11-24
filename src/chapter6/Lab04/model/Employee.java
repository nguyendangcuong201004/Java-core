package chapter6.Lab04.model;

public class Employee {
	private String name;
	private int age;
	private String department;
	private double salary;
	private String company;

	public Employee(String name, int age, String department, double salary, String company) {
		super();
		this.name = name;
		this.age = age;
		this.department = department;
		this.salary = salary;
		this.company = company;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public void showInfo() {
		System.out.println("Thông tin nhân viên " + this.getName() + " " + this.getAge() + " " + this.getDepartment()
				+ " " + this.getSalary());
	}

	public void raiseSalary(double amount) {
		if (amount > 0) {
			this.setSalary(this.getSalary() + this.getSalary() * 0.15);
		}
	}

}
