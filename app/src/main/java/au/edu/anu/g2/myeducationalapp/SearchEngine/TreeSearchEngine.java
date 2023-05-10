package au.edu.anu.g2.myeducationalapp.SearchEngine;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTree;
import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTreeNode;
import au.edu.anu.g2.myeducationalapp.Iterator.RedBlackTreeIterator;

public class TreeSearchEngine {
    private static TreeSearchEngine instance;
    private RedBlackTree tree;

    private TreeSearchEngine() {
        tree = new RedBlackTree<String>();
    }

    public static TreeSearchEngine getInstance() {
        if (instance == null) {
            instance = new TreeSearchEngine();
        }
        return instance;
    }

    public void insert(String name) {
        tree.insert(name);
    }

    public RedBlackTreeIterator search(String name) {
        RedBlackTreeNode<String> lo = tree.find(name);
        RedBlackTreeNode<String> hi = tree.find(name + "z");
        return new RedBlackTreeIterator<String>(lo, hi);
    }
}
