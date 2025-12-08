package chapter11.Video114;

import java.util.HashSet;
import java.util.Scanner;

public class Video114 {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		HashSet<Product> products = new HashSet<>();

		for (int i = 1; i <= 5; i++) {
			int id = scanner.nextInt();
			scanner.nextLine();
			String name = scanner.nextLine();
			double price = scanner.nextDouble();
			scanner.nextLine();
			Product product = new Product(id, name, price);
			products.add(product);
		}

		System.out.println(products);
	}
}
