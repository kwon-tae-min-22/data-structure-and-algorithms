package org.review.core;

import java.util.Arrays;

public class DoubleValues {
    public static void main(String[] args) {
        DoubleValues dv = new DoubleValues();
        int[] x = {1, 2, 3, 4, 5};
        int[] result = dv.solution(x);
        System.out.println(Arrays.toString(result));
    }

    public int[] solution(int[] numbers) {
        int[] answer = new int[numbers.length];
        int index = 0;
        for(int number : numbers){
            answer[index++] = number * 2;
        }
        return answer;
    }
}
