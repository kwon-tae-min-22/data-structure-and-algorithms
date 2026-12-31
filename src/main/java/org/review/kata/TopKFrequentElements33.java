package org.review.kata;

import java.util.*;

public class TopKFrequentElements33 {
    public int[] topKFrequent(int[] nums, int k) {
        // What number, How many
        Map<Integer, Integer> map = new HashMap<>();
        for (int i : nums)
            map.put(i, map.getOrDefault(i, 0) + 1);

        int[] answer = new int[k];
        for (int i = 0; i < k; i++) {
            answer[i] = Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getKey();
            map.remove(answer[i]);
        }
        return answer;
    }
}
