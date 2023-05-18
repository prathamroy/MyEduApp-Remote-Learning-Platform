package au.edu.anu.g2.myeducationalapp.tree;

import static au.edu.anu.g2.myeducationalapp.tree.RedBlackColour.*;

/**
 * @author Cormac
 * @feature Basic feature 4 (search), red-black tree and [Data-Deletion]
 */
public class RedBlackTree<T extends Comparable<T>> implements Tree<T> {
    private RedBlackTreeNode<T> root;

    /**
     * Print the entire tree in the terminal output, starting from the root.
     */
    public void print() {
        pprint(root, 0);
    }

    /**
     * Recursive function to print the tree.
     * @param tree subtree of the red-black tree
     * @param indent the level of indentation in the output
     */
    private void pprint(RedBlackTreeNode<T> tree, int indent) {
        if (tree == null) return;

        pprint(tree.getLeftChild(), indent + 1);

        System.out.print(" ".repeat(indent));
        System.out.println("("+tree.getValue() + ") "
                + ((tree.getColour() == RED) ? "R" : "B"));

        pprint(tree.getRightChild(), indent + 1);
    }

    /**
     * Insert an element to the red-black tree.
     * @param value new node
     */
    public void insert(T value) {
        RedBlackTreeNode<T> node = new RedBlackTreeNode<>(value, RED);
        root = insertRecursive(node, root, null);
        fixInsert(node);
    }

    /**
     * Update the colours of the nodes in the tree upon addition of elements.
     * @param node starting point of the update
     */
    private void fixInsert(RedBlackTreeNode<T> node) {
        while (node.getParent() != null && node.getParent().getColour() == RED) {
            if (node.getParent() == node.getParent().getParent().getLeftChild()) {
                // Category 1
                RedBlackTreeNode<T> uncle = node.getParent().getParent().getRightChild();

                // Case 1
                if (uncle != null && uncle.getColour() == RED) {
                    node.getParent().setColour(BLACK);
                    uncle.setColour(BLACK);
                    node.getParent().getParent().setColour(RED);
                    node = node.getParent().getParent();
                }

                else {
                    // Case 2
                    if (node == node.getParent().getRightChild()) {
                        node = node.getParent();
                        leftRotate(node);
                    }

                    // Case 3
                    node.getParent().setColour(BLACK);
                    node.getParent().getParent().setColour(RED);
                    rightRotate(node.getParent().getParent());
                }
            } else {
                // Category 2
                RedBlackTreeNode<T> uncle = node.getParent().getParent().getLeftChild();

                // Case 1
                if (uncle != null && uncle.getColour() == RED) {
                    node.getParent().setColour(BLACK);
                    uncle.setColour(BLACK);
                    node.getParent().getParent().setColour(RED);
                    node = node.getParent().getParent();
                }

                else {
                    // Case 2
                    if (node == node.getParent().getLeftChild()) {
                        node = node.getParent();
                        rightRotate(node);
                    }

                    // Case 3
                    node.getParent().setColour(BLACK);
                    node.getParent().getParent().setColour(RED);
                    leftRotate(node.getParent().getParent());
                }
            }
        }
        root.setColour(BLACK);
    }

    /**
     * Update the colours of the nodes in the tree upon addition of elements.
     * @param node starting point of the update
     */
    private void fixDelete(RedBlackTreeNode<T> node) {
        while (node != null && root != node && node.getColour() == BLACK) {
            if (node == node.getParent().getLeftChild()) {
                // Category 1
                RedBlackTreeNode<T> right = node.getParent().getRightChild();

                // Case 1
                if (right.getColour() == RED) {
                    right.setColour(BLACK);
                    node.getParent().setColour(RED);
                    leftRotate(node.getParent());
                    right = node.getParent().getRightChild();
                }

                if (right.getLeftChild().getColour() == BLACK
                        && right.getRightChild().getColour() == BLACK) {
                    // Case 2
                    right.setColour(RED);
                    node = node.getParent();
                }
                else {
                    // Case 3
                    if (right.getRightChild().getColour() == BLACK) {
                        right.getLeftChild().setColour(BLACK);
                        right.setColour(RED);
                        rightRotate(right);
                        right = node.getParent().getRightChild();
                    }

                    // Case 4
                    right.setColour(node.getParent().getColour());
                    node.getParent().setColour(BLACK);
                    right.getRightChild().setColour(BLACK);
                    leftRotate(node.getParent());
                    node = root;
                }
            } else {
                // Category 2
                RedBlackTreeNode<T> left = node.getParent().getLeftChild();

                // Case 1
                if (left.getColour() == RED) {
                    left.setColour(BLACK);
                    node.getParent().setColour(RED);
                    rightRotate(node.getParent());
                    left = node.getParent().getLeftChild();
                }

                if (left.getLeftChild().getColour() == BLACK
                        && left.getRightChild().getColour() == BLACK) {
                    // Case 2
                    left.setColour(RED);
                    node = node.getParent();
                }
                else {
                    // Case 3
                    if (left.getLeftChild().getColour() == BLACK) {
                        left.getRightChild().setColour(BLACK);
                        left.setColour(RED);
                        leftRotate(left);
                        left = node.getParent().getRightChild();
                    }

                    // Case 4
                    left.setColour(node.getParent().getColour());
                    node.getParent().setColour(BLACK);
                    left.getLeftChild().setColour(BLACK);
                    rightRotate(node.getParent());
                    node = root;
                }
            }
        }
        root.setColour(BLACK);
    }

