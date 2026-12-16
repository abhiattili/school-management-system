package school;

import java.util.ArrayList;

//skeleton for now
public class Course implements Enrollable {
	private String className;
	private int capacity;
	private ArrayList<Student> enrolledStudents;
	private Teacher teacher;

	public Course(String className, int capacity) {
		this.className = className;
		this.capacity = capacity;
		this.enrolledStudents = new ArrayList<Student>();
		this.teacher = null;
	}

	public String getClassName() {
		return className;
	}

	// fix later
	public boolean canEnroll(Person person) {
		return false;
	}

	public boolean canRemove(Person person) {
		return false;
	}
}