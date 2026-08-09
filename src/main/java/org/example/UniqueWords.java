package org.example;


import java.util.HashSet;
public class UniqueWords {
    private HashSet<String> words;

    public UniqueWords() {
        words = new HashSet<>();
    }
    public void addWord(String word) {
        words.add(word);
    }
    public boolean contains(String word) {
        return words.contains(word);
    }
}
