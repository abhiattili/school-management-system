package tests;

import org.junit.Test;

import school.*;

public class StudentTests {

	// person tests vvvv

	@Test
	public void testPersonConstructor() {
		Person p = new Person("Abhi", 19, 1);
		System.out.println(p);
	}

	@Test
	public void testPersonToString() {
		Person p = new Person("Abhi", 19, 1);
		System.out.println(p.toString());
	}

	@Test
	public void testGetName() {
		Person p = new Person("Abhi", 19, 1);
		System.out.println(p.getName());
	}

	@Test
	public void testGetAge() {
		Person p = new Person("Abhi", 19, 1);
		System.out.println(p.getAge());
	}

	@Test
	public void testGetId() {
		Person p = new Person("Abhi", 19, 1);
		System.out.println(p.getId());
	}

	@Test
	public void testGetRole() {
		Person p = new Person("Abhi", 19, 1);
		System.out.println(p.getRole());
	}

	@Test
	public void testSetName() {
		Person p = new Person("Abhi", 19, 1);
		p.setName("Neel");
		System.out.println(p.getName());
	}

	@Test
	public void testSetAge() {
		Person p = new Person("Abhi", 19, 1);
		p.setAge(20);
		System.out.println(p.getAge());
	}

	// student tests vv

	@Test
	public void testStudentConstructor() {
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(s);
	}

	@Test
	public void testStudentGetRole() {
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(s.getRole());
	}

	@Test
	public void testGetGradeLevel() {
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(s.getGradeLevel());
	}

	@Test
	public void testSetGradeLevel() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.setGradeLevel(11);
		System.out.println(s.getGradeLevel());
	}

	@Test
	public void testGetGrades() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.addGrade(90);
		s.addGrade(85.5);
		System.out.println(s.getGrades());
	}

	@Test
	public void testAddGrade() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.addGrade(95);
		System.out.println(s.getGrades());
	}

	@Test
	public void testGetAverageGrade() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.addGrade(90);
		s.addGrade(80);
		System.out.println(s.getAverageGrade());
	}

	@Test
	public void testSumGrades() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.addGrade(90);
		s.addGrade(80);
		System.out.println(s.sumGrades(0));
	}

	@Test
	public void testGetEnrolledCourses() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.addCourse(new Course("Math", 30));
		System.out.println(s.getEnrolledCourses().size());
	}

	@Test
	public void testAddCourse() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.addCourse(new Course("Math", 30));
		System.out.println(s.getEnrolledCourses().size());
	}

	@Test
	public void testRemoveCourse() {
		Student s = new Student("Abhi", 19, 1, 12);
		Course c = new Course("Math", 30);
		s.addCourse(c);
		s.removeCourse(c);
		System.out.println(s.getEnrolledCourses().size());
	}

	// teacher tests vvvv

	@Test
	public void testTeacherConstructor() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		System.out.println(t);
	}

	@Test
	public void testTeacherGetRole() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		System.out.println(t.getRole());
	}

	@Test
	public void testGetSubject() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		System.out.println(t.getSubject());
	}

	@Test
	public void testSetSubject() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		t.setSubject("Science");
		System.out.println(t.getSubject());
	}

	@Test
	public void testGetAssignedCourses() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		t.assignCourse(new Course("Math", 30));
		System.out.println(t.getAssignedCourses().size());
	}

	@Test
	public void testAssignCourse() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		t.assignCourse(new Course("Math", 30));
		System.out.println(t.getAssignedCourses().size());
	}

	// course tests vv

}