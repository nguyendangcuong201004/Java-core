package chapter11.Video111;

import java.util.ArrayList;
import java.util.Scanner;

public class Video111 {
	public static void main(String[] args) {
		ArrayList<Student> Students = new ArrayList<>();
		Scanner scanner = new Scanner(System.in);
		for (int i = 1; i <= 3; i++) {
			String name = scanner.nextLine();
			int age = scanner.nextInt();
			scanner.nextLine();
			Student tmp = new Student(name, age);
			Students.add(tmp);
		}

		for (Student x : Students) {
			System.out.println(x.toString());
		}

		Student newStudent = new Student("David", 23);

		System.out.println("------------------------------------");

		Students.add(1, newStudent);

		for (Student x : Students) {
			System.out.println(x.toString());
		}

		System.out.println("------------------------------------");

		Students.removeFirst();

		for (Student x : Students) {
			System.out.println(x.toString());
		}

		scanner.close();

	}
}
