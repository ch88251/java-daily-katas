package com.katas.collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

public class CollectionKataTests {

    @Test
    void shouldCountWords() {
        CollectionKatas kata = new CollectionKatas();
        List<String> words = List.of("java", "python", "java", "cpp", "java");
        Map<String, Integer> expected = Map.of(
            "java", 3,
            "python", 1,
            "cpp", 1
        );
        Map<String, Integer> actual = kata.countWords(words);
        assertEquals(expected, actual);
    }

    @Test
    void shouldRemoveDuplicates() {
        CollectionKatas kata = new CollectionKatas();
        List<String> values = List.of("java", "python", "java", "cpp", "java");
        List<String> expected = List.of("java", "python", "cpp");
        List<String> actual = kata.removeDuplicates(values);
        assertEquals(expected, actual);
    }
}
