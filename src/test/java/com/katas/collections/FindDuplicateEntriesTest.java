package com.katas.collections;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FindDuplicateEntriesTest {

    @Test
    void testFindDuplicates() {
        FindDuplicateEntries finder = new FindDuplicateEntries();
        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 1);
        Set<Integer> expected = Set.of(1, 2);
        assertEquals(expected, finder.findDuplicates(numbers));
    }
}
