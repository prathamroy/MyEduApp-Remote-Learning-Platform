package au.edu.anu.g2.myeducationalapp.BinaryTree;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackColour;
import au.edu.anu.g2.myeducationalapp.BinaryTree.TreeNode;

public class RedBlackTreeNode<T extends Comparable<T>> extends TreeNode<T> {
    private T val;
    private RedBlackColour colour;
    private RedBlackTreeNode parent;
    private RedBlackTreeNode leftChild;
    private RedBlackTreeNode rightChild;

    public RedBlackTreeNode(T val, RedBlackColour color,
               RedBlackTreeNode parent, RedBlackTreeNode leftChild, RedBlackTreeNode rightChild) {
        super(val, leftChild, rightChild);
        this.colour = color;
        this.parent = parent;
    }
    public RedBlackTreeNode(T val, RedBlackColour color) {
        super(val);
        this.colour = color;
        this.parent = null;
    }

    void updateValues() {
        // Incase we store something more complicated
    }

    public RedBlackColour getColour() {
        return this.colour;
    }

    public void setColour(RedBlackColour colour) {
        this.colour = colour;
    }

    public void setRightChild(RedBlackTreeNode rightChild) {
        this.rightChild = rightChild;
    }

    public void setLeftChild(RedBlackTreeNode leftChild) {
        this.leftChild = leftChild;
    }

    public boolean hasNextNode() {
        return !(rightChild == null && parent == null);
    }

    public RedBlackTreeNode getNextNode() {
        if (rightChild != null) return rightChild;
        if (parent != null) return parent;
        throw new RuntimeException("No successor node");
    }

    public RedBlackTreeNode getParent() {
        return this.parent;
    }

    public void setParent(RedBlackTreeNode parent) {
        this.parent = parent;
    }

    public RedBlackTreeNode<T> getLeftChild() {
        return this.leftChild;
    }
    public RedBlackTreeNode<T> getRightChild() {
        return this.rightChild;
    }
}