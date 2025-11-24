package chapter10.Lab08;

import java.util.Scanner;

public class Cuong {
	public static void main(String[] args) {
		System.out.println("Nugyen Dang Cuong - Lab08");
		System.out.println("'----------------------------------'");
		try (Scanner scanner = new Scanner(System.in)) {
			String name = scanner.nextLine();
			String pass = scanner.nextLine();
			double balance = scanner.nextDouble();
			double amount = scanner.nextDouble();

			BankAccount b = new BankAccount(name, pass, balance);
			b.withdraw(amount);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		} finally {
			System.out.println("Giao dịch kết thúc");
		}

	}
}
