package chapter7.laboverload;

public class CustomerPrinter {
	private String name;
	private int age;
	private String city;

//	public CustomerPrinter(String name, int age, String city) {
//		this.name = name;
//		this.age = age;
//		this.city = city;
//	}

	public void print(String name) {
		System.out.println(name);
	}

	public void print(String name, int age) {
		System.out.println(name + " " + age);
	}

	public void print(String name, int age, String city) {
		System.out.println(name + " " + age + " " + city);
	}

}
