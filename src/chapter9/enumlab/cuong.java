package chapter9.enumlab;

import java.util.Scanner;

public class cuong {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Nhập trạng thái của đơn hàng: ");
		String status = scanner.nextLine().toUpperCase();

		System.out.println("Status: " + status);

		try {

			OrderStatus input = OrderStatus.valueOf(status);

			System.out.println("Trang thai: " + input.getDesc());

			System.out.println("Trạng thái cuối cùng: " + input.hasFinal());
		} catch (Exception e) {
			System.out.println("Trạng thái không hợp lệ!");
		}

		scanner.close();
	}
}
