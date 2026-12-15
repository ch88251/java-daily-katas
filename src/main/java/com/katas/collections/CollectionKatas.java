package com.katas.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionKatas {

    Map<String, Integer> countWords(List<String> words) {
        // Implement the logic using Map.merge
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.merge(word, 1, Integer::sum);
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
