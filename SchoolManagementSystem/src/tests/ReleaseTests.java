package tests;

import org.junit.Test;

import school.*;

//testing edge cases
public class ReleaseTests {

	// person edge cases vvvv

	@Test
	public void testPersonConstructor() {
		Person p = new Person("", -5, 1);
		System.out.println(p);
	}

	@Test
	public void testPersonToString() {
		Person p = new Person("Neel", 0, 0);
		System.out.println(p.toString());
	}

	@Test
	public void testGetName() {
		Person p = new Person("", 19, 1);
		System.out.println(p.getName());
	}

	@Test
	public void testGetAge() {
		Person p = new Person("Neel", -5, 2);
		System.out.println(p.getAge());
	}

	@Test
	public void testGetId() {
		Person p1 = new Person("Abhi", 19, 1);
		Person p2 = new Person("Neel", 16, 1);
		System.out.println(p1.getId());
		System.out.println(p2.getId());
	}

	@Test
	public void testGetRole() {
		Person p = new Person("", -5, 1);
		System.out.println(p.getRole());
	}

	@Test
	public void testSetName() {
		Person p = new Person("Abhi", 19, 1);
		p.setName("");
		System.out.println(p.getName());
	}

	@Test
	public void testSetAge() {
		Person p = new Person("Abhi", 19, 1);
		p.setAge(-1);
		System.out.println(p.getAge());
	}

	// student edge cases vv

	@Test
	public void testStudentConstructor() {
		Student s = new Student("", -5, 1, 0);
		System.out.println(s);
		System.out.println(s.getGradeLevel());
	}

	@Test
	public void testStudentGetRole() {
		Student s = new Student("", -5, 1, 0);
		System.out.println(s.getRole());
	}

	@Test
	public void testGetGradeLevel() {
		Student s = new Student("Neel", 16, 2, 13);
		System.out.println(s.getGradeLevel());
	}

	@Test
	public void testSetGradeLevel() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.setGradeLevel(0);
		System.out.println(s.getGradeLevel());
	}

	@Test
	public void testGetGrades() {
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(s.getGrades());
	}

	@Test
	public void testAddGrade() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.addGrade(101);
		s.addGrade(-1);
		s.addGrade(100);
		s.addGrade(0);
		System.out.println(s.getGrades());
	}

	@Test
	public void testGetAverageGrade() {
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(s.getAverageGrade());
	}

	@Test
	public void testSumGrades() {
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(s.sumGrades(0));
		s.addGrade(90);
		System.out.println(s.sumGrades(5));
	}

	@Test
	public void testGetEnrolledCourses() {
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(s.getEnrolledCourses().size());
	}

	@Test
	public void testAddCourse() {
		Student s = new Student("Abhi", 19, 1, 12);
		Course c = new Course("Math", 30);
		s.addCourse(c);
		s.addCourse(c);
		s.addCourse(null);
		System.out.println(s.getEnrolledCourses().size());
	}

	@Test
	public void testRemoveCourse() {
		Student s = new Student("Abhi", 19, 1, 12);
		s.removeCourse(new Course("Math", 30));
		System.out.println(s.getEnrolledCourses().size());
	}

	// teacher edge cases vvvv

	@Test
	public void testTeacherConstructor() {
		Teacher t = new Teacher("", -5, 2, "");
		System.out.println(t);
		System.out.println(t.getSubject());
	}

	@Test
	public void testTeacherGetRole() {
		Teacher t = new Teacher("", -5, 2, "");
		System.out.println(t.getRole());
	}

	@Test
	public void testGetSubject() {
		Teacher t = new Teacher("Neel", 40, 2, "");
		System.out.println(t.getSubject());
	}

	@Test
	public void testSetSubject() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		t.setSubject("");
		System.out.println(t.getSubject());
	}

	@Test
	public void testGetAssignedCourses() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		System.out.println(t.getAssignedCourses().size());
	}

	@Test
	public void testAssignCourse() {
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		Course c = new Course("Math", 30);
		t.assignCourse(c);
		t.assignCourse(c);
		t.assignCourse(null);
		System.out.println(t.getAssignedCourses().size());
	}

	// course edge cases vv

}