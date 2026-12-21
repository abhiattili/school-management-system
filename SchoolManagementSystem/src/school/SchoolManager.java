package school;

import java.util.*;
import java.io.*;

public class SchoolManager {
	private ArrayList<Student> students;
	private ArrayList<Teacher> teachers;
	private ArrayList<Course> courses;

	public SchoolManager() {
		students = new ArrayList<Student>();
		teachers = new ArrayList<Teacher>();
		courses = new ArrayList<Course>();
	}

	public ArrayList<Student> getStudents() {
		return new ArrayList<Student>(students);
	}

	public ArrayList<Teacher> getTeachers() {
		return new ArrayList<Teacher>(teachers);
	}

	public ArrayList<Course> getCourses() {
		return new ArrayList<Course>(courses);
	}

	// id has to be new
	private boolean idInUse(int id) {
		return findStudent(id) != null || findTeacher(id) != null;
	}

	private boolean addCourseObject(Course course) {
		if (findCourse(course.getClassName()) != null) {
			return false;
		}
		courses.add(course);
		return true;
	}

	public boolean addStudent(String name, int age, int id, int gradeLevel) {
		if (idInUse(id)) {
			return false;
		}
		students.add(new Student(name, age, id, gradeLevel));
		return true;
	}

	public boolean addTeacher(String name, int age, int id, String subject) {
		if (idInUse(id)) {
			return false;
		}
		teachers.add(new Teacher(name, age, id, subject));
		return true;
	}

	public boolean addCourse(String className, int capacity) {
		return addCourseObject(new Course(className, capacity));
	}

	public boolean addOnlineCourse(String className, int capacity, String meetingLink) {
		return addCourseObject(new OnlineCourse(className, capacity, meetingLink));
	}

	public boolean addInPersonCourse(String className, int capacity, String classroom) {
		return addCourseObject(new InPersonCourse(className, capacity, classroom));
	}

	public Student findStudent(int id) {
		for (int i = 0; i < students.size(); i++) {
			if (students.get(i).getId() == id) {
				return students.get(i);
			}
		}
		return null;
	}

	public Teacher findTeacher(int id) {
		for (int i = 0; i < teachers.size(); i++) {
			if (teachers.get(i).getId() == id) {
				return teachers.get(i);
			}
		}
		return null;
	}

	public Course findCourse(String className) {
		for (int i = 0; i < courses.size(); i++) {
			if (courses.get(i).getClassName().equalsIgnoreCase(className)) {
				return courses.get(i);
			}
		}
		return null;
	}

	// unenrolls student from courses
	public boolean removeStudent(int id) {
		Student student = findStudent(id);
		if (student == null) {
			return false;
		}
		ArrayList<Course> studentCourses = student.getEnrolledCourses();
		for (int i = 0; i < studentCourses.size(); i++) {
			studentCourses.get(i).remove(student);
		}
		students.remove(student);
		return true;
	}

	// takes every student out of the course first, then gets rid of course
	public boolean removeCourse(String className) {
		Course course = findCourse(className);
		if (course == null) {
			return false;
		}
		ArrayList<Student> courseStudents = course.getEnrolledStudents();
		for (int i = 0; i < courseStudents.size(); i++) {
			course.remove(courseStudents.get(i));
		}
		courses.remove(course);
		return true;
	}

	public boolean enrollStudent(int studentId, String className) {
		Student student = findStudent(studentId);
		Course course = findCourse(className);
		if (student == null || course == null) {
			return false;
		}
		return course.enroll(student);
	}

	public boolean dropStudent(int studentId, String className) {
		Student student = findStudent(studentId);
		Course course = findCourse(className);
		if (student == null || course == null) {
			return false;
		}
		return course.remove(student);
	}

	public boolean assignTeacher(int teacherId, String className) {
		Teacher teacher = findTeacher(teacherId);
		Course course = findCourse(className);
		if (teacher == null || course == null) {
			return false;
		}
		course.setTeacher(teacher);
		return true;
	}

	public String toString() {
		return "School: " + students.size() + " students, " + teachers.size() + " teachers, " + courses.size()
				+ " courses";
	}

