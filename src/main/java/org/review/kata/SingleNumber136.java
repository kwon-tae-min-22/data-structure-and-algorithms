package org.review.kata;

public class SingleNumber136 {
    public int singleNumber(int[] n) {
        int answer = 0;
        for (int i : n) answer ^= i;
        return answer;
    }
}
