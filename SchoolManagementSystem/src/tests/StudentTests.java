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

    // teacher tests vvvv

    // course tests vv

}