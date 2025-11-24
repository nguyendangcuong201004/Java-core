package chapter7.lab05;

public class Manager extends Employee {
	private String department;

	public Manager(String name, int age, String employeeId, double salary, String departmet) {
		super(name, age, employeeId, salary);
		this.department = departmet;
	}

	@Override
	public void introduce() {
		super.introduce();
		System.out.println(this.department);
	}
}
