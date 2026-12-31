package org.review.kata;

public class ReverseInteger7 {
    public int reverse(int x) {
        boolean isNegative = x < 0;
        if (isNegative) x = -x;

        int r;
        int s = 0;

        while (x > 0) {
            r = x % 10;
            x = x / 10;
            if (Integer.MAX_VALUE / 10 < s || (Integer.MAX_VALUE / 10 == s && r > 7)) return 0;
            s = (s * 10) + r;
        }

        return isNegative ? -s : s;
    }
}
