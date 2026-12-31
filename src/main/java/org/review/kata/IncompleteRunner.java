package org.review.kata;

import java.util.*;

public class IncompleteRunner {
    public String solution(String[] a, String[] b) {
        Map<String, Integer> participant = new HashMap<>();
        for (String personA : a) {
            participant.put(personA, participant.getOrDefault(personA, 0) + 1);
        }

        for (String person : b) {
            participant.put(person, participant.get(person) - 1);
            if (participant.get(person) == 0) participant.remove(person);
        }

        return participant.entrySet().iterator().next().getKey();
    }
}
