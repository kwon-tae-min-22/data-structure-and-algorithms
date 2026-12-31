package org.review.core;

import java.util.Scanner;

public class BinSearch {
    public static int binSearch(int[] x, int length, int key) {
        int pl = 0; // 첫 시작점
        int pr = length - 1; // 마지막 기준 점

        do {
            int pc = (pr + pl) / 2; // pc 는 검색 대상 지점
            if (x[pc] == key) {
                return pc;
            } else if (x[pc] < key) { // 검색 대상이 된 x[pc]와 key 가 다른경우는 다음 pc 지점을 지정
                pl = pc + 1;
            } else {
                pr = pc - 1;
            }
        } while (pl <= pr);

        return - 1;
    }

    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);
        System.out.println("요솟수: ");
        int num = stdIn.nextInt();
        int[] x = new int[num];

        System.out.println("오름차순으로 입력하세요.");

        System.out.println("x[0]: ");
        x[0] = stdIn.nextInt();

        for(int i = 1; i < num; i++) {
            do {
                System.out.println("요소 입력 x[" + i + "]: ");
                x[i] = stdIn.nextInt();
            } while (x[i] < x[i - 1]);
        }

        System.out.println("검색할 값: ");
        int ky = stdIn.nextInt();
        int idx = binSearch(x, num, ky);
        if (idx == -1) {
            System.out.println("그 값의 요소가 없습니다.");
        } else {
            System.out.println("요소의 값은 x[" + idx + "] 에 있습니다.");
        }
    }}
