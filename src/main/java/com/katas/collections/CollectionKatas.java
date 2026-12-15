package com.katas.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashSet;

public class CollectionKatas {

    record Employee(String name, String department) {}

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

    Map<String, List<Employee>> groupEmployees(List<Employee> employees) {
        // Implement grouping employees by department using a HashMap and computeIfAbsent
        Map<String, List<Employee>> grouped = new HashMap<>();
        for (Employee employee : employees) {
            grouped.computeIfAbsent(employee.department(), k -> new ArrayList<>()).add(employee);
        }
        return grouped;
    }
}
