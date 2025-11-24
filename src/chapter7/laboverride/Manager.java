package chapter7.laboverride;

public class Manager extends Employee {
	private String department;

	@Override
	public double calculateSalary() {
		return 1.1 * super.getSalary();
	}
}
