package school;

public class Person {
	private String name;
	private int age;
	private final int id;

	public Person(String name, int age, int id) {
		if (name == null || name.isEmpty()) {
			this.name = "Unknown";
		} else {
			this.name = name;
		}
		if (age < 0) {
			this.age = 0;
		} else {
			this.age = age;
		}
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name != null && !name.isEmpty()) {
			this.name = name;
		}
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age >= 0) {
			this.age = age;
		}
	}

	public int getId() {
		return id;
	}

	// to be overriden
	public String getRole() {
		return "Person";
	}

	public String toString() {
		return name + ": " + getRole() + " #" + id + ", age " + age;
	}
}