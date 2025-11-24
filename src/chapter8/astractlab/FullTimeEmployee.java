package chapter8.astractlab;

public class FullTimeEmployee extends Employee {
	double monthlySaraly;

	public FullTimeEmployee(String name, String department, double monthlySaraly) {
		super(name, department);
		this.monthlySaraly = monthlySaraly;
	}

	@Override
	public double caculateSalary() {
		return this.monthlySaraly;
	}

	@Override
	public void info() {
		super.info();
		System.out.print(" FullTime ");
	}

}
