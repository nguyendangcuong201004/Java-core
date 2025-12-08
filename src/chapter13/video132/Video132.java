package chapter13.video132;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Video132 {

	public static void bufferReader() { // doc tung line cho den khi null
		try (FileReader file = new FileReader("src/chapter13/video132/input.txt");
				BufferedReader br = new BufferedReader(file);) {
			String line;
			while ((line = br.readLine()) != null) {
				System.out.println(line);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void bufferWriter() { // ghi het vao buffer cho den khi full hoac het stream roi moi
		// ghi vao IO
		try (FileWriter file = new FileWriter("src/chapter13/video132/output.txt");
				BufferedWriter bw = new BufferedWriter(file);) {

			bw.write("Nguyen Dang Cuong muon thanh cong nhung lowkey");
			bw.newLine();
			bw.write("Nguyen Dang Cuong muon lo duoc cho gia dinh");
			System.out.println("Ghi File xong");

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
//		bufferReader();
		// Java <----> IO -> FileReader -> lau -> Bufffer
		bufferWriter();
	}
}
