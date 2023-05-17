package au.edu.anu.g2.myeducationalapp.iterator;

import au.edu.anu.g2.myeducationalapp.tree.RedBlackTreeNode;

/**
 * @author Cormac
 * @feature Basic feature 4 (search) and red-black tree
 */
public class RedBlackTreeIterator<T extends Comparable<T>> implements Iterator<T> {
    private RedBlackTreeNode<T> node;
    private final RedBlackTreeNode<T> end;
    boolean checkedForNext = false; // Required to make it O(1)
    private RedBlackTreeNode<T> succ;

    public RedBlackTreeIterator(RedBlackTreeNode<T> start, RedBlackTreeNode<T> end) {
        this.node = start;
        this.end = end;
    }

    /**
     * @return whether a successor exists
     */
    @Override
    public boolean hasNext() {
        if (node == null || node == end) return false;
        if (!checkedForNext) {
            succ = node.getNextNode();
            checkedForNext = true;
        }
        if (end == null) return (node != null);
        return (succ != null);
    }

    /**
     * @return the current element
     */
    @Override
    public T next() {
        assert (node != null);
        hasNext();
        checkedForNext = false;
        T val = node.getValue();
        node = succ;
        return val;
    }
}
