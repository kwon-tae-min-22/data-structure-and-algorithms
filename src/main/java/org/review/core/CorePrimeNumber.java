package org.review.core;

public class CorePrimeNumber {
    public static void main(String[] args) {
        int counter = 0; // 나눗셈의 횟수
        int ptr = 0; // 찾은 소수의 개수
        int[] primeNumbers = new int[500]; // 소수를 저장하는 배열

        primeNumbers[ptr++] = 2; // 2는 소수, 소수 시작 숫자

        for (int n = 3; n <= 1000; n += 2) {
            int i;
            for (i = 1; i < ptr; i++) { // 이미 찾은 소수로 나누어 봄
                counter++;
                if (n % primeNumbers[i] == 0) break; // 나누어 떨어지면 소수가 아님
            }
            if (ptr == i) primeNumbers[ptr++] = n; // 소수 추가
        }

        for (int i = 0; i < ptr; i++) System.out.println(primeNumbers[i]);
        System.out.println("나눗셈을 수행한 횟수: " + counter);
    }
}
