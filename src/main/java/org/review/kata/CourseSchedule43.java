package org.review.kata;

import java.util.*;

public class CourseSchedule43 {
    public boolean canFinish(int n, int[][] prerequisite) {
        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int[] p : prerequisite) {
            if (!map.containsKey(p[0])) map.put(p[0], new ArrayList<>());
            map.get(p[0]).add(p[1]);
        }


        return true;
    }

    public boolean dfs() {

        return false;
    }
}
