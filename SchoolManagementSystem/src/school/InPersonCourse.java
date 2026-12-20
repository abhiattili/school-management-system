package school;

public class InPersonCourse extends Course {
	private String classroom;

	public InPersonCourse(String className, int capacity, String classroom) {
		super(className, capacity);
		if (classroom == null || classroom.isEmpty()) {
			this.classroom = "Unknown";
		} else {
			this.classroom = classroom;
		}
	}

	public String getClassroom() {
		return classroom;
	}

	public void setClassroom(String classroom) {
		if (classroom != null && !classroom.isEmpty()) {
			this.classroom = classroom;
		}
	}

	// overrides superclass
	public String getCourseType() {
		return "In-Person";
	}

	// overrides supclass
	public String getLocationInfo() {
		return classroom;
	}
}