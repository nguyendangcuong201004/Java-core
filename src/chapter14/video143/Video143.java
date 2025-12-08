package chapter14.video143;

public class Video143 {
	public static void main(String[] args) {
		FirstThread firstThread = new FirstThread("Thread 1");
		SecondThread secondThread = new SecondThread("Thread 2");
		firstThread.start();
		secondThread.start();
	}
}
