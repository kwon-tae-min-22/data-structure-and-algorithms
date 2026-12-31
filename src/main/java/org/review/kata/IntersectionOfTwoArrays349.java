package org.review.kata;

import java.util.*;

public class IntersectionOfTwoArrays349 {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        boolean flag = nums1.length > nums2.length;

        if (flag) {
            Arrays.sort(nums1);
            helper(nums1, nums2, set);
        } else {
            Arrays.sort(nums2);
            helper(nums2, nums1, set);
        }

        return set.stream().mapToInt(Integer::intValue).toArray();
    }

    private void helper(int[] x, int[] y, Set<Integer> set) {
        for (int i : y) {
            if (Arrays.binarySearch(x, i) > -1) {
                set.add(i);
            }
        }
    }
}
