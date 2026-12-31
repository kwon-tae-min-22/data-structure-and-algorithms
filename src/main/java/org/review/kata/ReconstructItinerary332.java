package org.review.kata;

import java.util.*;

public class ReconstructItinerary332 {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        List<String> result = new ArrayList<>();

        for (List<String> ticket : tickets) {
            if (!graph.containsKey(ticket.get(0)))
                graph.put(ticket.get(0), new PriorityQueue<>());
            graph.get(ticket.get(0)).add(ticket.get(1));
        }

        dfs(result, graph, "JFK");

        return result;
    }

    public void dfs(List<String> result, Map<String, PriorityQueue<String>> graph, String from) {
        while (graph.containsKey(from) && !graph.get(from).isEmpty())
            dfs(result, graph, Objects.requireNonNull(graph.get(from).poll()));
        result.add(0, from);
    }
}
