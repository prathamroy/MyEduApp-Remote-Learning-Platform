package au.edu.anu.g2.myeducationalapp.search;

import au.edu.anu.g2.myeducationalapp.tree.RedBlackTree;
import au.edu.anu.g2.myeducationalapp.tree.RedBlackTreeNode;
import au.edu.anu.g2.myeducationalapp.iterator.RedBlackTreeIterator;

/**
 * @author Cormac
 * @feature Basic feature 4 (search) and red-black tree
 */
public abstract class TreeSearchEngine implements SearchEngine {
    // Red-black tree containing the data
    final RedBlackTree<String> tree;

    TreeSearchEngine() {
        tree = new RedBlackTree<>();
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
     * @param name target object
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
