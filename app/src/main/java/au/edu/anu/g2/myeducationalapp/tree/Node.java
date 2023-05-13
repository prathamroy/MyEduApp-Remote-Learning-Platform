package au.edu.anu.g2.myeducationalapp.tree;

public interface Node<T extends Comparable<T>> {
    T getValue();
    Node<T> getLeftChild();
    Node<T> getRightChild();
}
