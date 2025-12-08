package chapter13.video137;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Video137 {

	public static void readFile() {
		try {
			byte[] data = Files.readAllBytes(Paths.get("src/chapter13/video137/demo.jpg"));
			System.out.println("Bytes: " + data.length);
			System.out.println("Byte 0 " + data[0]);
		} catch (Exception e) {
			System.out.println(e);
		}

	}

	public static void writeFile() {
		try {
			byte[] data = Files.readAllBytes(Paths.get("src/chapter13/video137/demo.jpg"));
			Files.write(Paths.get("src/chapter13/video137/demo-copy.jpg"), data);
			System.out.println("Done write file !");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
//		readFile();
		writeFile();
	}
}
