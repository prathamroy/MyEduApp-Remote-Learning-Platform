package au.edu.anu.g2.myeducationalapp.BinaryTree;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTree;
import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTreeNode;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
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

        assertEquals(tree.find(1).getValue(), 2);
        assertEquals(tree.find(2).getValue(), 2);
        assertEquals(tree.find(9).getValue(), 10);
    }

    @Test
    public void testSucc() {
        RedBlackTree<Integer> tree = new RedBlackTree<>();
        for (int i = 1; i <= 10; i++) {
            tree.insert(i);
        }
        tree.print();
        RedBlackTreeNode node = tree.find(1);
        System.out.println(node.getValue());
        for (int i = 1; i <= 10; i++) {
            assertEquals(node.getValue(), i);
            node = node.getNextNode();
        }
        assertEquals(node, null);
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
}
