package au.edu.anu.g2.myeducationalapp.tree;

import org.junit.Test;

import static org.junit.Assert.*;

public class TreeTests {
    @Test
    public void testInsert() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        for (int i = 1; i <= 10; i++) {
            tree.insert(i);
        }
        tree.print();
    }
    @Test
    public void findLowerBound() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        for (int i = 1; i <= 10; i++) {
            tree.insert(2*i);
        }

        assertEquals((int) tree.find(1).getValue(), 2);
        assertEquals((int) tree.find(2).getValue(), 2);
        assertEquals((int) tree.find(9).getValue(), 10);
    }

    @Test
    public void testSucc() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        for (int i = 1; i <= 10; i++) {
            tree.insert(i);
        }
        tree.print();
        RedBlackTreeNode<Integer> node = tree.find(1);
        System.out.println(node.getValue());
        for (int i = 1; i <= 10; i++) {
            assertEquals((int) node.getValue(), i);
            node = node.getNextNode();
        }
        assertNull(node);
    }

    @Test
    public void testDelete() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        for (int i = 1; i <= 10; i++) {
            tree.insert(i);
        }
        for (int i = 1; i <= 10; i++) {
            tree.delete(tree.find(i));
        }
    }

    @Test
    public void testSpeed() {
        long startTime = System.currentTimeMillis();
        RedBlackTree<String> tree = new RedBlackTree<>();
        for (int i = 1; i <= 3000; i++) {
            tree.insert("COMP1100");
        }
        long endTime = System.currentTimeMillis();
        long executionTime = endTime - startTime;
        System.out.println("Execution time: " + executionTime + " milliseconds");
    }
}
