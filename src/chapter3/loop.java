package chapter3;

import java.util.Scanner;

public class loop {
	public static void main(String[] args) {
//		for (int i = 0; i < 5; i++) {
//			System.out.println(i + " Anh cuong dep trai!!!");
//		}
//		System.out.println("-----------------------------------");
//		int n = 5;
//		while (n > 0) {
//			System.out.println(n + " Anh Cuong hoc nhu cc");
//			n--;
//		}
//		System.out.println("-----------------------------------");
//		int z = 0;
//		do {
//			System.out.println(z + " Anh Cuong hoc nhu lz");
//			z--;
//		} while (z > 0); // Do while luon chay toi tieu 1 lan
//		// Bai1
//		int tong = 0;
//		for (int i = 1; i <= 100; i++) {
//			tong += i;
//		}
//		System.out.println(tong);
//
//		// Bai2
//		int i = 2;
//		while (i <= 20) {
//			System.out.print(i + " ");
//			i += 2;
//		}

		// Bai 3
		Scanner scanner = new Scanner(System.in);

		while (true) {
			String password = scanner.nextLine();
			if (password.equals("ndcuong")) {
				break;
			}
		}

		System.out.println("Đăng nhập thành công!!!");

		scanner.close();

	}
}
