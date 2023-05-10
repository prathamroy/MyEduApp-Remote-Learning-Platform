package au.edu.anu.g2.myeducationalapp.parser;

import java.util.ArrayList;
import java.util.List;

public class MyDataModel {
    private static MyDataModel instance;
    private List<CourseParticipant> courseParticipants;

    public MyDataModel() {
        courseParticipants = new ArrayList<>();
    }

    public static synchronized MyDataModel getInstance() {
        if (instance == null) {
            instance = new MyDataModel();
        }
        return instance;
    }
    public List<CourseParticipant> searchByFirstName(String firstName) {
        List<CourseParticipant> results = new ArrayList<>();
        for (CourseParticipant participant : courseParticipants) {
            if (participant.getFirstName().equals(firstName)) {
                results.add(participant);
            }
        }
        return results;
    }

    public List<CourseParticipant> searchByLastName(String lastName) {
        List<CourseParticipant> results = new ArrayList<>();
        for (CourseParticipant participant : courseParticipants) {
            if (participant.getLastName().equalsIgnoreCase(lastName)) {
                results.add(participant);
            }
        }
        return results;
    }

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