    /**
     * Helper recursive method for inserting nodes into the red-black tree.
     * @param node the new node to be inserted
     * @param current the current root node of the recursive subtree
     * @param parent parent node of current
     * @return the existing node which becomes the parent of the new node
     */
    private RedBlackTreeNode<T> insertRecursive(RedBlackTreeNode<T> node,
                                                RedBlackTreeNode<T> current,
                                                RedBlackTreeNode<T> parent) {
        if (current == null) {
            node.setParent(parent);
            return node;
        }
        if (node.getValue().compareTo(current.getValue()) == 0) {
            return current;
        } else if (node.getValue().compareTo(current.getValue()) < 0) {
            current.setLeftChild(insertRecursive(node, current.getLeftChild(), current));
        }
        else {
            current.setRightChild(insertRecursive(node, current.getRightChild(), current));
        }

        current.updateValues();

        return current;
    }

    /**
     * Red-black tree node deletion.
     * @param z a node equivalent to the one that should be deleted
     * @return the actual node in the tree that is removed
     */
    public RedBlackTreeNode<T> delete(RedBlackTreeNode<T> z) {
        RedBlackTreeNode<T> y;
        RedBlackTreeNode<T> x;
        if (z.getLeftChild() == null || z.getRightChild() == null) {
            y = z;
        } else {
            y = z.getNextNode();
        }

        if (y.getLeftChild() != null) {
            x = y.getLeftChild();
        } else {
            x = y.getRightChild();
        }

        if (x != null) {
            x.setParent(y.getParent());
        }

        if (y.getParent() == null) {
            root = x;
        } else if (y == y.getParent().getLeftChild()) {
            y.getParent().setLeftChild(x);
        } else {
            y.getParent().setRightChild(x);
        }
        if (y != z) {
            z.setValue(y.getValue());
        }

        if (root == null) return null;

        if (y.getColour() == BLACK) {
            fixDelete(x);
        }
        return y;
    }
    
    public RedBlackTreeNode<T> find(T value) {
        if (this.root == null) return null;
        return this.root.findLowerBound(value);
    }

    /**
     * Search for a certain value in the tree. If the element is found, return the node.
     * @param value the desired value
     * @return the red-black tree node corresponding to the desired value
     */
    public RedBlackTreeNode<T> findExact(T value) {
        if (this.root == null) return null;
        RedBlackTreeNode<T> val = this.root.findLowerBound(value);
        if (val.getValue() == value) return val;
        return null;
    }

    /**
     * Perform left rotation.
     * @param tree the new tree after rotation
     */
    private void leftRotate(RedBlackTreeNode<T> tree) {
        RedBlackTreeNode<T> y =  tree.getRightChild();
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

    /**
     * Perform right rotation.
     * @param tree the new tree after rotation
     */
    private void rightRotate(RedBlackTreeNode<T> tree) {
        RedBlackTreeNode<T> y = tree.getLeftChild();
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

    /**
     * Check properties of the tree.
     * @return true if all properties are held
     */
    public boolean checkProperties() {
        if (root == null) return true;
        if (root.getColour().equals(RedBlackColour.RED)) return false;
        if (root.getMinBlackPath() != root.getMaxBlackPath()) return false;
        if (root.hasDoubleRed()) return false;
        return true;
    }
}
