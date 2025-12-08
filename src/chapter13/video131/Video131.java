package chapter13.video131;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class Video131 {

	public static void fileReader() {
		try (FileReader file = new FileReader("src/chapter13/video131/input.txt");) {
			int c;
			while ((c = file.read()) != -1) {
				System.out.print((char) c);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void fileWriter() {
		try (FileWriter file = new FileWriter("src/chapter13/video131/output.txt");) {

			file.write("Nguyen Dang Cuong is Very handsowe!\n");
			file.write("Hehehehehe");

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void printWriter() {
		try (PrintWriter file = new PrintWriter("src/chapter13/video131/output.txt");) {

			file.print("Nguyen Dang Cuong\n");
			file.printf("Age: %d, Major: %s\n", 21, "Computer Science");

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
//		fileReader();
//		fileWriter();
		printWriter();

		// FileReader doc file text/txt, se doc toan bo file, file.read() -> tung ky tu
		// o dang ascii hoac utf16
		// neu doc hety het file la EOF file.read() -> -1

		// FileWriter -> ghi du lieu text vao tile cung thi theo tung ky tu
		// Ham ghi la file.write("...")

		// PrintWriter cung la ham dung de ghi du lieu nhung ma no de format hon
		// FileWriter
		// No co cac kieu print nhu sysout
	}
}
