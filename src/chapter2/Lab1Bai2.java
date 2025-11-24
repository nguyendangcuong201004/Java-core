package chapter2;

import java.util.Scanner;

public class Lab1Bai2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int canh1 = scanner.nextInt();
		int canh2 = scanner.nextInt();
		int chuvi = (canh1 + canh2) * 2;
		System.out.println("Chu vi " + chuvi);
		long dientich = 1l * canh1 * canh2;
		System.out.println("Diện tích " + dientich);
		System.out.println("Cạnh nhỏ nhất " + Math.min(canh1, canh2));
		scanner.close();
	}
}
