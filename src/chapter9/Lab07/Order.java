package chapter9.Lab07;

public class Order {
	private String id;
	private OrderStatus status;

	public Order(String id, OrderStatus status) {
		this.id = id;
		this.status = status;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}

	public void processOrder() {
		class Logger {
			void log() {
				System.out.println("[LOG] Xử lý đơn hàng ID: " + id + " - Trạng thái: " + status.getDesc());
			}
		}
		Logger l = new Logger();
		l.log();
	}

	class CustomerInfo {
		private String name;
		private String phone;

		public CustomerInfo(String name, String phone) {
			this.name = name;
			this.phone = phone;
		}

		public void printInfo() {
			System.out.println("Thông tin khách hàng " + this.name + " - " + this.phone);
			System.out.println("Trạng thái đơn hàng: " + status.getDesc());
		}

	}

	static class DiscountHelper {
		double calculateDiscount(OrderStatus status) {
			if (status == OrderStatus.SHIPPED) {
				return 10;
			} else if (status == OrderStatus.DELIVERED || status == OrderStatus.CANCELLED) {
				return 0;
			} else
				return 5;
		}
	}

}
