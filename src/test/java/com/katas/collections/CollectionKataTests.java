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

    @Test
    void shouldGroupEmployeesByDepartment() {
        CollectionKatas kata = new CollectionKatas();
        List<CollectionKatas.Employee> employees = List.of(
            new CollectionKatas.Employee("Alice", "Engineering"),
            new CollectionKatas.Employee("Bob", "Engineering"),
            new CollectionKatas.Employee("Charlie", "HR")
        );
        Map<String, List<CollectionKatas.Employee>> expected = Map.of(
            "Engineering", List.of(
                new CollectionKatas.Employee("Alice", "Engineering"),
                new CollectionKatas.Employee("Bob", "Engineering")
            ),
            "HR", List.of(
                new CollectionKatas.Employee("Charlie", "HR")
            )
        );
        Map<String, List<CollectionKatas.Employee>> actual = kata.groupEmployees(employees);
        assertEquals(expected, actual);
    }
}
