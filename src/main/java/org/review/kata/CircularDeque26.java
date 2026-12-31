package org.review.kata;

public class CircularDeque26 {

    static class DoublyLinkedList {
        DoublyLinkedList left;
        DoublyLinkedList right;
        int val;

        public DoublyLinkedList(int val) {
            this.val = val;
        }
    }

    int len;
    int capacity;
    DoublyLinkedList head;
    DoublyLinkedList tail;

    public CircularDeque26(int capacity) {
        head = new DoublyLinkedList(0);
        tail = new DoublyLinkedList(0);
        head.right = tail;
        tail.left = head;
        this.capacity = capacity;
        this.len = 0;
    }

    public boolean insertFront(int value) {
        if (isFull()) return false;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) return false;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) return false;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) return false;
        return true;
    }

    public int getFront() {
        return (isEmpty()) ? -1 : head.right.val;
    }

    public int getRear() {
        return (isEmpty()) ? -1 : tail.left.val;
    }

    public boolean isEmpty() {
        return len == 0;
    }

    public boolean isFull() {
        return len == capacity;
    }
}
