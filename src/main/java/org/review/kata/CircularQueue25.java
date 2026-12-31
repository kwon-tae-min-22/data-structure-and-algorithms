package org.review.kata;

public class CircularQueue25 {
    int[] q;
    int front = 0, rear = -1, len = 0;

    public CircularQueue25(int capacity) {
        this.q = new int[capacity];
    }

    public boolean enQueue(int value) {
        if (!this.isFull()) {
            // TODO: implement enQueue
            return true;
        } else {
            return false;
        }
    }

    public boolean deQueue() {
        if (!this.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    public int Front() {
        return (this.isEmpty()) ? -1 : this.q[this.front];
    }

    public int Rear() {
        return (this.isEmpty()) ? -1 : this.q[this.rear];
    }

    public boolean isEmpty() {
        return this.len == 0;
    }

    public boolean isFull() {
        return this.q.length == this.len;
    }

}
