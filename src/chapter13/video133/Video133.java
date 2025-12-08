package chapter13.video133;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class Video133 {

	// files -> 1 dang cua class nio
	// doc ghi, copy, move, delete file txt vua - nho

	public static void readFile() { // Class Files -> chuyen doc file txt vua va nho
		try {
			List<String> lines = Files.readAllLines(Paths.get("src/chapter13/video133/input.txt"));
			for (String line : lines) {
				System.out.println(line);
			}
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void writeFile() {
		try {
			List<String> lines = Arrays.asList("Nguyen Dang Cuong uoc mo duoc song trong nhung lua :)))",
					"Nguyen Dang Cuong la 1 dua that bai vcl trong cuoc song");
			Files.write(Paths.get("src/chapter13/video133/output.txt"), lines);
			System.out.println("Da ghi xong file output roi nha Cuong");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
//		readFile();
		writeFile();
	}
}
