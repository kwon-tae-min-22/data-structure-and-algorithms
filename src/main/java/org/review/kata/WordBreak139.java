package org.review.kata;

import java.util.*;

public class WordBreak139 {
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        Set<String> dict = new HashSet<>(wordDict);
        // dp[i] = whether s[0..i-1] can be segmented
        boolean[] dp = new boolean[n + 1];
        dp[0] = true;

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (!dp[j]) continue;
                String piece = s.substring(j, i);
                if (dict.contains(piece)) {
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}
