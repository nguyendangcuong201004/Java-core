package chapter8.astractlab;

public class PartTimeEmployee extends Employee {
	private int hoursWorked;
	private double hourlyRate;

	public PartTimeEmployee(String name, String department, int hoursWorked, double hourlyRate) {
		super(name, department);
		this.hourlyRate = hourlyRate;
		this.hoursWorked = hoursWorked;
	}

	@Override
	public double caculateSalary() {
		return this.hourlyRate * this.hoursWorked;
	}

	@Override
	public void info() {
		super.info();
		System.out.print(" PartTime ");
	}
}
