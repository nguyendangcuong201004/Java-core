package chapter12.Video121;

public class InventoryItem<T> {
	private T id;

	private String name;

	public InventoryItem(T id, String name) {
		this.id = id;
		this.name = name;
	}

	T getId() {
		return this.id;
	}

	String getName() {
		return this.name;
	}

	public void print() {
		System.out.println(this.id + " - " + this.name);
	}
}
