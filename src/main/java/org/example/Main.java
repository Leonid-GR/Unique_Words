package org.example;

public class Main {

    public static void main(String[] args) {

        UniqueWords uniqueWords = new UniqueWords();

        uniqueWords.addWord("Java");
        uniqueWords.addWord("Python");
        uniqueWords.addWord("Java");
        uniqueWords.addWord("C++");

        System.out.println("Есть Java: " + uniqueWords.contains("Java"));
        System.out.println("Есть PHP: " + uniqueWords.contains("PHP"));

        System.out.println("Количество слов: " + uniqueWords.count());

        uniqueWords.removeWord("Python");

        System.out.println("После удаления:");
        uniqueWords.printAll();
    }
}
