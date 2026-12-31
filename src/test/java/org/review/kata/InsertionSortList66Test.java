package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InsertionSortList66Test {
    private InsertionSortList66 isl;

    @BeforeEach
    void setUp() {
        isl = new InsertionSortList66();
    }

    @Test
    void insertionSort() {
        ListNode n5 = new ListNode(5);
        ListNode n4 = new ListNode(3, n5);
        ListNode n3 = new ListNode(1, n4);
        ListNode n2 = new ListNode(2, n3);
        ListNode n1 = new ListNode(4, n2);
        ListNode head = new ListNode(6, n1);

        ListNode result = isl.insertionSort(head);

        assertEquals(1, result.val);
        assertEquals(2, result.next.val);
        assertEquals(3, result.next.next.val);
        assertEquals(4, result.next.next.next.val);
        assertEquals(5, result.next.next.next.next.val);
        assertEquals(6, result.next.next.next.next.next.val);
    }
}