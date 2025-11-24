package chapter9.Video91;

public class Person {
	private String name;
	private int age;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	static class UserId {
		private String cccd;
		private String address;

		public UserId(String cccd, String address) {
			this.cccd = cccd;
			this.address = address;
		}

		public String getCccd() {
			return cccd;
		}

		public void setCccd(String cccd) {
			this.cccd = cccd;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

//		public void printInfo() {
//			System.out.println("Outside name: " + name);
//		}

	}

}
