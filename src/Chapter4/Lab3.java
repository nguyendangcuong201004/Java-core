package Chapter4;

import java.util.Scanner;

public class Lab3 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int n = 3;
		String[] name = new String[3];
		double[] mark = new double[3];
		double sum = 0;
		for (int i = 1; i <= n; i++) {
			System.out.print("Nhập tên học sinh " + i + ": ");
			name[i - 1] = scanner.nextLine();
			System.out.print("Nhập điểm: ");
			mark[i - 1] = scanner.nextDouble();
			scanner.nextLine();
			sum += mark[i - 1];
		}

		System.out.println("Danh sách học sinh: ");
		for (int i = 0; i < n; i++) {
			System.out.println(name[i] + " - " + mark[i]);
		}

		System.out.printf("Điểm trung bình: %.2f", sum / n);
		System.out.println();
		System.out.println("Học sinh có điểm >= 8: ");
		for (int i = 0; i < n; i++) {
			if (mark[i] >= 8) {
				System.out.println(name[i] + " - " + mark[i]);
			}
		}
		scanner.close();

	}
}
