package org.review.kata;

import java.util.*;

public class ShortestPath {
    record Position(int y, int x, int distance) {}
    Queue<Position> pq = new PriorityQueue<>(Comparator.comparingInt(p -> p.distance));

    public void findPath(int y, int x, int distance, int[][] map) {
        if (y >= 0 &&
                y < map.length &&
                x >= 0 &&
                x < map.length &&
                map[y][x] != 0) {
            map[y][x] = 0;
            pq.add(new Position(y, x, distance + 1));
        }
    }

    public int solution(int[][] map) {
        pq.add(new Position(0, 0, 1));
        Map<Integer, Position> dist = new LinkedHashMap<>();

        while (!pq.isEmpty()) {
            Position cur = pq.poll();

            if (!dist.containsKey((cur.y * 1000) + cur.x)) {
                dist.put((cur.y * 1000) + cur.x, cur);

                findPath(cur.y, cur.x + 1, cur.distance, map); // 동
                findPath(cur.y, cur.x - 1, cur.distance, map); // 서
                findPath(cur.y + 1, cur.x, cur.distance, map); // 남
                findPath(cur.y - 1, cur.x, cur.distance, map); // 북
            }
        }

        if (dist.containsKey(((map.length - 1) * 1000) + map[0].length - 1)) {
            return dist.get(((map.length - 1) * 1000) + (map[0].length - 1)).distance;
        }

        return -1;
    }
}
