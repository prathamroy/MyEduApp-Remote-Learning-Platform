package au.edu.anu.g2.myeducationalapp.parser;

import android.net.ParseException;
import android.widget.MultiAutoCompleteTextView.Tokenizer;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author Pratham
 * @feature Basic feature 4 (tokeniser and parser), [Search-Invalid]
 */
public class Parser {
    private final Tokenizer tokenizer;

    public Parser(Tokenizer tokenizer) {
        this.tokenizer = tokenizer;
    }

    public static class SearchQuery {
        private final int searchTerm;
        private final String searchValue;

        public SearchQuery(int searchTerm, String searchValue) {
            this.searchTerm = searchTerm;
            this.searchValue = searchValue;
        }

        public int getSearchTerm() {
            return searchTerm;
        }

        public String getSearchValue() {
            return searchValue;
        }
    }

    public static class SearchTerm {
        public static final int FIRST_NAME = 0;
        public static final int LAST_NAME = 1;
        public static final int PHONE_NUMBER = 2;
        public static final int EMAIL_ADDRESS = 3;
    }

    private static final String SEARCH_QUERY_REGEX =
            "(first_name|last_name|phone_number|email_address)='([a-zA-Z0-9@.]+|\\d+)'";
    private static final Pattern SEARCH_QUERY_PATTERN = Pattern.compile(SEARCH_QUERY_REGEX);

    /**
     * Ensures that the query string is syntactically valid. This helps determine if the query
     * search should proceed.
     * @param queryString the query string
     * @return whether the query string is valid
     */
    public static boolean queryIsValid(String queryString) {
        Matcher matcher = SEARCH_QUERY_PATTERN.matcher(queryString);
        return matcher.matches();
    }

    /**
     * Parse the search query.
     * @param queryString the query string
     * @return the SearchQuery object created upon parsing
     * @throws ParseException query string is invalid
     */
    public static SearchQuery parseSearchQuery(String queryString) throws ParseException {
        Matcher matcher = SEARCH_QUERY_PATTERN.matcher(queryString);
        if (!matcher.matches()) {
            throw new ParseException("Invalid search query: " + queryString);
        }

        int searchTerm;
        switch (Objects.requireNonNull(matcher.group(1))) {
            case "first_name":
                searchTerm = SearchTerm.FIRST_NAME;
                break;
            case "last_name":
                searchTerm = SearchTerm.LAST_NAME;
                break;
            case "phone_number":
                searchTerm = SearchTerm.PHONE_NUMBER;
                break;
            case "email_address":
                searchTerm = SearchTerm.EMAIL_ADDRESS;
                break;
            default:
                throw new ParseException("Invalid search term: " + matcher.group(1));
        }

        String searchValue = matcher.group(2);

        return new SearchQuery(searchTerm, searchValue);
    }

    public Tokenizer getTokenizer() {
        return tokenizer;
    }
}
