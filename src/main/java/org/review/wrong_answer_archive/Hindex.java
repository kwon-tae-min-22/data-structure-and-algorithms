package org.review.wrong_answer_archive;

import java.util.Arrays;

public class Hindex {
    public int solution(int[] citations) {
        Arrays.sort(citations);
        int len = citations.length;
        int max = 0;
        int idx = 0;

        for (int i = 0; i <= citations[len - 1]; i++) {
            if (i == citations[idx] || citations[idx] <= i) {
                if (citations[idx] <= len - idx)
                    max = citations[idx];
                idx++;
            } else if (i <= len - idx){
                max = i;
            }
        }
        return max;
    }
}
