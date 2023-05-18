package au.edu.anu.g2.myeducationalapp.tree;

/**
 * @author Cormac
 * @feature Basic feature 4 (search) and red-black tree
 */
public abstract class TreeNode<T extends Comparable<T>> implements Node<T> {
    private T value;
    private TreeNode<T> leftNode;
    private TreeNode<T> rightNode;

    // Instantiate a leaf tree node
    public TreeNode(T value) {
        this.value = value;
    }

    // Instantiate a tree node with children
    public TreeNode(T value, TreeNode<T> leftNode, TreeNode<T> rightNode) {
        this.value = value;
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }

    public T getValue() {
        return value;
    }
    public void setValue(T v) {
        value = v;
    }
    public TreeNode<T> getLeftChild() {
        return this.leftNode;
    }
    public TreeNode<T> getRightChild() {
        return this.rightNode;
    }
}
