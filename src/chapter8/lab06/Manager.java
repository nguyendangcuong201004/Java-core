package chapter8.lab06;

public class Manager extends Person implements Trainable {
	private int teamSize;

	public Manager(String name, int age, int teamSize) {
		super(name, age);
		this.teamSize = teamSize;
	}

	@Override
	public void attendTraining(String topic) {
		System.out.println("Manager " + super.getName() + " is attending training on " + topic + ".");
	}

	@Override
	void work() {
		System.out.println("Manager " + super.getName() + " is managing a team of " + this.teamSize + " people.");
	}
}
