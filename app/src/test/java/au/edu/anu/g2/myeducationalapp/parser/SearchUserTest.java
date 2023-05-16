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
        users.add(new User("Pratham", "Roy", "0412345678", "pratham.roy@anu.edu.au"));
        users.add(new User("Cormac", "Kikkert", "0423456789", "cormac.kikkert@anu.edu.au"));
        users.add(new User("Divyam", "Pahuja", "0434567890", "divyam.pahuja@anu.edu.au"));
        users.add(new User("Frank", "Mao", "0434678901", "frank.mao@anu.edu.au"));
        users.add(new User("Alvin", "Tang", "0423456788", "alvin.tang@anu.edu.au"));
        users.add(new User("David", "Robertson", "0467945321", "david.robertson@gmail.com"));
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
}
