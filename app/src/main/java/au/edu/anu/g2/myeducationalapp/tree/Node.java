package au.edu.anu.g2.myeducationalapp.tree;

/**
 * @author Cormac
 * @feature Basic feature 4 (search) and red-black tree
 */
public interface Node<T extends Comparable<T>> {
    T getValue();
    Node<T> getLeftChild();
    Node<T> getRightChild();
}
