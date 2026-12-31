package org.review.kata;

public class SingleNumber76 {
    public int singleNumber(int[] numbers) {
        int answer = 0;

        for (int i : numbers) {
            answer ^= i;
        }

        return answer;
    }
}
