package chapter8.lab06;

public class cuong {
	public static void main(String[] args) {
		Engineer e = new Engineer("Cuong", 21, "Dev");
		Manager m = new Manager("Hong", 45, 10);

		Person[] p = { e, m };
		for (Person x : p) {
			x.introduce();
			x.work();

			if (x instanceof Trainable) {
				Trainable tmp = (Trainable) x;
				tmp.attendTraining("Java");
				tmp.feedback();
			}
			System.out.println("________________________");
		}
	}
}
