package chapter12.Lab10;

import java.util.ArrayList;
import java.util.List;

public class Cuong {
	public static void main(String[] args) {
		InventoryItem<Integer> i1 = new InventoryItem<>(1, "Laptop", 5000);
		InventoryItem<String> i2 = new InventoryItem<>("2", "MAC", 6000);

		List<InventoryItem<?>> arr = new ArrayList<>();
		arr.add(i1);
		arr.add(i2);

		double sum = InventoryUtils.calculateTotalPrice(arr);
		System.out.println("Total Price: " + sum);
	}
}
