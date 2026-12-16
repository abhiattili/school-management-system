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

	// teacher edge cases vvvv

	// course edge cases vv

}