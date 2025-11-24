package chapter2;

import java.util.Scanner;

public class Lab1Bai1 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String name = scanner.nextLine();
		double gpa = scanner.nextDouble();
		System.out.println(name + " có điểm " + gpa);
		scanner.close();
	}
}
