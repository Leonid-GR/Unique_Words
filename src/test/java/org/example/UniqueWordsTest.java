package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UniqueWordsTest {

    @Test
    void testAddWord() {
        UniqueWords words = new UniqueWords();

        words.addWord("Java");

        assertTrue(words.contains("Java"));
    }
    @Test
    void testContains() {
        UniqueWords words = new UniqueWords();

        words.addWord("Python");

        assertTrue(words.contains("Python"));
        assertFalse(words.contains("Java"));
    }
    @Test
    void testRemoveWord() {
        UniqueWords words = new UniqueWords();

        words.addWord("C++");
        words.removeWord("C++");

        assertFalse(words.contains("C++"));
    }
    @Test
    void testCount() {
        UniqueWords words = new UniqueWords();

        words.addWord("Java");
        words.addWord("Python");
        words.addWord("Java"); // дубликат

        assertEquals(2, words.count());
    }
    @Test
    void testPrintAll() {
        UniqueWords words = new UniqueWords();

        words.addWord("Java");
        words.addWord("Python");

        assertDoesNotThrow(() -> words.printAll());
    }
    @Test
    void testRemoveNonExistingWord() {
        UniqueWords words = new UniqueWords();

        words.addWord("Java");
        words.removeWord("Python");

        assertEquals(1, words.count());
    }
    @Test
    void testAddDuplicateWord() {
        UniqueWords words = new UniqueWords();

        words.addWord("Java");
        words.addWord("Java");

        assertEquals(1, words.count());
    }
    @Test
    void testEmptySet() {
        UniqueWords words = new UniqueWords();

        assertEquals(0, words.count());
        assertFalse(words.contains("Java"));
    }
}
