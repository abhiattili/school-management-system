package school;

public class OnlineCourse extends Course {
	private String meetingLink;

	public OnlineCourse(String className, int capacity, String meetingLink) {
		super(className, capacity);
		if (meetingLink == null || meetingLink.isEmpty()) {
			this.meetingLink = "Unknown";
		} else {
			this.meetingLink = meetingLink;
		}
	}

	public String getMeetingLink() {
		return meetingLink;
	}

	public void setMeetingLink(String meetingLink) {
		if (meetingLink != null && !meetingLink.isEmpty()) {
			this.meetingLink = meetingLink;
		}
	}

	// overrides superclass
	public String getCourseType() {
		return "Online";
	}

	// overrides supclass
	public String getLocationInfo() {
		return meetingLink;
	}
}