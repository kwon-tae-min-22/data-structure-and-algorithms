package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwoNumbersTest {
    private TwoNumbers16 twoNums;

    @BeforeEach
    void setUp() {
        twoNums = new TwoNumbers16();
    }

    @Test
    void addTwoNumbers() {
        ListNode l1b = new ListNode(3);
        ListNode l1a = new ListNode(4, l1b);
        ListNode l1 = new ListNode(2, l1a);

        ListNode l2b = new ListNode(4);
        ListNode l2a = new ListNode(6, l2b);
        ListNode l2 = new ListNode(5, l2a);

        ListNode l3f = new ListNode(9);
        ListNode l3e = new ListNode(9, l3f);
        ListNode l3d = new ListNode(9, l3e);
        ListNode l3c = new ListNode(9, l3d);
        ListNode l3b = new ListNode(9, l3c);
        ListNode l3a = new ListNode(9, l3b);
        ListNode l3 = new ListNode(9, l3a);

        ListNode l4c = new ListNode(9);
        ListNode l4b = new ListNode(9, l4c);
        ListNode l4a = new ListNode(9, l4b);
        ListNode l4 = new ListNode(9, l4a);

        ListNode result1 = twoNums.addTwoNumbers(l1, l2);
        ListNode result2 = twoNums.addTwoNumbers(l3, l4);

        assertEquals(7, result1.val);
        assertEquals(0, result1.next.val);
        assertEquals(8, result1.next.next.val);

        assertEquals(8, result2.val);
        assertEquals(9, result2.next.val);
        assertEquals(9, result2.next.next.val);
        assertEquals(9, result2.next.next.next.val);
        assertEquals(0, result2.next.next.next.next.val);
        assertEquals(0, result2.next.next.next.next.next.val);
        assertEquals(0, result2.next.next.next.next.next.next.val);
        assertEquals(1, result2.next.next.next.next.next.next.next.val);
    }
}
