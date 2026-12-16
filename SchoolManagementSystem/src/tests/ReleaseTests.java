package tests;

import org.junit.Test;

import school.*;
//testing edge cases
public class ReleaseTests {

    // person edge cases vvvv

    @Test
    public void testPersonEmptyName() {
        Person p = new Person("", 19, 1);
        System.out.println(p);
    }

    @Test
    public void testPersonZeroAge() {
        Person p = new Person("Neel", 0, 2);
        System.out.println(p);
    }

    @Test
    public void testPersonNegativeAge() {
    	
        Person p = new Person("Abhi", -5, 3);
        System.out.println(p);
    }

    @Test
    public void testSetNameToEmpty() {
        Person p = new Person("Abhi", 19, 1);
        p.setName("");
        System.out.println(p);
    }

    @Test
    public void testTwoPeopleSameId() {
        Person p1 = new Person("Abhi", 19, 1);
        Person p2 = new Person("Neel", 16, 1);
        System.out.println(p1);
        System.out.println(p2);
    }

    // student edge cases vv

    // teacher edge cases vvvv

    // course edge cases vv

}