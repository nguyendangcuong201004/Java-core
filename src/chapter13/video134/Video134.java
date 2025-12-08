package chapter13.video134;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

public class Video134 {

	public static void bufferedReader(ArrayList<Student> students) {
		try (FileReader file = new FileReader("src/chapter13/video134/students.txt");
				BufferedReader br = new BufferedReader(file);) {
			String line;
			while ((line = br.readLine()) != null) {
				String[] s = line.split(",");
				String name = s[0];
				double score = Double.parseDouble(s[1]);
				Student student = new Student(name, score);
				students.add(student);
			}

		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void bufferedWriter(ArrayList<Student> students) {
		try (FileWriter file = new FileWriter("src/chapter13/video134/report.txt");
				BufferedWriter bw = new BufferedWriter(file);) {
			ArrayList<String> lines = new ArrayList<>();
			Double sum = 0.0;
			lines.add("====== STUDENT REPORT ======");
			lines.add(String.format("%-10s %-10s %-10s", "Name", "Score", "Pass/Fail"));
			lines.add("-----------------------------");

			for (Student x : students) {
				sum += x.getScore();
				String tmp = String.format("%-10s %-10.2f %-10s", x.getName(), x.getScore(),
						(x.getScore() >= 5.0 ? "PASS" : "FAIL"));
				lines.add(tmp);
			}
			lines.add("-----------------------------");
			lines.add("Average Score: " + String.format("%.2f", sum / students.size()));

			lines.add("=============================");

			for (String x : lines) {
				bw.write(x);
				bw.newLine();
			}
			System.out.println("Report generated successfully to report.txt");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
		ArrayList<Student> students = new ArrayList<>();
		bufferedReader(students);
		bufferedWriter(students);
	}
}
