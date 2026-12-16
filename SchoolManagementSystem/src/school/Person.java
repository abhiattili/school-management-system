package school;
public class Person {
	private String name;
	private int age;
	private final int id;
	
	public Person(String name, int age, int id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getId() {
        return id;
    }
    
    //to be overriden
    public  String getRole() {
    	return "Person";
    }
    public String toString() {
        return name + ": " + getRole() + " #" + id + ", age " + age;
    }
}
