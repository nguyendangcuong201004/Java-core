package chapter11.Lab09;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeSet;

public class cuong {

	public static void yeuCau1() {
		ArrayList<Member> members = new ArrayList<>();
		Member m1 = new Member(1, "Cuong", 21);
		Member m2 = new Member(2, "Son", 57);
		Member m3 = new Member(3, "Hong", 53);
		Member m4 = new Member(4, "Phuong", 16);
		Member m5 = new Member(5, "Thanh", 87);
		members.add(m1);
		members.add(m2);
		members.add(m3);
		members.add(m4);
		members.add(m5);
		for (Member m : members) {
			System.out.println(m);
		}
	}

	public static void yeuCau2() {
		HashSet<Integer> hs = new HashSet<>();
		Member m1 = new Member(1, "Cuong", 21);
		Member m2 = new Member(2, "Son", 57);
		Member m3 = new Member(4, "Hong", 21);
		Member m4 = new Member(5, "Phuong", 16);
		Member m5 = new Member(3, "Thanh", 87);
		hs.add(m1.getId());
		hs.add(m2.getId());
		hs.add(m3.getId());
		hs.add(m4.getId());
		hs.add(m5.getId());

		System.out.println(hs);
	}

	public static void yeuCau3() {
		TreeSet<Member> hs = new TreeSet<>();
		Member m1 = new Member(1, "Cuong", 21);
		Member m2 = new Member(1, "Son", 57);
		Member m3 = new Member(4, "Hong", 21);
		Member m4 = new Member(5, "Phuong", 16);
		Member m5 = new Member(3, "Thanh", 87);
		hs.add(m1);
		hs.add(m2);
		hs.add(m3);
		hs.add(m4);
		hs.add(m5);
		for (Member m : hs) {
			System.out.println(m);
		}

	}

	public static void yeuCau4() {
		Member m1 = new Member(1, "Cuong", 21);
		Member m2 = new Member(1, "Son", 57);
		Member m3 = new Member(4, "Hong", 21);
		Member m4 = new Member(5, "Phuong", 16);
		Member m5 = new Member(3, "Thanh", 87);
		HashMap<Integer, Integer> hm = new HashMap<>();
		hm.put(null, null);

	}

	public static void yeuCau5() {

	}

	public static void main(String[] args) {
//		yeuCau1();
//		yeuCau2();
		yeuCau3();
	}
}
