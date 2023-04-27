package au.edu.anu.g2.myeducationalapp.Iterator;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTreeNode;

public class RedBlackTreeIterator<T> implements Iterator<T>{
    private RedBlackTreeNode node;
    private RedBlackTreeNode end;

    RedBlackTreeIterator(RedBlackTreeNode start, RedBlackTreeNode end) {
        this.node = start;
        this.end = end;
    }

    public boolean hasNext() {
        return node.hasNextNode() && (node != null && node.getNextNode() != end);
    }

    public T next() {
        T val = (T) node.getValue();
        node = node.getNextNode();
        return val;
    }
}
