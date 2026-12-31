package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Trie62Test {
    private Trie62 trie62;

    @BeforeEach
    void setUp() {
        trie62 = new Trie62();
    }

    @Test
    void insert() {
        trie62.insert("apple");
        assertTrue(trie62.search("apple"));   // returns true
        assertFalse(trie62.search("app"));    // returns false
    }

    @Test
    void startWiths() {
        trie62.insert("apple");
        assertTrue(trie62.startsWith("app"));  // returns true
        assertFalse(trie62.startsWith("apl")); // returns false
    }

    @Test
    void search() {
        trie62.insert("banana");
        trie62.insert("band");
        trie62.insert("bandana");

        assertTrue(trie62.search("banana"));
        assertTrue(trie62.search("band"));
        assertFalse(trie62.search("ban"));
    }
}
