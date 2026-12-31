package org.review.kata;

import java.util.*;

public class MergeKSortedLists27 {
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));
        for (ListNode node : lists)
            if (node != null) pq.add(node);

        ListNode answer = new ListNode();
        ListNode head = answer;
        while (!pq.isEmpty()) {
            ListNode tmp = pq.poll();
            if (tmp != null) {
                answer.next = tmp;
                answer = answer.next;
                if (tmp.next != null) pq.add(tmp.next);
            }
        }

        return head.next;
    }
}
