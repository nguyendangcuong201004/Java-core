package chapter7.labsuper;

public class Car extends Vehicle {
	private String type;

	public Car(String brand, int year, String type) {
		super(brand, year);
		this.type = type;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void showInfo() {
		super.showInfo();
		System.out.println("Car: " + this.getType());
	}

}
