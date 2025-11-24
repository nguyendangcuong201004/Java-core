//package chapter3;
//
//import java.util.Scanner;
//
//public class Lab2Bai1 {
//	public static void main(String[] args) {
//
//		Scanner scanner = new Scanner(System.in);
//		System.out.print("Nhập điểm (từ 0 đến 10, nhập -1 để dừng):");
//		int diem = scanner.nextInt();
//		double tong = 0;
//		int cnt = 0;
//
//		do {
//			if (diem == -1) {
//				break;
//			}
//			if (diem < 0 || diem > 10) {
//				System.out.println("Điểm khong hợp lệ. Nhập lại.");
//			}
//			tong += diem;
//			cnt++;
//			System.out.print("Nhập điểm: ");
//			diem = scanner.nextInt();
//
//		} while (true);
//
//		while (true) {
//			System.out.println("===== MENU =====\r\n" + "1. Tính điểm trung bình\r\n" + "2. Phân loại học lực\r\n"
//					+ "3. Thoát chương trình\r\n" + "================\r\n" + "Nhập lựa chọn: ");
//
//			int option = scanner.nextInt();
//			double gpa = tong / cnt;
//			switch (option) {
//			case 1:
//				System.out.printf("Điểm trung bình là: %.2f", gpa);
//				System.out.println();
//				break;
//
//			case 2:
//				if (gpa >= 9 && gpa <= 10) {
//					System.out.println("Xuất xắc");
//				} else if (gpa >= 8 && gpa < 9) {
//					System.out.println("Giỏi");
//				} else if (gpa >= 6.5 && gpa < 8) {
//					System.out.println("Khá");
//				} else if (gpa >= 5 && gpa < 6.5) {
//					System.out.println("Trung bình");
//				} else if (gpa < 5) {
//					System.out.println("Yếu ");
//				}
//				break;
//
//			case 3:
//				scanner.close();
//				return;
//			}
//		}
//	}
//}
