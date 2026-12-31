package org.review.kata;

public class WayToSchool {
    static int count;
    public int solution(int m, int n, int[][] puddles) {
        count = 0;
        dp(1, 1, m, n, puddles);
        return count % 1000000007;
    }

    public void dp(int a, int b, int m, int n, int[][] puddles) {
        if (m == a && n == b) count++;
        if (m < a || n < b) return;
        for (int[] p : puddles) {
            if (a == p[0] && b == p[1]) return;
        }
        dp(a + 1, b, m, n, puddles);
        dp(a, b + 1, m, n, puddles);
    }

    private static final int MOD = 1_000_000_007;

    public int solution2(int m, int n, int[][] puddles) {
        // Build a quick lookup for puddles
        boolean[][] isPuddle = new boolean[m+1][n+1];
        for (int[] p : puddles) {
            isPuddle[p[0]][p[1]] = true;
        }

        // DP table
        int[][] dp = new int[m+1][n+1];
        dp[1][1] = 1;  // start

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (isPuddle[i][j] || (i == 1 && j == 1)) continue;
                dp[i][j] = ((i > 1 ? dp[i-1][j] : 0)
                        + (j > 1 ? dp[i][j-1] : 0))
                        % MOD;
            }
        }
        return dp[m][n];
    }
}
