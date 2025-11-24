package chapter8.video76;

public class Video76 {
	public static void main(String[] args) {
		System.out.println("Video 76");
		Animal a = new Dog(); // upcasting
		a.makeSound(); // Gọi phương thức bị Dog hay là Animal ? a có thể gọi wagTail ?
		System.out.println(a.getClass());

	}
}
