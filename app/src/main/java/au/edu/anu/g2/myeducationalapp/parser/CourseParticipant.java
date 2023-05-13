package au.edu.anu.g2.myeducationalapp.parser;

public class CourseParticipant {
    private final String firstName;
    private final String lastName;
    private final String courseEnrolled;

    public CourseParticipant(String firstName, String lastName, String courseEnrolled) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.courseEnrolled = courseEnrolled;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCourseEnrolled() {
        return courseEnrolled;
    }
}
