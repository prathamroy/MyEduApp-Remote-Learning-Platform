package au.edu.anu.g2.myeducationalapp.tree;

/**
 * @author Cormac
 * @feature Basic feature 4 (search) and red-black tree
 */
public class RedBlackTreeNode<T extends Comparable<T>> extends TreeNode<T> {
    private RedBlackColour colour;
    private RedBlackTreeNode<T> parent;
    private RedBlackTreeNode<T> leftChild;
    private RedBlackTreeNode<T> rightChild;

    // Instantiate a leaf red-black tree node
    public RedBlackTreeNode(T val, RedBlackColour colour,
                            RedBlackTreeNode<T> parent,
                            RedBlackTreeNode<T> leftChild, RedBlackTreeNode<T> rightChild) {
        super(val, leftChild, rightChild);
        this.colour = colour;
        this.parent = parent;
    }

    // Instantiate a tree red-black node with children
    public RedBlackTreeNode(T val, RedBlackColour colour) {
        super(val);
        this.colour = colour;
        this.parent = null;
    }

    void updateValues() {
        // In case we store something more complicated
    }

    public RedBlackColour getColour() {
        return this.colour;
    }

    public void setColour(RedBlackColour colour) {
        this.colour = colour;
    }

    public void setRightChild(RedBlackTreeNode<T> rightChild) {
        this.rightChild = rightChild;
    }

    public void setLeftChild(RedBlackTreeNode<T> leftChild) {
        this.leftChild = leftChild;
    }

    public boolean hasNextNode() {
        return !(rightChild == null && parent == null);
    }

    /**
     * @return the minimum value in the tree
     */
    public RedBlackTreeNode<T> getMinimum() {
        if (leftChild == null) return this;
        return leftChild.getMinimum();
    }

    /**
     * @return the small value of a node with greater value than the current one
     */
    public RedBlackTreeNode<T> getNextNode() {
        if (rightChild != null) return rightChild.getMinimum();
        RedBlackTreeNode<T> cur = this;
        while ((cur.parent != null) && (cur.parent.leftChild != cur)) {
            cur = cur.parent;
        }
        if (cur.parent == null) return null;
        return cur.parent;
    }

    public RedBlackTreeNode<T> getParent() {
        return this.parent;
    }

    public void setParent(RedBlackTreeNode<T> parent) {
        this.parent = parent;
    }

    public RedBlackTreeNode<T> getLeftChild() {
        return this.leftChild;
    }
    public RedBlackTreeNode<T> getRightChild() {
        return this.rightChild;
    }

    /**
     * Finds the lower bound of the specified element in the Red-Black Tree.
     * The lower bound is defined as the first element in the tree that is greater than or equal
     * to the specified search element.
     * This method performs a binary search through the Red-Black Tree to locate the lower bound.
     * @param search the element to find the lower bound for
     * @return the node representing the lower bound element, or null if no lower bound is found
     */
    public RedBlackTreeNode<T> findLowerBound(T search) {
        // Like std::lower_bound, find first element >= search
        if (getValue().compareTo(search) < 0) {
            return (rightChild == null) ? null : rightChild.findLowerBound(search);
        } else {
            RedBlackTreeNode<T> other = (leftChild == null) ? null : leftChild.findLowerBound(search);
            return (other == null) ? this : other;
        }
    }

    public int getMinBlackPath() {
        int path = 0;

        if (rightChild != null)
            path = rightChild.getMinBlackPath();

        if (leftChild != null)
        {
            if (path == 0) path = leftChild.getMinBlackPath();
            else
                path = Math.min(path, leftChild.getMinBlackPath());
        }

        return path + ((colour.equals(RedBlackColour.BLACK)) ? 1 : 0);
    }
    public int getMaxBlackPath() {
        int path = 0;

        if (rightChild != null)
            path = rightChild.getMinBlackPath();

        if (leftChild != null)
        {
            if (path == 0) path = leftChild.getMaxBlackPath();
            else
                path = Math.min(path, leftChild.getMaxBlackPath());
        }

        return path + ((colour.equals(RedBlackColour.BLACK)) ? 1 : 0);
    }

    public boolean hasDoubleRed() {
        if (colour.equals(RedBlackColour.RED)) {
            if (leftChild != null && leftChild.getColour().equals(RedBlackColour.RED)) return true;
            if (rightChild != null && rightChild.getColour().equals(RedBlackColour.RED)) return true;
        }
        if (leftChild != null && leftChild.hasDoubleRed()) return true;
        if (rightChild != null && rightChild.hasDoubleRed()) return true;
        return false;
    }
}
