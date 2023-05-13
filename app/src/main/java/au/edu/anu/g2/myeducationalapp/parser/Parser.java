package au.edu.anu.g2.myeducationalapp.parser;

import android.net.ParseException;
import android.widget.MultiAutoCompleteTextView.Tokenizer;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Parser {
    private final Tokenizer tokenizer;

    public Parser(Tokenizer tokenizer) {
        this.tokenizer = tokenizer;
    }

    public static class SearchQuery {
        private String searchTerm;
        private String searchValue;

        public SearchQuery(int searchTerm, String searchValue) {
            this.searchTerm = String.valueOf(searchTerm);
            this.searchValue = searchValue;
        }

        public String getSearchTerm() {
            return searchTerm;
        }

        public String getSearchValue() {
            return searchValue;
        }
    }

    public static class SearchTerm {
        public static final int FIRST_NAME = 0;
        public static final int LAST_NAME = 1;
        public static final int COURSE_ENROLLED = 2;
    }

    private static final String SEARCH_QUERY_REGEX = "(first_name|last_name|course_enrolled)='([a-zA-Z0-9 ]+)'";
    private static final Pattern SEARCH_QUERY_PATTERN = Pattern.compile(SEARCH_QUERY_REGEX);

    public static boolean queryIsValid(String queryString) {
        Matcher matcher = SEARCH_QUERY_PATTERN.matcher(queryString);
        return matcher.matches();
    }

    public static SearchQuery parseSearchQuery(String queryString) throws ParseException {
        Matcher matcher = SEARCH_QUERY_PATTERN.matcher(queryString);
        if (!matcher.matches()) {
            throw new ParseException("Invalid search query: " + queryString);
        }

        int searchTerm;
        switch (matcher.group(1)) {
            case "first_name":
                searchTerm = SearchTerm.FIRST_NAME;
                break;
            case "last_name":
                searchTerm = SearchTerm.LAST_NAME;
                break;
            case "course_enrolled":
                searchTerm = SearchTerm.COURSE_ENROLLED;
                break;
            default:
                throw new ParseException("Invalid search term: " + matcher.group(1));
        }

        String searchValue = matcher.group(2);

        return new SearchQuery(searchTerm, searchValue);
    }
}
