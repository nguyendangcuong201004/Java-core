package chapter3;

import java.util.Scanner;

public class condition {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
//		float score = scanner.nextFloat();
//		if (score >= 90) {
//			System.out.println("Excellent");
//		} else if (score >= 70) {
//			System.out.println("Good");
//		} else {
//			System.out.println("Need improve");
//		}

		int day = scanner.nextInt();
//		switch (day) {
//		case 1:
//			System.out.println("Monday");
//			break;
//		case 2:
//			System.out.println("Tuesday");
//			break;
//		case 3:
//			System.out.println("Wednesday");
//			break;
//		case 4:
//			System.out.println("Thursday");
//			break;
//		case 5:
//			System.out.println("Friday");
//			break;
//		case 6:
//			System.out.println("Saturday");
//			break;
//		case 7:
//			System.out.println("Sunday");
//			break;
//		default:
//			System.out.println("Invalid day number");
//			break;
//		}

		switch (day) {
		case 1 -> System.out.println("Monday");
		case 2 -> System.out.println("Tuesday");
		case 3 -> System.out.println("Wednesday");
		case 4 -> System.out.println("Thursday");
		case 5 -> System.out.println("Friday");
		case 6 -> System.out.println("Saturday");
		case 7 -> System.out.println("Sunday");
		default -> System.out.println("Invalid day");
		}

		scanner.close();
	}
}
