package Chapter5;

public class oopbasic {
	public static void main(String[] args) {
		Student a = new Student();
		a.age = 21;
		a.name = "Nguyen Dang Cuong";

		System.out.println(a.age);
		System.out.println(a.name);
		a.learnJava();
	}
}
