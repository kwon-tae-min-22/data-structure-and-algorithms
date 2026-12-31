package org.review.kata;

import java.util.Arrays;

public class ClimbingStairs70 {
    // top-down
    static int[] memo = new int[46];
    public int climbStairsT(int n) {
        if (n <= 2) return n;
        if (memo[n] != 0) return memo[n];
        memo[n] = climbStairsT(n - 1) + climbStairsT(n - 2);
        return memo[n];
    }

    // bottom-up
    int[] dp = new int[46];
    public int climbStairsB(int n) {
        dp[0] = 1; dp[1] = 1;
        for (int i = 2; i <= n; i++)
            dp[i] = dp[i - 1] + dp[i - 2];
        return dp[n];
    }
}
