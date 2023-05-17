package au.edu.anu.g2.myeducationalapp.tree;

/**
 * @author Cormac
 * @feature Basic feature 4 (search) and red-black tree
 */
public interface Tree<T extends Comparable<T>> {
    void insert(T value);
    TreeNode<T> find(T value);
}
