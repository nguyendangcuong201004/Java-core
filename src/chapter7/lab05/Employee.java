package chapter7.lab05;

public class Employee extends Person {
	private String employeeId;
	private double salary;

	public Employee(String name, int age, String employeeId, double salary) {
		super(name, age);
		this.employeeId = employeeId;
		this.salary = salary;
	}

	@Override
	public void introduce() {
		super.introduce();
		System.out.println(this.employeeId + ' ' + this.salary);
	}

	public double calculateSalary() {
		return this.salary;
	}

	public double calculateSalary(double bonus) {
		return this.salary + bonus;
	}
}
