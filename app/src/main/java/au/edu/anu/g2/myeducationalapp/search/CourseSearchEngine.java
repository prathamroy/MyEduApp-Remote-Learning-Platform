package au.edu.anu.g2.myeducationalapp.search;

import au.edu.anu.g2.myeducationalapp.iterator.RedBlackTreeIterator;
import au.edu.anu.g2.myeducationalapp.tree.RedBlackTreeNode;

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

    public void reset() {
        instance = new CourseSearchEngine();
    }
}
