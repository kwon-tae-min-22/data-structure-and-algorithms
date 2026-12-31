package org.review.kata;

import java.util.*;

public class BFS {
    private Map<Integer, List<Integer>> graph = new HashMap<>();
    private Set<Integer> visited = new HashSet<>();

    public void bfs(int startNode) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(startNode);
        visited.add(startNode);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            System.out.print(node + " ");

            for (int neighbor : graph.getOrDefault(node, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    queue.add(neighbor);
                    visited.add(neighbor);
                }
            }
        }
    }

    public static void main(String[] args) {
        BFS bfs = new BFS();
        bfs.graph.put(0, Arrays.asList(1, 2));
        bfs.graph.put(1, Arrays.asList(3, 4));
        bfs.graph.put(2, List.of(5));
        bfs.graph.put(3, List.of(6));
        bfs.graph.put(4, List.of(10));
        bfs.graph.put(6, List.of(10));

        System.out.println("BFS 시작:");
        bfs.bfs(0); // 노드 0에서 BFS 시작
    }
}