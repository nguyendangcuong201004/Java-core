package chapter7.labsuper;

public class cuong {
	public static void main(String[] args) {
		Car myCar = new Car("Mercedes", 2024, "AMG");

		// Bai 1

		System.out.println("Vehicle: " + myCar.getBrand() + " " + myCar.getYear());
		System.out.println("Car: " + myCar.getType());

		System.out.println("'--------------------------------------'");

		// Bai 2
		myCar.showInfo();

	}
}
