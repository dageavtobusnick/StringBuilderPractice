package com.example;

import java.util.ArrayDeque;
import java.util.Deque;

public class SnapshotHolder {
    private final Deque<Snapshot> stack = new ArrayDeque<>();

    void push(Snapshot s) {
        stack.push(s);
    }

    Snapshot pop() {
        return stack.poll();
    }

    boolean isEmpty() {
        return stack.isEmpty();
    }
}
