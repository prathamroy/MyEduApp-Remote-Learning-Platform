package au.edu.anu.g2.myeducationalapp.search;

import au.edu.anu.g2.myeducationalapp.iterator.RedBlackTreeIterator;
import au.edu.anu.g2.myeducationalapp.tree.RedBlackTreeNode;

public class UserSearchEngine extends TreeSearchEngine {
    private static UserSearchEngine instance;

    private UserSearchEngine() {
        super();
    }

    /**
     * @return singleton instance of the search engine
     */
    public static UserSearchEngine getInstance() {
        if (instance == null) {
            instance = new UserSearchEngine();
        }
        return instance;
    }
}
