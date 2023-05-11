package au.edu.anu.g2.myeducationalapp.SearchEngine;

import android.util.Log;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTree;
import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTreeNode;
import au.edu.anu.g2.myeducationalapp.Iterator.RedBlackTreeIterator;

public class TreeSearchEngine {
    private RedBlackTree<String> tree;

    public TreeSearchEngine() {
        tree = new RedBlackTree<String>();
    }


    public void insert(String obj) {
        tree.insert(obj);
    }

    public void delete(String obj) {
        tree.delete(tree.findExact(obj));
    }

    public RedBlackTreeIterator search(String name) {
        RedBlackTreeNode<String> lo = tree.find(name);
        RedBlackTreeNode<String> hi = tree.find(name + "z");
        return new RedBlackTreeIterator<String>(lo, hi);
    }
}
