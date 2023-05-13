package au.edu.anu.g2.myeducationalapp.parser;

import java.util.ArrayList;
import java.util.List;

public class SearchUser {
    private static SearchUser instance;
    private final List<CourseParticipant> courseParticipants;

    private SearchUser() {
        // TODO: load user data from Firebase
        courseParticipants = new ArrayList<>();
    }

    public static synchronized SearchUser getInstance() {
        if (instance == null) {
            instance = new SearchUser();
        }
        return instance;
    }

    /**
     * Search for course participants by their first name.
     * @param firstName first name of the person to be queried
     * @return a list of people with matching first names
     */
    public List<CourseParticipant> searchByFirstName(String firstName) {
        List<CourseParticipant> results = new ArrayList<>();
        for (CourseParticipant participant : courseParticipants) {
            if (participant.getFirstName().equals(firstName)) {
                results.add(participant);
            }
        }
        return results;
    }

    /**
     * Search for course participants by their last name.
     * @param lastName last name of the person to be queried
     * @return a list of people with matching last names
     */
    public List<CourseParticipant> searchByLastName(String lastName) {
        List<CourseParticipant> results = new ArrayList<>();
        for (CourseParticipant participant : courseParticipants) {
            if (participant.getLastName().equalsIgnoreCase(lastName)) {
                results.add(participant);
            }
        }
        return results;
    }

    /**
     * Search for course participants by the course code
     * @param course course code to be queried
     * @return a list of people enrolled in the course
     */
    public List<CourseParticipant> searchByCourseEnrolled(String course) {
        List<CourseParticipant> results = new ArrayList<>();
        for (CourseParticipant participant : courseParticipants) {
            if (participant.getCourseEnrolled().equalsIgnoreCase(course)) {
                results.add(participant);
            }
        }
        return results;
    }
}
