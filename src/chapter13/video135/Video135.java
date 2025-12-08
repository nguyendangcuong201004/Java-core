package chapter13.video135;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Video135 {

	public static void fileInputStream() {
		try (FileInputStream fis = new FileInputStream("src/chapter13/video135/demo.jpg");) {

			int sizeInBytes = fis.available();
			double sizeInMB = sizeInBytes / (1024 * 1024);
			System.out.printf("Kich Thuoc File %.2f MB\n", sizeInMB);

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void fileOutputStream() {
		try (FileInputStream fis = new FileInputStream("src/chapter13/video135/demo.jpg");
				FileOutputStream fos = new FileOutputStream("src/chapter13/video135/copy-demo.jpg");) {
			int b;
			while ((b = fis.read()) != -1) {
				fos.write(b);
			}
			System.out.println("done");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
//		fileInputStream();
		fileOutputStream();
	}
}
