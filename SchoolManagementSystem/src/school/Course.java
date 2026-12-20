package school;

import java.util.ArrayList;

public class Course implements Enrollable {
	private String className;
	private int capacity;
	private ArrayList<Student> enrolledStudents;
	private Teacher teacher;

	public Course(String className, int capacity) {
		if (className == null || className.isEmpty()) {
			this.className = "Unknown";
		} else {
			this.className = className;
		}
		if (capacity < 1) {
			this.capacity = 30;
		} else {
			this.capacity = capacity;
		}
		this.enrolledStudents = new ArrayList<Student>();
		this.teacher = null;
	}

	public String getClassName() {
		return className;
	}

	public int getCapacity() {
		return capacity;
	}

	public ArrayList<Student> getEnrolledStudents() {
		return new ArrayList<Student>(enrolledStudents);
	}

	public Teacher getTeacher() {
		return teacher;
	}

	public void setTeacher(Teacher teacher) {
		if (teacher != null) {
			this.teacher = teacher;
			teacher.assignCourse(this);
		}
	}

	// average of the enrolled students' average grades
	public double getAverageGrade() {
		if (enrolledStudents.size() == 0) {
			return 0.0;
		}
		double total = 0.0;
		for (int i = 0; i < enrolledStudents.size(); i++) {
			total += enrolledStudents.get(i).getAverageGrade();
		}
		return total / enrolledStudents.size();
	}

	public boolean canEnroll(Person person) {
		if (!(person instanceof Student)) {
			return false;
		}
		return !enrolledStudents.contains(person) && enrolledStudents.size() < capacity;
	}

	public boolean canRemove(Person person) {
		if (!(person instanceof Student)) {
			return false;
		}
		return enrolledStudents.contains(person);
	}

	public boolean enroll(Student student) {
		if (!canEnroll(student)) {
			return false;
		}
		enrolledStudents.add(student);
		student.addCourse(this);
		return true;
	}

	public boolean remove(Student student) {
		if (!canRemove(student)) {
			return false;
		}
		enrolledStudents.remove(student);
		student.removeCourse(this);
		return true;
	}

	// to be overriden
	public String getCourseType() {
		return "Course";
	}

	public String getLocationInfo() {
		return "No location";
	}
}