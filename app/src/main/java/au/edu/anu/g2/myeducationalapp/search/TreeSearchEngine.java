package au.edu.anu.g2.myeducationalapp.search;

import au.edu.anu.g2.myeducationalapp.tree.RedBlackTree;
import au.edu.anu.g2.myeducationalapp.tree.RedBlackTreeNode;
import au.edu.anu.g2.myeducationalapp.iterator.RedBlackTreeIterator;

public class TreeSearchEngine implements SearchEngine {
    // Singleton instance of the search engine
    private static TreeSearchEngine instance;
    // Red-black tree containing the data
    private final RedBlackTree<String> tree;

    private TreeSearchEngine() {
        tree = new RedBlackTree<>();
    }

    /**
     * @return singleton instance of the search engine
     */
    public static TreeSearchEngine getInstance() {
        if (instance == null) {
            instance = new TreeSearchEngine();
        }
        return instance;
    }

    /**
     * Add an element to the red-black tree.
     * @param name a new String to be added to the tree
     */
    public void insert(String name) {
        tree.insert(name);
    }

    /**
     * Remove an element from the tree.
     * @param obj String to be removed
     */
    public void delete(String obj) {
        tree.delete(tree.findExact(obj));
    }

    /**
     * Prepare a red-black tree iterator to search for an element in the red-black tree.
     * @param name target String
     * @return the red-black tree iterator
     */
    @Override
    public RedBlackTreeIterator<String> search(String name) {
        name = name.toUpperCase();
        RedBlackTreeNode<String> lo = tree.find(name);
        RedBlackTreeNode<String> hi = tree.find(name + "z");
        return new RedBlackTreeIterator<>(lo, hi);
    }
}
