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

}
