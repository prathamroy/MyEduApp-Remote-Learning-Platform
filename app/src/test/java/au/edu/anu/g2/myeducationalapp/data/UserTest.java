package au.edu.anu.g2.myeducationalapp.data;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

public class UserTest {
    private static final String email1 = "frank.mao@anu.edu.au";
    private static final String firstName1 = "Frank";
    private static final String lastName1 = "Mao";
    private static final String phoneNumber1 = "0412345678";

    private static final String email2 = "alvin.tang@anu.edu.au";
    private static final String firstName2 = "Alvin";
    private static final String lastName2 = "Tang";
    private static final String phoneNumber2 = "0423456789";

    private static User user1;
    private static User user2;

    @Before
    public void setup() {
        user1 = new User(firstName1, lastName1, email1, phoneNumber1);
        user2 = new User(firstName2, lastName2, email2, phoneNumber2);
    }

    @Test
    public void testGetFirstName() {
        assertEquals(firstName1, user1.getFirstName());
    }

    @Test
    public void testGetLastName() {
        assertEquals(lastName1, user1.getLastName());
    }

    @Test
    public void testGetName() {
        assertEquals("Frank Mao", user1.getName());
    }

    @Test
    public void testGetFullName() {
        assertEquals("MaoFrank", user1.getFullName());
    }

    @Test
    public void testGetEmail() {
        assertEquals(email1, user1.getEmail());
    }

    @Test
    public void testPhoneNumber() {
        assertEquals(phoneNumber1, user1.getTel());
    }

    @Test
    public void testCompareTo() {
        assertTrue(user1.compareTo(user2) < 0);
        assertTrue(user2.compareTo(user1) > 0);
        assertEquals(0, user1.compareTo(user1));
    }

    @Test
    public void testEquals() {
        User user3 = new User(firstName2, lastName2, email2, phoneNumber2);
        assertEquals(user2, user3);
        assertNotEquals(user1, user2);
    }

    @Test
    public void testHashCode() {
        User user3 = new User(firstName2, lastName2, email2, phoneNumber2);
        assertEquals(user2.hashCode(), email2.hashCode());
        assertEquals(user2.hashCode(), user3.hashCode());
    }
}
