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

	@Test
	public void testCourseConstructor() {
		Course c = new Course("", 0);
		System.out.println(c.getClassName());
		System.out.println(c.getCapacity());
	}

	@Test
	public void testGetClassName() {
		Course c = new Course("", 5);
		System.out.println(c.getClassName());
	}

	@Test
	public void testGetCapacity() {
		Course c = new Course("Math", -1);
		System.out.println(c.getCapacity());
	}

	@Test
	public void testGetEnrolledStudents() {
		Course c = new Course("Math", 30);
		System.out.println(c.getEnrolledStudents().size());
	}

	@Test
	public void testGetTeacher() {
		Course c = new Course("Math", 30);
		System.out.println(c.getTeacher());
	}

	@Test
	public void testSetTeacher() {
		Course c = new Course("Math", 30);
		Teacher t = new Teacher("Neel", 40, 2, "Math");
		c.setTeacher(t);
		c.setTeacher(null);
		System.out.println(c.getTeacher().getName());
	}

	@Test
	public void testCourseGetAverageGrade() {
		Course c = new Course("Math", 30);
		System.out.println(c.getAverageGrade());
	}

	@Test
	public void testCanEnroll() {
		Course c = new Course("Math", 1);
		Student s1 = new Student("Abhi", 19, 1, 12);
		Student s2 = new Student("Neel", 16, 3, 10);
		Person p = new Person("Neel", 40, 4);
		c.enroll(s1);
		System.out.println(c.canEnroll(s2));
		System.out.println(c.canEnroll(p));
		System.out.println(c.canEnroll(null));
	}

	@Test
	public void testCanRemove() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(c.canRemove(s));
	}

	@Test
	public void testEnroll() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(c.enroll(s));
		System.out.println(c.enroll(s));
		System.out.println(c.enroll(null));
	}

	@Test
	public void testRemove() {
		Course c = new Course("Math", 30);
		Student s = new Student("Abhi", 19, 1, 12);
		System.out.println(c.remove(s));
	}

	@Test
	public void testGetCourseType() {
		Course c = new Course("", 0);
		System.out.println(c.getCourseType());
	}

	@Test
	public void testGetLocationInfo() {
		Course c = new Course("", 0);
		System.out.println(c.getLocationInfo());
	}

	// online course edge cases vvvv

	@Test
	public void testOnlineCourseConstructor() {
		OnlineCourse c = new OnlineCourse("", 0, "");
		System.out.println(c.getClassName());
		System.out.println(c.getCapacity());
		System.out.println(c.getMeetingLink());
	}

	@Test
	public void testGetMeetingLink() {
		OnlineCourse c = new OnlineCourse("Math", 30, null);
		System.out.println(c.getMeetingLink());
	}

	@Test
	public void testSetMeetingLink() {
		OnlineCourse c = new OnlineCourse("Math", 30, "https://zoom.us/j/12345");
		c.setMeetingLink("");
		System.out.println(c.getMeetingLink());
	}

	@Test
	public void testOnlineGetCourseType() {
		Course c = new OnlineCourse("", 0, "");
		System.out.println(c.getCourseType());
	}

	@Test
	public void testOnlineGetLocationInfo() {
		Course c = new OnlineCourse("", 0, "");
		System.out.println(c.getLocationInfo());
	}

	// in-person course edge cases vv

	@Test
	public void testInPersonCourseConstructor() {
		InPersonCourse c = new InPersonCourse("", 0, "");
		System.out.println(c.getClassName());
		System.out.println(c.getCapacity());
		System.out.println(c.getClassroom());
	}

	@Test
	public void testGetClassroom() {
		InPersonCourse c = new InPersonCourse("Math", 30, null);
		System.out.println(c.getClassroom());
	}

	@Test
	public void testSetClassroom() {
		InPersonCourse c = new InPersonCourse("Math", 30, "Room 101");
		c.setClassroom("");
		System.out.println(c.getClassroom());
	}

	@Test
	public void testInPersonGetCourseType() {
		Course c = new InPersonCourse("", 0, "");
		System.out.println(c.getCourseType());
	}

	@Test
	public void testInPersonGetLocationInfo() {
		Course c = new InPersonCourse("", 0, "");
		System.out.println(c.getLocationInfo());
	}

	// school manager edge cases vvvv

	@Test
	public void testManagerConstructor() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.getStudents().size());
		System.out.println(m.getTeachers().size());
		System.out.println(m.getCourses().size());
	}

	@Test
	public void testManagerAddStudent() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.addStudent("Abhi", 19, 1, 12));
		System.out.println(m.addStudent("Neel", 16, 1, 10));
	}

	@Test
	public void testManagerAddTeacher() {
		SchoolManager m = new SchoolManager();
		m.addStudent("Abhi", 19, 1, 12);
		System.out.println(m.addTeacher("Neel", 40, 1, "Math"));
	}

	@Test
	public void testManagerAddCourse() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.addCourse("Math", 30));
		System.out.println(m.addCourse("math", 30));
	}

	@Test
	public void testManagerAddOnlineCourse() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.addOnlineCourse("", 0, ""));
		System.out.println(m.addOnlineCourse("", 0, ""));
	}

	@Test
	public void testManagerAddInPersonCourse() {
		SchoolManager m = new SchoolManager();
		m.addOnlineCourse("Math", 30, "https://zoom.us/j/12345");
		System.out.println(m.addInPersonCourse("Math", 30, "Room 101"));
	}

	@Test
	public void testManagerFindStudent() {
		SchoolManager m = new SchoolManager();
		m.addTeacher("Neel", 40, 2, "Math");
		System.out.println(m.findStudent(2));
		System.out.println(m.findStudent(99));
	}

	@Test
	public void testManagerFindTeacher() {
		SchoolManager m = new SchoolManager();
		m.addStudent("Abhi", 19, 1, 12);
		System.out.println(m.findTeacher(1));
	}

	@Test
	public void testManagerFindCourse() {
		SchoolManager m = new SchoolManager();
		m.addCourse("Math", 30);
		System.out.println(m.findCourse(null));
		System.out.println(m.findCourse("Science"));
	}

	@Test
	public void testManagerRemoveStudent() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.removeStudent(99));
	}

	@Test
	public void testManagerRemoveCourse() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.removeCourse("Nope"));
	}

	@Test
	public void testManagerEnrollStudent() {
		SchoolManager m = new SchoolManager();
		m.addStudent("Abhi", 19, 1, 12);
		m.addStudent("Neel", 16, 3, 10);
		m.addCourse("Math", 1);
		System.out.println(m.enrollStudent(1, "Math"));
		System.out.println(m.enrollStudent(3, "Math"));
		System.out.println(m.enrollStudent(99, "Math"));
	}

	@Test
	public void testManagerDropStudent() {
		SchoolManager m = new SchoolManager();
		m.addStudent("Abhi", 19, 1, 12);
		m.addCourse("Math", 30);
		System.out.println(m.dropStudent(1, "Math"));
		System.out.println(m.dropStudent(1, "Nope"));
	}

	@Test
	public void testManagerAssignTeacher() {
		SchoolManager m = new SchoolManager();
		m.addTeacher("Neel", 40, 2, "Math");
		m.addCourse("Math", 30);
		System.out.println(m.assignTeacher(99, "Math"));
		System.out.println(m.assignTeacher(2, "Nope"));
	}

	@Test
	public void testManagerGetStudents() {
		SchoolManager m = new SchoolManager();
		m.addStudent("Abhi", 19, 1, 12);
		m.getStudents().clear();
		System.out.println(m.getStudents().size());
	}

	@Test
	public void testManagerGetTeachers() {
		SchoolManager m = new SchoolManager();
		m.addTeacher("Neel", 40, 2, "Math");
		m.getTeachers().clear();
		System.out.println(m.getTeachers().size());
	}

	@Test
	public void testManagerGetCourses() {
		SchoolManager m = new SchoolManager();
		m.addCourse("Math", 30);
		m.getCourses().clear();
		System.out.println(m.getCourses().size());
	}

	@Test
	public void testManagerToString() {
		SchoolManager m = new SchoolManager();
		System.out.println(m);
	}

	// file save and load edge cases vvvv

	@Test
	public void testSaveToFile() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.saveToFile(""));
		System.out.println(m.saveToFile(null));
	}

	@Test
	public void testLoadFromFile() {
		SchoolManager m = new SchoolManager();
		System.out.println(m.loadFromFile("does_not_exist.txt"));
		System.out.println(m.loadFromFile(""));
	}

}