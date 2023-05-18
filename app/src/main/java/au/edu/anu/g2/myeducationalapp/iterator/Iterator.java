package au.edu.anu.g2.myeducationalapp.iterator;

/* Iterator design pattern for the search engine */

/**
 * @author Cormac
 * @feature Basic feature 4 (search)
 */
public interface Iterator<T> {
    boolean hasNext();
    T next();
}
