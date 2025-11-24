package chapter9.Lab07;

public enum OrderStatus {
	PENDING("Chờ xác nhận"), SHIPPED("Đang giao hàng"), DELIVERED("Đã giao"), CANCELLED("Đã huỷ");

	private final String desc;

	OrderStatus(String desc) {
		this.desc = desc;
	}

	public String getDesc() {
		return this.desc;
	}

	public boolean hasFinal() {
		return (this == DELIVERED || this == CANCELLED);
	}

}
