package au.edu.anu.g2.myeducationalapp.SearchEngine;

import au.edu.anu.g2.myeducationalapp.Iterator.RedBlackTreeIterator;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class SearchEngineTests {
    @Test
    public void testTreeSearch() {
        TreeSearchEngine engine = TreeSearchEngine.getInstance();

        engine.insert("Albert");
        engine.insert("Calvin");
        engine.insert("Cormac");
        engine.insert("Courtney");
        engine.insert("Daphne");

        // Find all names starting with C
        RedBlackTreeIterator<String> it = engine.search("C");
        assertEquals(it.next(), "Calvin");
        assertTrue(it.hasNext());
        assertEquals(it.next(), "Cormac");
        assertTrue(it.hasNext());
        assertTrue(it.hasNext());
        assertTrue(it.hasNext());
        assertEquals(it.next(), "Courtney");
        assertFalse(it.hasNext());
    }
}
