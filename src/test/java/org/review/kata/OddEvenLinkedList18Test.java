package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OddEvenLinkedList18Test {
    private OddEvenLinkedList18 oddEvenLinkedList18;

    @BeforeEach
    void setUp() {
        oddEvenLinkedList18 = new OddEvenLinkedList18();
    }

    @Test
    void oddEvenList() {
        ListNode tail = new ListNode(7);
        ListNode ln6 = new ListNode(6, tail);
        ListNode ln5 = new ListNode(5, ln6);
        ListNode ln4 = new ListNode(4, ln5);
        ListNode ln3 = new ListNode(3, ln4);
        ListNode ln2 = new ListNode(2, ln3);
        ListNode head = new ListNode(1, ln2);

        ListNode result = oddEvenLinkedList18.oddEvenList(head);

        // 초기값: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7
        // 기대값: 1 -> 3 -> 5 -> 7 -> 2 -> 4 -> 6
        assertEquals(1, result.val);
        assertEquals(3, result.next.val);
        assertEquals(5, result.next.next.val);
        assertEquals(7, result.next.next.next.val);
        assertEquals(2, result.next.next.next.next.val);
        assertEquals(4, result.next.next.next.next.next.val);
        assertEquals(6, result.next.next.next.next.next.next.val);
    }
}