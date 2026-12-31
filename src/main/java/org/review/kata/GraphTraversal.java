package org.review.kata;

import java.util.*;

public class GraphTraversal {

    public static void main(String[] args) {
        int n = 5;

        // 간선 추가
        addEdge(0, 1);
        addEdge(0, 2);
        addEdge(1, 3);
        addEdge(1, 4);
        addEdge(2, 4);

        dfs();
    }

    static void addEdge(int i, int j) {
    }

    static void dfs() {}
}
