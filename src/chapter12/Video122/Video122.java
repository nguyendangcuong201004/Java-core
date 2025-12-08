package chapter12.Video122;

public class Video122 {
	public static void main(String[] args) {
		MyTransaction<Integer, Integer, String> t1 = new MyTransaction<>(121, 5000, "SUCCESS");
		MyTransaction<String, Double, TransactionStatus> t2 = new MyTransaction<>("232", 5000.0,
				TransactionStatus.SUCCESS);

		t1.printInfo();
		t2.printInfo();
	}
}
