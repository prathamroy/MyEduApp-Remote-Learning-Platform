package au.edu.anu.g2.myeducationalapp.search;

/**
 * @author Cormac
 * @feature Basic feature 4 (search)
 */
public class CourseSearchEngine extends TreeSearchEngine {
    private static CourseSearchEngine instance;

    private CourseSearchEngine() {
        super();
    }

    /**
     * @return singleton instance of the search engine
     */
    public static CourseSearchEngine getInstance() {
        if (instance == null) {
            instance = new CourseSearchEngine();
        }
        return instance;
    }

    /**
     * Reset the search engine.
     */
    public void reset() {
        instance = new CourseSearchEngine();
    }
}
