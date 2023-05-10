package au.edu.anu.g2.myeducationalapp.BinaryTree;

import au.edu.anu.g2.myeducationalapp.Iterator.Iterator;
import au.edu.anu.g2.myeducationalapp.Iterator.RedBlackTreeIterator;

public class RedBlackTree<T extends Comparable<T>> {
    RedBlackTreeNode root;

    public void print() {
        pprint(root, 0);
    }

    private void pprint(RedBlackTreeNode<T> tree, int indent) {
        if (tree == null) return;

        pprint(tree.getLeftChild(), indent + 1);

        System.out.print(" ".repeat(indent));
        System.out.println("("+tree.getValue() + ") "
                + ((tree.getColour() == RedBlackColour.RED) ? "R" : "B"));

        pprint( tree.getRightChild(), indent + 1);
    }

    public void insert(T value) {
        RedBlackTreeNode<T> node = new RedBlackTreeNode(value, RedBlackColour.RED);
        root = insertRecursive(node, root, null);
        fix_insert(node);
    }

    private void fix_insert(RedBlackTreeNode node) {
        while (node.getParent() != null && node.getParent().getColour() == RedBlackColour.RED) {
            if (node.getParent() == node.getParent().getParent().getLeftChild()) {
                // Category 1
                RedBlackTreeNode uncle = node.getParent().getParent().getRightChild();

                // Case 1
                if (uncle != null && uncle.getColour() == RedBlackColour.RED) {
                    node.getParent().setColour(RedBlackColour.BLACK);
                    uncle.setColour(RedBlackColour.BLACK);
                    node.getParent().getParent().setColour(RedBlackColour.RED);
                    node = node.getParent().getParent();
                }

                else {
                    // Case 2
                    if (node == node.getParent().getRightChild()) {
                        node = node.getParent();
                        leftRotate(node);
                    }

                    // Case 3
                    node.getParent().setColour(RedBlackColour.BLACK);
                    node.getParent().getParent().setColour(RedBlackColour.RED);
                    rightRotate(node.getParent().getParent());
                }
            } else {
                // Category 2
                RedBlackTreeNode uncle = node.getParent().getParent().getLeftChild();

                // Case 1
                if (uncle != null && uncle.getColour() == RedBlackColour.RED) {
                    node.getParent().setColour(RedBlackColour.BLACK);
                    uncle.setColour(RedBlackColour.BLACK);
                    node.getParent().getParent().setColour(RedBlackColour.RED);
                    node = node.getParent().getParent();
                }

                else {
                    // Case 2
                    if (node == node.getParent().getLeftChild()) {
                        node = node.getParent();
                        rightRotate(node);
                    }

                    // Case 3
                    node.getParent().setColour(RedBlackColour.BLACK);
                    node.getParent().getParent().setColour(RedBlackColour.RED);
                    leftRotate(node.getParent().getParent());
                }
            }
        }
        root.setColour(RedBlackColour.BLACK);
    }

    private RedBlackTreeNode insertRecursive(RedBlackTreeNode node, RedBlackTreeNode current, RedBlackTreeNode parent) {
        if (current == null) {
            node.setParent(parent);
            return node;
        }
        if (node.getValue().compareTo(current.getValue()) <= 0)
            current.setLeftChild(insertRecursive(node, current.getLeftChild(), current));
        else
            current.setRightChild(insertRecursive(node, current.getRightChild(), current));

        current.updateValues();

        return current;
    }

    public RedBlackTreeIterator<T> getIterator(T begin, T end) {
        return null;
        /*
        RedBlackTreeNode beginNode = findNode(root, begin);
        RedBlackTreeNode endNode = findNode(root, end);
        return new RedBlackTreeIterator<T>(beginNode, endNode);
         */
    }


    public RedBlackTreeNode find(T value) {
        if (this.root == null) return null;
        return this.root.findLowerBound(value);
    }


    private void leftRotate(RedBlackTreeNode tree) {
        RedBlackTreeNode y =  tree.getRightChild();
        tree.setRightChild( y.getLeftChild());

        if (y.getLeftChild() != null)
            y.getLeftChild().setParent(tree);

        y.setParent(tree.getParent());

        if (tree.getParent() == null)
            root = y;

        else if (tree == tree.getParent().getLeftChild())
            tree.getParent().setLeftChild(y);
        else
            tree.getParent().setRightChild(y);

        y.setLeftChild(tree);
        tree.setParent(y);

        tree.updateValues();
        y.updateValues();
    }

    private void rightRotate(RedBlackTreeNode tree) {
        RedBlackTreeNode y = tree.getLeftChild();
        tree.setLeftChild(y.getRightChild());

        if (y.getRightChild() != null)
            y.getRightChild().setParent(tree);

        y.setParent(tree.getParent());

        if (tree.getParent() == null)
            root = y;

        else if (tree == tree.getParent().getRightChild())
            tree.getParent().setRightChild(y);
        else
            tree.getParent().setLeftChild(y);

        y.setRightChild(tree);
        tree.setParent(y);

        tree.updateValues();
        y.updateValues();
    }
}