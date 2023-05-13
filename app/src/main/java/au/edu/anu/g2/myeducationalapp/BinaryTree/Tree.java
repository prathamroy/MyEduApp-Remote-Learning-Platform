package au.edu.anu.g2.myeducationalapp.BinaryTree;

public interface Tree<T extends Comparable<T>> {
    void insert(T value);
    TreeNode<T> find(T value);
}
