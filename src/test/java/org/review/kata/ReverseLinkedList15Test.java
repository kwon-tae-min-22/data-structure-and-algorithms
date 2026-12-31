package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReverseLinkedList15Test {
    private ReverseLinkedList15 reverseLinkedList;

    @BeforeEach
    void setUp() {
        reverseLinkedList = new ReverseLinkedList15();
    }

    @Test
    void reverseList() {
        ListNode ln6 = new ListNode(6);
        ListNode ln5 = new ListNode(5, ln6);
        ListNode ln4 = new ListNode(4, ln5);
        ListNode ln3 = new ListNode(3, ln4);
        ListNode ln2 = new ListNode(2, ln3);
        ListNode head = new ListNode(1, ln2);

        ListNode result = reverseLinkedList.reverseList(head);

        assertEquals(6, result.val);
        assertEquals(5, result.next.val);
        assertEquals(4, result.next.next.val);
        assertEquals(3, result.next.next.next.val);
        assertEquals(2, result.next.next.next.next.val);
        assertEquals(1, result.next.next.next.next.next.val);
    }
}