package org.review.kata;

import java.util.*;

public class Subsets40 {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(result, new ArrayList<>(), nums, 0);
        return result;
    }

    public void dfs(List<List<Integer>> result, List<Integer> path, int[] nums, int idx) {
        result.add(new ArrayList<>(path));

        for (int i = idx; i < nums.length; i++) {
            path.add(nums[i]);
            dfs(result, path, nums, i+1);
            path.remove(path.size() - 1);
        }
    }
}
