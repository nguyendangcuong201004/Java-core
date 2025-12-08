package chapter12.Video122;

public enum TransactionStatus {

	SUCCESS("SUCCESS"), FAILED("FAILED");

	private String desc;

	TransactionStatus(String desc) {
		this.desc = desc;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

}
