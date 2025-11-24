package chapter2;

import java.util.Scanner;

public class HelloWorld {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int a = scanner.nextInt();
		double x = scanner.nextDouble();
		scanner.nextLine();
		String name = scanner.nextLine();
		System.out.println(a);
		System.out.println(x);
		System.out.println(name);
	}
}
