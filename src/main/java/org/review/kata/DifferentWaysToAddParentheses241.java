package org.review.kata;

import java.util.*;

public class DifferentWaysToAddParentheses241 {
    Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expr) {
        List<Integer> result = new ArrayList<>();
        if (memo.containsKey(expr)) return memo.get(expr);

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == '+' || c == '-' || c =='*') {
                List<Integer> left = diffWaysToCompute(expr.substring(0, i));
                List<Integer> right = diffWaysToCompute(expr.substring(i + 1));

                for (int l : left) {
                    for (int r : right) {
                        if (c == '+') {
                            result.add(l + r);
                        } else if (c == '-') {
                            result.add(l - r);
                        } else {
                            result.add(l * r);
                        }
                    }
                }
            }
        }

        if (result.isEmpty()) result.add(Integer.parseInt(expr));
        memo.put(expr, result);
        return memo.get(expr);
    }
}
