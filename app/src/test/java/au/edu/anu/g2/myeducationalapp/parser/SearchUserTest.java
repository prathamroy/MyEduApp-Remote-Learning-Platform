package au.edu.anu.g2.myeducationalapp.parser;

import org.junit.Before;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;

import au.edu.anu.g2.myeducationalapp.data.User;

public class SearchUserTest {
    private SearchUser searchUser;

    @Before
    public void setUp() {
        searchUser = SearchUser.getInstance();
        List<User> users = new ArrayList<>();
        users.add(new User("Pratham", "Roy", "pratham.roy@anu.edu.au", "0412345678"));
        users.add(new User("Cormac", "Kikkert", "cormac.kikkert@anu.edu.au", "0423456789"));
        users.add(new User("Divyam", "Pahuja", "divyam.pahuja@anu.edu.au", "0434567890"));
        users.add(new User("Frank", "Mao", "frank.mao@anu.edu.au", "0434678901"));
        users.add(new User("Alvin", "Tang", "alvin.tang@anu.edu.au", "0423456788"));
        users.add(new User("David", "Robertson", "david.robertson@gmail.com", "0467945321"));
        searchUser.setData(users);
    }

    @Test
    public void testGetUsers() {
        int numUsers = searchUser.getUsers();
        assertEquals(6, numUsers);
    }

    @Test
    public void testSearchByFirstName() {
        List<User> results = searchUser.searchByFirstName("");
        assertEquals(6, results.size());
        assertEquals("Pratham", results.get(0).getFirstName());
        assertEquals("Cormac", results.get(1).getFirstName());
        assertEquals("David", results.get(5).getFirstName());
    }

    @Test
    public void testSearchByLastName() {
        List<User> results = searchUser.searchByLastName("Mao");
        assertEquals(1, results.size());
        assertEquals("Frank", results.get(0).getFirstName());
    }

    @Test
    public void testSearchByEmailAddress() {
        List<User> results = searchUser.searchByEmailAddress("d");
        assertEquals(2, results.size());
        assertEquals("Divyam", results.get(0).getFirstName());
        assertEquals("David", results.get(1).getFirstName());
    }

    @Test
    public void testSearchByPhoneNumber() {
        List<User> results = searchUser.searchByPhoneNumber("043");
        assertEquals(2, results.size());
        assertEquals("Divyam", results.get(0).getFirstName());
        assertEquals("Frank", results.get(1).getFirstName());
    }
}
