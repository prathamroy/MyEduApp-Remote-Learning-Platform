package au.edu.anu.g2.myeducationalapp;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTree;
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
}
