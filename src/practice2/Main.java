package practice2;
import java.util.*;
public class Main {

	public static void main(String[] args) {
		try {
			ArrayList<Student> allStudents = new ArrayList< Student>();
			allStudents.add(new Student("Dani", "12345", 23));
			allStudents.add(new Student("Shiri", "23456", 25));
			System.out.println("All Students:");
			for (Student student : allStudents)
			System.out.println(student);
		}
		catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
