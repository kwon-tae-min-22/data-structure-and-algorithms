package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.study.parksangkhil.MyStack;

import static org.junit.jupiter.api.Assertions.*;

class MyStack23Test {
    private MyStack23 stack;

    @BeforeEach
    void setUp() {
        stack = new MyStack23();
    }

    @Test
    void push() {
        stack.push(1);
        stack.push(2);
        stack.push(3);

        assertFalse(stack.empty());
        assertEquals(3, stack.top()); // The last pushed element should be on top
    }

    @Test
    void pop() {
        stack.push(1);
        stack.push(2);
        stack.push(3);

        assertEquals(3, stack.pop()); // The last pushed element should be popped first
        assertEquals(2, stack.pop());
        assertEquals(1, stack.pop());
        assertTrue(stack.empty());
    }

    @Test
    void top() {
        stack.push(1);
        stack.push(2);
        stack.push(3);

        assertEquals(3, stack.top()); // The last pushed element should be on top
        stack.pop(); // Remove the top element
        assertEquals(2, stack.top()); // Now the next element should be on top
    }

    @Test
    void empty() {
        assertTrue(stack.empty());
        stack.push(1);
        assertFalse(stack.empty());
        stack.pop();
        assertTrue(stack.empty());
    }
}