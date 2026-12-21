package school;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	private static Scanner input = new Scanner(System.in);
	private static SchoolManager manager = new SchoolManager();

	public static void main(String[] args) {
		System.out.println("Welcome to the School Management System");
		boolean running = true;
		while (running) {
			printMenu();
			int choice = readInt("Choose an option: ");
			System.out.println();
			switch (choice) {
			case 1:
				addStudent();
				break;
			case 2:
				addTeacher();
				break;
			case 3:
				addCourse();
				break;
			case 4:
				listStudents();
				break;
			case 5:
				listTeachers();
				break;
			case 6:
				listCourses();
				break;
			case 7:
				enrollStudent();
				break;
			case 8:
				dropStudent();
				break;
			case 9:
				assignTeacher();
				break;
			case 10:
				removeStudent();
				break;
			case 11:
				removeCourse();
				break;
			case 12:
				addGrade();
				break;
			case 13:
				showAverage();
				break;
			case 14:
				saveData();
				break;
			case 15:
				loadData();
				break;
			case 0:
				running = false;
				break;
			default:
				System.out.println("That is not an option.");
			}
		}
	}

	private static void printMenu() {
		System.out.println();
		System.out.println("===== MENU =====");
		System.out.println(" 1. Add a student");
		System.out.println(" 2. Add a teacher");
		System.out.println(" 3. Add a course");
		System.out.println(" 4. List students");
		System.out.println(" 5. List teachers");
		System.out.println(" 6. List courses");
		System.out.println(" 7. Enroll a student in a course");
		System.out.println(" 8. Drop a student from a course");
		System.out.println(" 9. Assign a teacher to a course");
		System.out.println("10. Remove a student");
		System.out.println("11. Remove a course");
		System.out.println("12. Add a grade to a student");
		System.out.println("13. Show a student's average grade");
		System.out.println("14. Save data to a file");
		System.out.println("15. Load data from a file");
		System.out.println(" 0. Quit");
	}

	private static String readLine(String prompt) {
		System.out.print(prompt);
		return input.nextLine();
	}

	private static int readInt(String prompt) {
		System.out.print(prompt);
		while (!input.hasNextInt()) {
			input.nextLine();
			System.out.print("Please enter a whole number: ");
		}
		int number = input.nextInt();
		input.nextLine();
		return number;
	}

	private static double readDouble(String prompt) {
		System.out.print(prompt);
		while (!input.hasNextDouble()) {
			input.nextLine();
			System.out.print("Please enter a number: ");
		}
		double number = input.nextDouble();
		input.nextLine();
		return number;
	}

	private static void addStudent() {
		String name = readLine("Name: ");
		int age = readInt("Age: ");
		int id = readInt("Id: ");
		int gradeLevel = readInt("Grade level (1-12): ");
		if (manager.addStudent(name, age, id, gradeLevel)) {
			System.out.println("Added " + manager.findStudent(id));
		} else {
			System.out.println("That id is already in use.");
		}
	}

	private static void addTeacher() {
		String name = readLine("Name: ");
		int age = readInt("Age: ");
		int id = readInt("Id: ");
		String subject = readLine("Subject: ");
		if (manager.addTeacher(name, age, id, subject)) {
			System.out.println("Added " + manager.findTeacher(id));
		} else {
			System.out.println("That id is already in use.");
		}
	}

	private static void addCourse() {
		System.out.println("1. Regular course");
		System.out.println("2. Online course");
		System.out.println("3. In-person course");
		int type = readInt("Course type: ");
		if (type < 1 || type > 3) {
			System.out.println("That is not a course type.");
			return;
		}
		String className = readLine("Course name: ");
		int capacity = readInt("Capacity: ");
		boolean added = false;
		if (type == 1) {
			added = manager.addCourse(className, capacity);
		} else if (type == 2) {
			String link = readLine("Meeting link: ");
			added = manager.addOnlineCourse(className, capacity, link);
		} else {
			String room = readLine("Classroom: ");
			added = manager.addInPersonCourse(className, capacity, room);
		}
		if (added) {
			System.out.println("Course added.");
		} else {
			System.out.println("A course with that name already exists.");
		}
	}

	private static void listStudents() {
		ArrayList<Student> students = manager.getStudents();
		if (students.size() == 0) {
			System.out.println("No students yet.");
		}
		for (int i = 0; i < students.size(); i++) {
			Student s = students.get(i);
			System.out.println(s + ", grade " + s.getGradeLevel() + ", average " + s.getAverageGrade() + ", courses "
					+ s.getEnrolledCourses().size());
		}
	}

	private static void listTeachers() {
		ArrayList<Teacher> teachers = manager.getTeachers();
		if (teachers.size() == 0) {
			System.out.println("No teachers yet.");
		}
		for (int i = 0; i < teachers.size(); i++) {
			Teacher t = teachers.get(i);
			System.out.println(t + ", subject " + t.getSubject() + ", courses " + t.getAssignedCourses().size());
		}
	}

	private static void listCourses() {
		ArrayList<Course> courses = manager.getCourses();
		if (courses.size() == 0) {
			System.out.println("No courses yet.");
		}
		for (int i = 0; i < courses.size(); i++) {
			Course c = courses.get(i);
			String teacherName = "none";
			if (c.getTeacher() != null) {
				teacherName = c.getTeacher().getName();
			}
			System.out.println(c.getClassName() + " (" + c.getCourseType() + "), " + c.getEnrolledStudents().size()
					+ "/" + c.getCapacity() + " students, teacher: " + teacherName + ", location: "
					+ c.getLocationInfo());
		}
	}

	private static void enrollStudent() {
		int id = readInt("Student id: ");
		String className = readLine("Course name: ");
		if (manager.enrollStudent(id, className)) {
			System.out.println("Student enrolled.");
		} else {
			System.out.println("Could not enroll. Check the id and course name, and that the course has room.");
		}
	}

	private static void dropStudent() {
		int id = readInt("Student id: ");
		String className = readLine("Course name: ");
		if (manager.dropStudent(id, className)) {
			System.out.println("Student dropped.");
		} else {
			System.out.println("Could not drop. Check the id and course name, and that the student is enrolled.");
		}
	}

	private static void assignTeacher() {
		int id = readInt("Teacher id: ");
		String className = readLine("Course name: ");
		if (manager.assignTeacher(id, className)) {
			System.out.println("Teacher assigned.");
		} else {
			System.out.println("Could not assign. Check the id and course name.");
		}
	}

	private static void removeStudent() {
		int id = readInt("Student id: ");
		if (manager.removeStudent(id)) {
			System.out.println("Student removed.");
		} else {
			System.out.println("No student with that id.");
		}
	}

	private static void removeCourse() {
		String className = readLine("Course name: ");
		if (manager.removeCourse(className)) {
			System.out.println("Course removed.");
		} else {
			System.out.println("No course with that name.");
		}
	}

	private static void addGrade() {
		int id = readInt("Student id: ");
		Student student = manager.findStudent(id);
		if (student == null) {
			System.out.println("No student with that id.");
			return;
		}
		double grade = readDouble("Grade (0-100): ");
		if (grade < 0 || grade > 100) {
			System.out.println("Grade must be between 0 and 100.");
		} else {
			student.addGrade(grade);
			System.out.println("Grade added.");
		}
	}

	private static void showAverage() {
		int id = readInt("Student id: ");
		Student student = manager.findStudent(id);
		if (student == null) {
			System.out.println("No student with that id.");
			return;
		}
		System.out.println(student.getName() + "'s average grade: " + student.getAverageGrade());
	}

	private static void saveData() {
		String filename = readLine("Filename to save to: ");
		if (manager.saveToFile(filename)) {
			System.out.println("Data saved to " + filename);
		} else {
			System.out.println("Could not save to that file.");
		}
	}

	private static void loadData() {
		String filename = readLine("Filename to load from: ");
		if (manager.loadFromFile(filename)) {
			System.out.println("Data loaded from " + filename);
		} else {
			System.out.println("Could not load from that file.");
		}
	}

}