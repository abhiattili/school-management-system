package school;

import java.util.ArrayList;

public class Student extends Person {
	private int gradeLevel;
	private ArrayList<Double> grades;
	private ArrayList<Course> enrolledCourses;

	public Student(String name, int age, int id, int gradeLevel) {
		super(name, age, id);
		if (gradeLevel >= 1 && gradeLevel <= 12) {
			this.gradeLevel = gradeLevel;
		} else {
			this.gradeLevel = 1;
		}
		this.grades = new ArrayList<Double>();
		this.enrolledCourses = new ArrayList<Course>();
	}

	public int getGradeLevel() {
		return gradeLevel;
	}

	public void setGradeLevel(int gradeLevel) {
		if (gradeLevel >= 1 && gradeLevel <= 12) {
			this.gradeLevel = gradeLevel;
		}
	}

	public ArrayList<Double> getGrades() {
		return new ArrayList<Double>(grades);
	}

	public ArrayList<Course> getEnrolledCourses() {
		return new ArrayList<Course>(enrolledCourses);
	}

	public void addGrade(double grade) {
		if (grade >= 0 && grade <= 100) {
			grades.add(grade);
		}
	}

	public double getAverageGrade() {
		if (grades.size() == 0) {
			return 0.0;
		}
		return sumGrades(0) / grades.size();
	}

	// adds grades from index to end of list
	public double sumGrades(int index) {
		if (index < 0 || index >= grades.size()) {
			return 0.0;
		}
		return grades.get(index) + sumGrades(index + 1);
	}

	public void addCourse(Course course) {
		if (course != null && !enrolledCourses.contains(course)) {
			enrolledCourses.add(course);
		}
	}

	public void removeCourse(Course course) {
		enrolledCourses.remove(course);
	}

	// overrides getRole in superclass
	public String getRole() {
		return "Student";
	}
}