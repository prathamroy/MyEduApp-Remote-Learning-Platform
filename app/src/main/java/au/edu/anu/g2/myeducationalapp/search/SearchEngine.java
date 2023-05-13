package au.edu.anu.g2.myeducationalapp.search;

import au.edu.anu.g2.myeducationalapp.iterator.Iterator;

public interface SearchEngine {
    Iterator<String> search(String name);
}
