package com.katas.collections;

import java.util.List;
import java.util.Set;
import java.util.HashSet;

public class FindDuplicateEntries {

    Set<Integer> findDuplicates(List<Integer> numbers) {
        Set<Integer> duplicates = new HashSet<>();
        Set<Integer> seen = new HashSet<>();
        for (Integer number : numbers) {
            if (!seen.add(number)) {
                duplicates.add(number);
            }
        }
        return duplicates;
    }
}
