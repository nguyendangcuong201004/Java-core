package Chapter4;

import java.util.Scanner;

public class string {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Khai bao string
//		String a = "Nguyen Dang Cuong";
//
//		System.out.println(a.length());
//		System.out.println(a.charAt(2));
//		System.out.println(a.substring(0, 6));
//		System.out.println(a.indexOf("uyen"));
//		System.out.println(a.toUpperCase());

//		String a = "nguyen";
//		String b = "nguyen"; 
//		System.out.println(a.equals(b));
		StringBuilder s = new StringBuilder("Hello");
		s.append(" Wordl");
		System.out.println(s.toString());

		scanner.close();
	}
}
