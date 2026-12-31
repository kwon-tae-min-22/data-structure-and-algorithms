package org.review.kata;

import java.util.LinkedList;
import java.util.Queue;

// Implement Stack using Queue
public class MyStack23 {
    Queue<Integer> queue = new LinkedList<>();

    public MyStack23() {}

    // push method
    public void push(int x) {
    }

    public int pop() {
        return queue.remove();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
