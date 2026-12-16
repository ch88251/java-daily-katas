package com.katas.collections;

import java.util.Optional;
import java.util.Deque;
import java.util.ArrayDeque;

/**
 * Use Deque and ArrayDeque to implement a simple history navigation.
 */
public class NavigationHistory {

    private final Deque<String> history = new ArrayDeque<>();

    public void visit(String page) {
        history.push(page);
    }

    public Optional<String> back() {
        if (history.isEmpty()) {
            return Optional.empty();
        }
        history.pop();
        return current();
    }

    public Optional<String> current() {
        return Optional.ofNullable(history.peek());
    }
}
