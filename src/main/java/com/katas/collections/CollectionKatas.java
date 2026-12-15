package com.katas.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashSet;

public class CollectionKatas {

    Map<String, Integer> countWords(List<String> words) {
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.merge(word, 1, Integer::sum);
        }

        return wordCount;
    }

    List<String> removeDuplicates(List<String> values) {
        // Implement using a LinkedHashSet to preserve order and remove duplicates
        return new ArrayList<>(new LinkedHashSet<>(values));
    }
}
