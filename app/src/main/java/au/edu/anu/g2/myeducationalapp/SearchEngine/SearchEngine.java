package au.edu.anu.g2.myeducationalapp.SearchEngine;

import au.edu.anu.g2.myeducationalapp.Iterator.Iterator;

public interface SearchEngine {
    public Iterator<String> search(String name);
}
