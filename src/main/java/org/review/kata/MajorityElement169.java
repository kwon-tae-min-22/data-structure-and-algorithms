package org.review.kata;

public class MajorityElement169 {
    public int helper(int l, int r, int[] nums) {
        if (l == r) return nums[l];
        int mid = (r + l) / 2;

        int a = helper(l, mid, nums);
        int b = helper(mid + 1, r, nums);

        int counter = 0;
        for (int i = l; i <= r; i++) {
            if (nums[i] == a) counter++;
        }

        return (r - l + 1) / 2 < counter ? a : b;
    }

    public int majorityElement(int[] nums) {
        return helper(0, nums.length - 1, nums);
    }
}
