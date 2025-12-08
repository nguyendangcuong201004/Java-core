package chapter14.video143;

public class SecondThread extends Thread {

	private String name;

	public SecondThread(String name) {
		this.name = name;
	}

	public void run() {
		System.out.println("Thread 2");
		for (int i = 0; i < 5; i++) {
			try {
				System.out.println(name + " is running with i = " + i);
				Thread.sleep(500);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public static void main(String[] args) {

	}
}
