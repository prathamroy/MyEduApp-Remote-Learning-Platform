package au.edu.anu.g2.myeducationalapp.BinaryTree;

public interface Node<T extends Comparable<T>> {
    T getValue();
    Node<T> getLeftChild();
    Node<T> getRightChild();
}
