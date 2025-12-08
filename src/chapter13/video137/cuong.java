package chapter13.video137;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class cuong {

	public static void bufferedInputStream() {
		try (FileInputStream fis = new FileInputStream("src/chapter13/video137/beat.mp3");
				BufferedInputStream bis = new BufferedInputStream(fis);) {

			System.out.println("MB: " + bis.available() / (1024 * 1024));

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void bufferedOutputStream() {
		try (FileInputStream fis = new FileInputStream("src/chapter13/video137/beat.mp3");
				FileOutputStream fos = new FileOutputStream("src/chapter13/video137/beat-copy.mp3");
				BufferedInputStream bis = new BufferedInputStream(fis);
				BufferedOutputStream bos = new BufferedOutputStream(fos);) {

			int b;
			while ((b = bis.read()) != -1) {
				bos.write(b);
			}

			System.out.println("Done beat!!!");

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
//		bufferedInputStream();
		long start = System.currentTimeMillis();
		bufferedOutputStream();
		long end = System.currentTimeMillis();
		long duration = end - start;
		System.out.println("Thời gian chạy: " + duration + " ms");
	}
}
