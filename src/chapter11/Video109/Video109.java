package chapter11.Video109;

import java.util.ArrayList;

public class Video109 {
	public static void main(String[] args) {

		ArrayList<String> ndcuong = new ArrayList<>(); // <> diamond operator
		ndcuong.add("Nguyen Dang Cuong");
		ndcuong.add("Viet nam");
		ndcuong.add("Ho Chi Minh");
		ndcuong.add("Ha Noi");
		ndcuong.add("Ho Chi Minh");

		for (String x : ndcuong) {
			System.out.println(x + " ");
		}

		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(1);
		list.add(335);

		for (int x : list) {
			System.out.println(x + " ");
		}
	}
}
