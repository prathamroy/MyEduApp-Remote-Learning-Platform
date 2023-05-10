package au.edu.anu.g2.myeducationalapp.BinaryTree;

public abstract class TreeNode<T extends Comparable<T>> {
    private T value;
    private TreeNode<T> leftNode;
    private TreeNode<T> rightNode;

    public TreeNode(T value) {
        this.value = value;
    }

    public TreeNode(T value, TreeNode leftNode, TreeNode rightNode) {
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