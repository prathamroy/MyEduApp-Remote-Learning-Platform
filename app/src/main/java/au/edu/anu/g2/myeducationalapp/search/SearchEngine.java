package au.edu.anu.g2.myeducationalapp.search;

import au.edu.anu.g2.myeducationalapp.iterator.Iterator;

/* Iterator design pattern for the search functionality */

public interface SearchEngine {
    Iterator<String> search(String name);
}
