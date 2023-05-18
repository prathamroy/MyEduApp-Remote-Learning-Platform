package au.edu.anu.g2.myeducationalapp.parser;

import java.util.ArrayList;
import java.util.List;

import au.edu.anu.g2.myeducationalapp.data.User;

import static au.edu.anu.g2.myeducationalapp.parser.Parser.SearchTerm.*;

/**
 * @author Pratham
 * @feature Basic feature 4 (tokeniser and parser), [Search-Filter]
 */
public class SearchUser {
    private static SearchUser instance;
    private static List<User> users;

    private SearchUser() {
        users = new ArrayList<>();
    }

    public static synchronized SearchUser getInstance() {
        if (instance == null) {
            instance = new SearchUser();
        }
        return instance;
    }

    /**
     * Set the source of data with a particular list of users.
     * @param users a List of users
     */
    public void setData(List<User> users) {
        SearchUser.users = users;
    }

    /**
     * Retrieve the total number of users in the dataset.
     * @return size of the user dataset
     */
    public int getUsers() {
        return users.size();
    }

    /**
     * Given the type of attribute as the search criterion, perform the search for the user dataset.
     * @param type search criterion
     * @param str search input
     * @return list of users as the result
     */
    public List<User> search(int type, String str) {
        List<User> results = new ArrayList<>();

        switch (type) {
            case FIRST_NAME: results = searchByFirstName(str); break;
            case LAST_NAME: results = searchByLastName(str); break;
            case PHONE_NUMBER: results = searchByPhoneNumber(str); break;
            case EMAIL_ADDRESS: results = searchByEmailAddress(str); break;
            default: break;
        }

        return results;
    }

    /**
     * Search for course participants by their first name.
     * @param firstName first name of the person to be queried
     * @return a list of people with matching first names
     */
    public List<User> searchByFirstName(String firstName) {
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
}
