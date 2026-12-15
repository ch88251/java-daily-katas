package com.katas.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionKatas {

    Map<String, Integer> countWords(List<String> words) {
        // Implement the logic without using streams.
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            if (wordCount.containsKey(word)) {
                wordCount.put(word, wordCount.get(word) + 1);
            } else {
                wordCount.put(word, 1);
            }
        }
        return wordCount;
    }


    public static void main(String[] args) {
        List<String> wordList = List.of("java", "python", "java", "cpp", "java");
        CollectionKatas kata = new CollectionKatas();
        Map<String, Integer> wordMap = kata.countWords(wordList);
        System.out.println(wordMap);
    }
}
