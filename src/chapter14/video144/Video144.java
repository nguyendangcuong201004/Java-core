package chapter14.video144;

public class Video144 {
	public static void main(String[] args) {
		FirstThread ft = new FirstThread();

		Thread thread1 = new Thread(ft);

		thread1.start();

		Thread thread2 = new Thread(() -> { // lamda functiopn vi la functional
			System.out.println("Thread 2");
		});
		thread2.start();
	}
}
