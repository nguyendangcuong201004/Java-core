package chapter7.lab05;

public class cuong {
	public static void main(String[] args) {
		Manager m = new Manager("Cuong", 25, "M001", 2000, "Sales");
		m.introduce();
		System.out.println(m.calculateSalary());
		System.out.println(m.calculateSalary(1000));
	}
}
