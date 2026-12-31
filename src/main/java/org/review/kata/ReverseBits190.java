package org.review.kata;

public class ReverseBits190 {
    public int reverseBits(int n) {
        String s = String.format("%32s", Integer.toBinaryString(n)).replace(' ', '0');
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length / 2; i++) {
            char tmp = chars[i];
            chars[i] = chars[chars.length - i - 1];
            chars[chars.length - i - 1] = tmp;
        }
        String answer = new String(chars);
        int val = Integer.parseInt(answer, 2);

        return val;
    }

    public int reverseBits2(int n) {
        int x = 0;
        for(int i = 0; i < 32; ++i) {
            x <<= 1;
            x += (n & 1);
            n >>= 1;
        }
        return x;
    }
}
