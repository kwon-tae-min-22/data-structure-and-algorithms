package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PalindromeLinkedListTest {
    private PalindromeLinkedList13 palindromeLinkedList;

    @BeforeEach
    void setUp() {
        palindromeLinkedList = new PalindromeLinkedList13();
    }

    @Test
    void isPalindrome() {
        ListNode node7 = new ListNode(1);
        ListNode node6 = new ListNode(2, node7);
        ListNode node5 = new ListNode(3, node6);
        ListNode node4 = new ListNode(4, node5);
        ListNode node3 = new ListNode(3, node4);
        ListNode node2 = new ListNode(2, node3);
        ListNode head = new ListNode(1, node2);

        boolean result = palindromeLinkedList.isPalindrome(head);

        assertTrue(result);
    }
}