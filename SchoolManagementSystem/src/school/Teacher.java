package school;

import java.util.ArrayList;

public class Teacher extends Person {
	private String subject;
	private ArrayList<Course> assignedCourses;

	public Teacher(String name, int age, int id, String subject) {
		super(name, age, id);
		if (subject == null || subject.isEmpty()) {
			this.subject = "Unknown";
		} else {
			this.subject = subject;
		}
		this.assignedCourses = new ArrayList<Course>();
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		if (subject != null && !subject.isEmpty()) {
			this.subject = subject;
		}
	}

	public ArrayList<Course> getAssignedCourses() {
		return new ArrayList<Course>(assignedCourses);
	}

	public void assignCourse(Course course) {
		if (course != null && !assignedCourses.contains(course)) {
			assignedCourses.add(course);
		}
	}

	// overrides getRole in superclass
	public String getRole() {
		return "Teacher";
	}
}