package chapter8.polylab;

public class cuong {
	public static void main(String[] args) {

		Car myCar = new Car("Mercedes");
		Bus myBus = new Bus("Vin");
		Motorbike myMoto = new Motorbike("AB");

		Vehicle[] array = new Vehicle[3];

		array[0] = myCar;
		array[1] = myBus;
		array[2] = myMoto;

		for (int i = 0; i < array.length; i++) {
			array[i].start();
		}

		System.out.println("-----------------------------");

		for (Vehicle x : array) {
			x.start();
		}

	}
}
