package chapter2;

import java.util.Scanner;

public class Lab1Bai3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int a = scanner.nextInt();
		System.out.printf("Thể tích hình lập phương: %.0f", Math.pow(a, 3));
		System.out.println();
		System.out.println("Done lab1");
		scanner.close();
	}
}
