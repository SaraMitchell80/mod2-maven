package week1_review;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Course> courses = new ArrayList<>();
		Course englishCourse = new Course("English");
        Course mathsCourse = new Course("Maths");
        Course artCourse = new Course("Art");
        courses.add(englishCourse);
        courses.add(mathsCourse);
        courses.add(artCourse);
		
		Student s1 = new Student("Alice Smith", "a.smith@hotmail.com", "S101");
		Student s2 = new Student("Bob Jones", "BobbyJ@gmail.com", "S102");
		Student s3 = new Student("Charlie Brown", "SnoopyMcSnoopyFace@Snoopy.com", "S103");
		
		englishCourse.addStudent(s1, 87);
		englishCourse.addStudent(s2, 62);
		mathsCourse.addStudent(s3, 89);
		artCourse.addStudent(s1, 94);
		
		for (Course c : courses) {
            c.printStudentList();
            System.out.println();
        }
	}
}
