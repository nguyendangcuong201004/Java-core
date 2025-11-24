package chapter3;

public class controlflow {
	public static void main(String[] args) {
		// Bai 1
		int cnt = 0;
		for (int i = 1; i <= 100; i++) {
			if (i % 7 == 0) {
				++cnt;
				if (cnt == 3) {
					System.out.println(i);
					break;
				}
			}
		}
		// Bai 2
		for (int i = 0; i <= 10; i++) {
			if (i % 2 == 1) {
				continue;
			}
			System.out.print(i + " ");
		}
	}
}