	public boolean saveToFile(String filename) {
		if (filename == null || filename.isEmpty()) {
			return false;
		}
		try {
			PrintWriter out = new PrintWriter(new FileWriter(filename));

			for (int i = 0; i < students.size(); i++) {
				Student s = students.get(i);
				String gradesText = "";
				ArrayList<Double> grades = s.getGrades();
				for (int j = 0; j < grades.size(); j++) {
					if (j > 0) {
						gradesText += ";";
					}
					gradesText += grades.get(j);
				}
				out.println("STUDENT," + s.getName() + "," + s.getAge() + "," + s.getId() + "," + s.getGradeLevel()
						+ "," + gradesText);
			}

			for (int i = 0; i < teachers.size(); i++) {
				Teacher t = teachers.get(i);
				out.println("TEACHER," + t.getName() + "," + t.getAge() + "," + t.getId() + "," + t.getSubject());
			}

			for (int i = 0; i < courses.size(); i++) {
				Course c = courses.get(i);
				if (c.getCourseType().equals("Online")) {
					out.println("ONLINE," + c.getClassName() + "," + c.getCapacity() + "," + c.getLocationInfo());
				} else if (c.getCourseType().equals("In-Person")) {
					out.println("INPERSON," + c.getClassName() + "," + c.getCapacity() + "," + c.getLocationInfo());
				} else {
					out.println("COURSE," + c.getClassName() + "," + c.getCapacity());
				}
			}

			for (int i = 0; i < courses.size(); i++) {
				Course c = courses.get(i);
				if (c.getTeacher() != null) {
					out.println("ASSIGN," + c.getTeacher().getId() + "," + c.getClassName());
				}
			}

			for (int i = 0; i < courses.size(); i++) {
				Course c = courses.get(i);
				ArrayList<Student> enrolled = c.getEnrolledStudents();
				for (int j = 0; j < enrolled.size(); j++) {
					out.println("ENROLL," + enrolled.get(j).getId() + "," + c.getClassName());
				}
			}

			out.close();
			return true;
		} catch (IOException e) {
			return false;
		}
	}

	public boolean loadFromFile(String filename) {
		if (filename == null || filename.isEmpty()) {
			return false;
		}
		try {
			Scanner fileScanner = new Scanner(new File(filename));
			students.clear();
			teachers.clear();
			courses.clear();

			while (fileScanner.hasNextLine()) {
				String line = fileScanner.nextLine();
				if (line.isEmpty()) {
					continue;
				}
				String[] parts = line.split(",");
				String type = parts[0];

				if (type.equals("STUDENT") && parts.length >= 5) {
					String name = parts[1];
					int age = Integer.parseInt(parts[2]);
					int id = Integer.parseInt(parts[3]);
					int gradeLevel = Integer.parseInt(parts[4]);
					addStudent(name, age, id, gradeLevel);

					if (parts.length >= 6 && !parts[5].isEmpty()) {
						Student s = findStudent(id);
						String[] gradeParts = parts[5].split(";");
						for (int i = 0; i < gradeParts.length; i++) {
							s.addGrade(Double.parseDouble(gradeParts[i]));
						}
					}
				} else if (type.equals("TEACHER") && parts.length >= 5) {
					String name = parts[1];
					int age = Integer.parseInt(parts[2]);
					int id = Integer.parseInt(parts[3]);
					String subject = parts[4];
					addTeacher(name, age, id, subject);
				} else if (type.equals("COURSE") && parts.length >= 3) {
					String className = parts[1];
					int capacity = Integer.parseInt(parts[2]);
					addCourse(className, capacity);
				} else if (type.equals("ONLINE") && parts.length >= 4) {
					String className = parts[1];
					int capacity = Integer.parseInt(parts[2]);
					String link = parts[3];
					addOnlineCourse(className, capacity, link);
				} else if (type.equals("INPERSON") && parts.length >= 4) {
					String className = parts[1];
					int capacity = Integer.parseInt(parts[2]);
					String room = parts[3];
					addInPersonCourse(className, capacity, room);
				} else if (type.equals("ASSIGN") && parts.length >= 3) {
					int teacherId = Integer.parseInt(parts[1]);
					String className = parts[2];
					assignTeacher(teacherId, className);
				} else if (type.equals("ENROLL") && parts.length >= 3) {
					int studentId = Integer.parseInt(parts[1]);
					String className = parts[2];
					enrollStudent(studentId, className);
				}
			}

			fileScanner.close();
			return true;
		} catch (FileNotFoundException e) {
			return false;
		}
	}

}