package au.edu.anu.g2.myeducationalapp.parser;

import android.net.ParseException;

import org.junit.Assert;
import org.junit.Test;

public class ParserTest {
    @Test
    public void validQueryFirstName() {
        String queryString = "first_name='Pratham'";
        boolean isValid = Parser.queryIsValid(queryString);
        Assert.assertTrue(isValid);
    }

    @Test
    public void validQueryLastName() throws ParseException {
        String queryString = "last_name='Doe'";
        Parser.SearchQuery searchQuery = Parser.parseSearchQuery(queryString);
        Assert.assertEquals(Parser.SearchTerm.LAST_NAME, searchQuery.getSearchTerm());
        Assert.assertEquals("Doe", searchQuery.getSearchValue());
    }

    @Test
    public void validQueryEmailAddress() {
        String queryString = "email_address='pratham.roy@anu.edu.au'";
        boolean isValid = Parser.queryIsValid(queryString);
        Assert.assertTrue(isValid);
    }

    @Test
    public void validQueryPhoneNumber() throws ParseException {
        String queryString = "phone_number='1234567890'";
        Parser.SearchQuery searchQuery = Parser.parseSearchQuery(queryString);
        Assert.assertEquals(Parser.SearchTerm.PHONE_NUMBER, searchQuery.getSearchTerm());
        Assert.assertEquals("1234567890", searchQuery.getSearchValue());
    }

    @Test
    public void invalidQuery() {
        String queryString = "hello";
        boolean isValid = Parser.queryIsValid(queryString);
        Assert.assertFalse(isValid);
    }

    @Test(expected = ParseException.class)
    public void invalidParse() throws ParseException {
        String queryString = "hello";
        Parser.parseSearchQuery(queryString);
    }
}
