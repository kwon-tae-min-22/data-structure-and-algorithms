package org.review.core;

public class QuickSort2 {
    public void swap(int[] a, int idx1, int idx2) {
        int tmp = a[idx1];
        a[idx1] = a[idx2];
        a[idx2] = tmp;
    }

    public int[] quickSort(int[] a, int left, int right) {
        IntStack lstack = new IntStack(right - left + 1);
        IntStack rstack = new IntStack(right - left + 1);

        lstack.push(left);
        rstack.push(right);

        while (!lstack.isEmpty()) {
            // cursor 지정
            int pl = left = lstack.pop();
            int pr = right = rstack.pop();
            int x = a[(left + right) / 2];

            // 정렬 진행함
            do {
                // 피봇의 왼쪽 그룹에서 피봇값보다 큰 인덱스를 찾음
                while (a[pl] < x) pl++;
                // 피봇의 오른쪽 그룹에서 피봇값보다 작은 인덱스를 찾음
                while (a[pr] > x) pr--;
                if (pl <= pr) swap(a, pl++, pr--);
            } while (pl <= pr);

            if (left < pr) {
                lstack.push(pr);
                rstack.push(right);
            }

            if (right > pl) {
                lstack.push(left);
                rstack.push(pl);
            }
        }

        return a;
    }
}