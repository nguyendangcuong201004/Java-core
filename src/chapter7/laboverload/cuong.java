package chapter7.laboverload;

public class cuong {
	public static void main(String[] args) {
		CustomerPrinter c = new CustomerPrinter();

		c.print("Cuong");
		c.print("Cuong", 21);
		c.print("Cuong", 21, "Ho Chi Minh");
	}
}
