package chapter8.lab06;

public class Engineer extends Person implements Trainable {
	private String specialty;

	public Engineer(String name, int age, String specialty) {
		super(name, age);
		this.specialty = specialty;
	}

	@Override
	public void attendTraining(String topic) {
		System.out.println("Engineer " + super.getName() + " is attending training on " + topic + ".");
	}

	@Override
	void work() {
		System.out.println("Engineer " + super.getName() + " is working on " + this.specialty + " project.");
	}

}
