package chapter9.Video91;

public class Video91 {
	public static void main(String[] args) {
		System.out.println("Cuong");

		Person p = new Person("Cuong", 21);

//		Person.UserId u = p.new UserId("123", "HCM");
		Person.UserId u = new Person.UserId("123", "HCM");

		System.out.println("My Info: " + p.getName() + " <---> " + p.getAge());
		System.out.println("My ID: " + u.getCccd() + " <---> " + u.getAddress());
//		u.printInfo();

	}
}
