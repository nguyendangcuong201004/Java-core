package chapter12.Video121;

public class Video121 {

	public static <T> void printArray(T arr[]) {
		for (T x : arr) {
			System.out.print(x + " ");
		}
	}

	public static void main(String[] args) {
		System.out.println("----- Generic -----");
//		InventoryItem<Integer> item1 = new InventoryItem<>(1, "Window");
//		InventoryItem<String> item2 = new InventoryItem<String>("Cuong", "MacOS");
//		item1.print();
//		item2.print();
		//////////////////////////////////////////
		String[] a = { "Cuong", "Son", "Hong" };
		Integer[] b = { 1, 2, 3, 4, 6 };
		printArray(a);
		printArray(b);
	}
}
