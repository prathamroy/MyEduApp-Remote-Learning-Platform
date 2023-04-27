package au.edu.anu.g2.myeducationalapp.SearchEngine;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTree;

public class TreeSearchEngine {
    private static TreeSearchEngine instance;
    private RedBlackTree tree;

    private TreeSearchEngine() {
        tree = new RedBlackTree();
    }

    public static TreeSearchEngine getInstance() {
        if (instance == null) {
            instance = new TreeSearchEngine();
        }
        return instance;
    }
}
