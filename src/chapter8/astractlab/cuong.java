package chapter8.astractlab;

public class cuong {
	public static void main(String[] args) {
		FullTimeEmployee a = new FullTimeEmployee("Cuong", "IT", 1000);
		PartTimeEmployee b = new PartTimeEmployee("Son", "Farmmer", 40, 3.5);

		Employee[] c = { a, b };

		for (Employee x : c) {
			System.out.println("--------------------------");
			x.info();
			System.out.println("Salary: " + x.caculateSalary());
			System.out.println("--------------------------");
		}

	}
}
