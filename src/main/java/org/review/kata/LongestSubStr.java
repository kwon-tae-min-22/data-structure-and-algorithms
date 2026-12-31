package org.review.kata;

import java.util.*;

public class LongestSubStr {
    public int solution(String s) {
        Map<Character, Integer> used = new HashMap<>();
        int maxLength = 0;
        int left = 0;

        for (int i = 0; i < s.length(); i++) {
            if (used.containsKey(s.charAt(i))) {
                left = used.get(s.charAt(i)) + 1;
            } else {
                maxLength = Math.max(maxLength, i - left + 1);
            }
            used.put(s.charAt(i), i);
        }

        return maxLength;
    }
}
