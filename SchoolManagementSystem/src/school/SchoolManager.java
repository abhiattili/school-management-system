package school;

import java.util.ArrayList;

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
}