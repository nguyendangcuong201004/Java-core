package chapter9.Lab07;

public class cuong {
	public static void main(String[] args) {
		System.out.println("Nguyen Dang Cuong - Lab07");

		Runnable task = new Runnable() {
			@Override
			public void run() {
				System.out.println("Running ...");
				Order order = new Order("A001", OrderStatus.SHIPPED);
				Order.CustomerInfo customer = order.new CustomerInfo("Cuong", "0337768365");
				Order.DiscountHelper discount = new Order.DiscountHelper();
				order.processOrder();
				customer.printInfo();
				System.out.println("Chiết khấu áp dụng: " + discount.calculateDiscount(order.getStatus()) + "%");

			}
		};
		task.run();
	}
}
