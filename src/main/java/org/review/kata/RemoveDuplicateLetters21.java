package org.review.kata;

import java.util.*;

public class RemoveDuplicateLetters21 {
    public String removeDuplicateLetters(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        int[] table = new int[26];
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray())
            table[c - 97]++;

        for (char c : s.toCharArray()) {
            table[c - 97]--;
            if (stack.contains(c)) continue;
            while (!stack.isEmpty() && stack.peek() > c && table[stack.peek() -97] > 0) {
                stack.pop();
            }
            stack.push(c);
        }

        while (!stack.isEmpty()) {
            sb.append(stack.pollLast());
        }

        return sb.toString();
    }
}
