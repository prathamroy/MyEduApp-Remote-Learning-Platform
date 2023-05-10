package au.edu.anu.g2.myeducationalapp.SearchEngine;

import au.edu.anu.g2.myeducationalapp.BinaryTree.RedBlackTree;
import au.edu.anu.g2.myeducationalapp.Iterator.RedBlackTreeIterator;
import au.edu.anu.g2.myeducationalapp.SearchEngine.TreeSearchEngine;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class SearchEngineTests {
    @Test
    public void testTreeSearch() {
        TreeSearchEngine engine = TreeSearchEngine.getInstance();

        engine.insert("Albert");
        engine.insert("Calvin");
        engine.insert("Cormac");
        engine.insert("Courtney");
        engine.insert("Daphne");

        // Find all names starting with c
        RedBlackTreeIterator<String> it = engine.search("C");
        assertEquals(it.next(), "Calvin");
        assertEquals(it.hasNext(), true);
        assertEquals(it.next(), "Cormac");
        assertEquals(it.hasNext(), true);
        assertEquals(it.hasNext(), true);
        assertEquals(it.hasNext(), true);
        assertEquals(it.next(), "Courtney");
        assertEquals(it.hasNext(), false);

    }
}
