package com.katas.collections;

import org.junit.jupiter.api.Test;

public class NavigationHistoryTest {
    
    @Test
    public void testNavigationHistory() {
        NavigationHistory history = new NavigationHistory();
        history.visit("page1");
        history.visit("page2");
        assert(history.current().isPresent() && history.current().get().equals("page2"));
        history.back();
        assert(history.current().isPresent() && history.current().get().equals("page1"));
        history.back();
        assert(history.current().isEmpty());
    }
}
