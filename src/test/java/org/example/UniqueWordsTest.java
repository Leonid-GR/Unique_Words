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
}
