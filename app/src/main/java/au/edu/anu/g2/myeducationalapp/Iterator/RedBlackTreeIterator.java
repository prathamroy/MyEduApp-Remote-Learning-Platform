package au.edu.anu.g2.myeducationalapp.Iterator;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTreeNode;

public class RedBlackTreeIterator<T> implements Iterator<T>{
    private RedBlackTreeNode node;
    private RedBlackTreeNode end;
    boolean checkedForNext = false; // Required to make it O(1)
    private RedBlackTreeNode succ;

    public RedBlackTreeIterator(RedBlackTreeNode start, RedBlackTreeNode end) {
        System.out.print("START: ");
        System.out.println(start.getValue());
        System.out.print("END: ");
        System.out.println(end.getValue());
        this.node = start;
        this.end = end;
    }

    public boolean hasNext() {
        if (node == null || node == end) return false;

        if (!checkedForNext) {
            succ = node.getNextNode();
            checkedForNext = true;
        }
        return (succ != null);
    }

    public T next() {
        assert (node != null);

        hasNext();
        checkedForNext = false;

        T val = (T) node.getValue();
        node = succ;
        return val;
    }
}
