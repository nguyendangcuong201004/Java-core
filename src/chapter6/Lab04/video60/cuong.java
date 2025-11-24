package chapter6.Lab04.video60;

import chapter6.Lab04.model.Employee;

public class cuong {
	public static void main(String[] args) {
		Employee e1 = new Employee("Nguyen Dang Cuong", 25, "Sales", 8000.0, "ABC corp");
		Employee e2 = new Employee("Nguyen Dang Son", 30, "IT", 10000.0, "ABC corp");

		e1.showInfo();
		e2.showInfo();

		e1.raiseSalary(1);

		e1.showInfo();
	}
}
