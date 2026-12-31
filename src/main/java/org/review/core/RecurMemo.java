package org.review.core;

public class RecurMemo {
    static String[] memo;
    static int counter = 0;

    static void recur(int n) {
        counter++;
        if (memo[n + 1] != null) System.out.println(memo[n + 1]);
        else {
            if (n > 0) {
                recur(n - 1);
                System.out.println(n);
                recur(n - 2); // 여기서 recur(-1) 이 실행 되면 else 문 실행됐을 때 memo[0] 이 됨.
                memo[n + 1] = memo[n] + n + "\n" + memo[n - 1];
            } else {
                memo[n + 1] = "";
            }
        }
    }

    public static void main(String[] args) {
        memo = new String[6];
        recur(4);
        System.out.println(counter);
    }
}

/**
 * memo[n + 2] -> recur(n - 2) 가 실행됐을 때 recur(-1) 이 실행되는 경우가 있음.
 * 기본적으로 memo[n + 1] 을 봐야 매칭이 되고 memo[0]은 recur(-1)가 실행됐을 때 생김
 */