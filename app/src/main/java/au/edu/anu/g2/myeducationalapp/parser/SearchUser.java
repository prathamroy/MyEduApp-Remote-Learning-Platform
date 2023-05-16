package au.edu.anu.g2.myeducationalapp.parser;

import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.data.User;
import au.edu.anu.g2.myeducationalapp.ui.SearchUserActivity;

public class SearchUser {
    private static SearchUser instance;
    private static List<User> users;

    private SearchUser() {
        // TODO: load user data from Firebase
        users = new ArrayList<>();
    }

    public static synchronized SearchUser getInstance() {
        if (instance == null) {
            instance = new SearchUser();
        }
        return instance;
    }

    public void setData(List<User> users) {
        SearchUser.users = users;
    }

    public int getUsers() {
        return users.size();
    }

    /**
     * Search for course participants by their first name.
     * @param firstName first name of the person to be queried
     * @return a list of people with matching first names
     */
    public synchronized List<User> searchByFirstName(String firstName) {
        List<User> results = new ArrayList<>();
        for (User participant : users) {
            if (participant.getFirstName().toLowerCase().startsWith(firstName.toLowerCase())) {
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
    public List<User> searchByLastName(String lastName) {
        List<User> results = new ArrayList<>();
        for (User participant : users) {
            if (participant.getLastName().toLowerCase().startsWith(lastName.toLowerCase())) {
                results.add(participant);
            }
        }
        return results;
    }

    /**
     * Search for course participants by their phone number.
     * @param phoneNumber last name of the person to be queried
     * @return a list of people with matching last names
     */
    public List<User> searchByPhoneNumber(String phoneNumber) {
        List<User> results = new ArrayList<>();
        for (User participant : users) {
            if (participant.getTel().toLowerCase().startsWith(phoneNumber.toLowerCase())) {
                results.add(participant);
            }
        }
        return results;
    }

    /**
     * Search for course participants by their email address.
     * @param emailAddress last name of the person to be queried
     * @return a list of people with matching last names
     */
    public List<User> searchByEmailAddress(String emailAddress) {
        List<User> results = new ArrayList<>();
        for (User participant : users) {
            if (participant.getEmail().toLowerCase().startsWith(emailAddress.toLowerCase())) {
                results.add(participant);
            }
        }
        return results;
    }

//    /**
//     * Search for course participants by the course code
//     * @param course course code to be queried
//     * @return a list of people enrolled in the course
//     */
//    public List<User> searchByCourseEnrolled(String course) {
//        List<User> results = new ArrayList<>();
//        for (User participant : courseParticipants) {
//            if (participant.getCourseEnrolled().toLowerCase().startsWith(getCourseEnrolled.toLowerCase())) {
//                results.add(participant);
//            }
//        }
//        return results;
//    }
}
