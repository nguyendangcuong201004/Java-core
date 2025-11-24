package chapter7.laboverride;

public class cuong {
	public static void main(String[] args) {
		Manager m = new Manager();

		m.setSalary(1500);
		System.out.println(m.getSalary());
		System.out.println(m.calculateSalary());
	}
}
