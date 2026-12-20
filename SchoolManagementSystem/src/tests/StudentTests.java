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

	@Test
	public void testCourseConstructor() {
		Course c = new Course("Math", 30);
		System.out.println(c.getClassName());
		System.out.println(c.getCapacity());
	}

	@Test
	public void testGetClassName() {
		Course c = new Course("Math", 30);
		System.out.println(c.getClassName());
	}

	@Test
	public void testGetCapacity() {
		Course c = new Course("Math", 30);
		System.out.println(c.getCapacity());
	}

	@Test
	public void testGetEnrolledStudents() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		c.enroll(s);
		System.out.println(c.getEnrolledStudents().get(0).getName());
	}

	@Test
	public void testGetTeacher() {
		Course c = new Course("Math", 30);
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		c.setTeacher(t);
		System.out.println(c.getTeacher().getName());
	}

	@Test
	public void testSetTeacher() {
		Course c = new Course("Math", 30);
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		c.setTeacher(t);
		System.out.println(c.getTeacher().getName());
		System.out.println(t.getAssignedCourses().size());
	}

	@Test
	public void testCourseGetAverageGrade() {
		Course c = new Course("Math", 30);
		Student s1 = new Student("Abhi", 19, 1, 12);
		Student s2 = new Student("Neel", 16, 3, 10);
		s1.addGrade(90);
		s1.addGrade(80);
		s2.addGrade(70);
		c.enroll(s1);
		c.enroll(s2);
		System.out.println(c.getAverageGrade());
	}

	@Test
	public void testCanEnroll() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(c.canEnroll(s));
	}

	@Test
	public void testCanRemove() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		c.enroll(s);
		System.out.println(c.canRemove(s));
	}

	@Test
	public void testEnroll() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(c.enroll(s));
		System.out.println(c.getEnrolledStudents().size());
		System.out.println(s.getEnrolledCourses().size());
	}

	@Test
	public void testRemove() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		c.enroll(s);
		System.out.println(c.remove(s));
		System.out.println(c.getEnrolledStudents().size());
		System.out.println(s.getEnrolledCourses().size());
	}

	@Test
	public void testGetCourseType() {
		Course c = new Course("Math", 30);
		System.out.println(c.getCourseType());
	}

	@Test
	public void testGetLocationInfo() {
		Course c = new Course("Math", 30);
		System.out.println(c.getLocationInfo());
	}

	// online course tests vvvv

	@Test
	public void testOnlineCourseConstructor() {
		OnlineCourse c = new OnlineCourse("Math", 30, "https://zoom.us/j/12345");
		System.out.println(c.getClassName());
		System.out.println(c.getCapacity());
		System.out.println(c.getMeetingLink());
	}

	@Test
	public void testGetMeetingLink() {
		OnlineCourse c = new OnlineCourse("Math", 30, "https://zoom.us/j/12345");
		System.out.println(c.getMeetingLink());
	}

	@Test
	public void testSetMeetingLink() {
		OnlineCourse c = new OnlineCourse("Math", 30, "https://zoom.us/j/12345");
		c.setMeetingLink("https://zoom.us/j/67890");
		System.out.println(c.getMeetingLink());
	}

	@Test
	public void testOnlineGetCourseType() {
		Course c = new OnlineCourse("Math", 30, "https://zoom.us/j/12345");
		System.out.println(c.getCourseType());
	}

	@Test
	public void testOnlineGetLocationInfo() {
		Course c = new OnlineCourse("Math", 30, "https://zoom.us/j/12345");
		System.out.println(c.getLocationInfo());
	}

	// in-person course tests vv

	@Test
	public void testInPersonCourseConstructor() {
		InPersonCourse c = new InPersonCourse("Math", 30, "Room 101");
		System.out.println(c.getClassName());
		System.out.println(c.getCapacity());
		System.out.println(c.getClassroom());
	}

	@Test
	public void testGetClassroom() {
		InPersonCourse c = new InPersonCourse("Math", 30, "Room 101");
		System.out.println(c.getClassroom());
	}

	@Test
	public void testSetClassroom() {
		InPersonCourse c = new InPersonCourse("Math", 30, "Room 101");
		c.setClassroom("Room 202");
		System.out.println(c.getClassroom());
	}

	@Test
	public void testInPersonGetCourseType() {
		Course c = new InPersonCourse("Math", 30, "Room 101");
		System.out.println(c.getCourseType());
	}

	@Test
	public void testInPersonGetLocationInfo() {
		Course c = new InPersonCourse("Math", 30, "Room 101");
		System.out.println(c.getLocationInfo());
	}
}