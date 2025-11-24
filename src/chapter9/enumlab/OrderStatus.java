package chapter9.enumlab;

public enum OrderStatus {
	PENDING("Chờ xác nhận"), SHIPPED("Đang giao hàng"), DELIVERED("Đã giao"), CANCELLED("Đã huỷ");

	private final String desc;

	private OrderStatus(String desc) {
		this.desc = desc;
	}

	public String getDesc() {
		return this.desc;
	}

	public boolean hasFinal() {
		if (this == DELIVERED || this == CANCELLED) {
			return true;
		}
		return false;
	}
}
