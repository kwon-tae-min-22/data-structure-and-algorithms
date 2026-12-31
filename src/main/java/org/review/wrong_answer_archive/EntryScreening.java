package org.review.wrong_answer_archive;

import java.util.*;

public class EntryScreening {
    public int solution(int n, int[] times) {
        PriorityQueue<Map.Entry<Integer, Integer>> pq = new PriorityQueue<>(
                Map.Entry.comparingByValue()
        );
        Arrays.sort(times);
        int count = 0;
        int timer1 = 0;
        int timer2 = 0;

        while (n != 0) {

            if (!pq.isEmpty()) {
                Map.Entry<Integer, Integer> entry1 = pq.poll();
                Map.Entry<Integer, Integer> entry2 = pq.poll();
                if (entry1.getValue() == 0) {
                    Map.Entry<Integer, Integer> tempEntry1 = new AbstractMap.SimpleEntry<>(entry1.getKey(), entry1.getKey());
                    pq.add(tempEntry1);
                    count = Math.max(count, timer1 + entry1.getKey());
                    timer1 += entry1.getKey();
                    n--;
                } else if (entry1.getValue() > 0) {
                    Map.Entry<Integer, Integer> tempEntry1 = new AbstractMap.SimpleEntry<>(entry1.getKey(), entry1.getValue() - 1);
                    pq.add(tempEntry1);
                }

                if (entry2.getValue() == 0) {
                    Map.Entry<Integer, Integer> tempEntry2 = new AbstractMap.SimpleEntry<>(entry2.getKey(), entry2.getKey());
                    pq.add(tempEntry2);
                    count = Math.max(count, timer2 + entry2.getKey());
                    timer2 += entry2.getKey();
                    n--;
                } else if (entry2.getValue() > 0) {
                    Map.Entry<Integer, Integer> tempEntry2 = new AbstractMap.SimpleEntry<>(entry2.getKey(), entry2.getValue() - 1);
                    pq.add(tempEntry2);
                }

            } else {
                pq.add(new AbstractMap.SimpleEntry<>(times[0], times[0]));
                pq.add(new AbstractMap.SimpleEntry<>(times[1], times[1]));
                count = Math.max(times[0], times[1]);
                timer1 = times[0];
                timer2 = times[1];
                n -= 2;
            }
        }

        return count;
    }
}