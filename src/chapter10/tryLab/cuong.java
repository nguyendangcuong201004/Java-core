package chapter10.tryLab;

import java.util.Scanner;

public class cuong {

	public static void checkScore(int score) throws IllegalArgumentException {
		if (score < 0 || score > 10) {
			throw new IllegalArgumentException("Điểm không hợp lệ: phải từ 0 đến 10");
		} else {
			System.out.println("Điểm của bạn là: " + score);
		}

	}

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int score = scanner.nextInt();
		try {
			checkScore(score);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("End game");
			scanner.close();
		}
	}

}
