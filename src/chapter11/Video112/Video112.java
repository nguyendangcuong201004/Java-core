package chapter11.Video112;

import java.util.HashSet;

public class Video112 {

	private static void hashSetEx() {
		System.out.println("Run HashSet");
		HashSet<String> ndcuong = new HashSet<>();
		ndcuong.add("Cuong");
		ndcuong.add("Dang");
		ndcuong.add("Nguyen");

		System.out.println(ndcuong);
	}

	private static void treeSetEx() {
		System.out.println("Run TreeSet");
	}

	public static void main(String[] args) {
		hashSetEx();
	}
}
