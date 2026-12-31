package org.review.kata;

import java.util.Stack;

public class MyQueue24 {
    Stack<Integer> queue = new Stack<>();
    Stack<Integer> tmp = new Stack<>();

    public MyQueue24() {}

    // push method
    public void push(int x) {
    }

    public int pop() {
        return queue.pop();
    }

    public int peek() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
