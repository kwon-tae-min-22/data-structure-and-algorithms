package org.review.wrong_answer_archive;

import java.util.*;

/**
 * Budget 이란 문제를 보고 어떻게 풀어야 할지 직관적으로 바라본 시선의 차이가 생긴 문제이다.
 * 처음 이 문제를 봤을 때는 아마 정렬 이후 Brute Force 방법으로 예산을 더해나갈 생가이었던 것 같다.
 * '최대 몇개의 부서에게 물품을 구매해줄 수 있는가' 라는 물음을 어렵게 받아들였던 듯 하다.
 * 정렬을 응용한 아주 간단한 문제였지만, 처음 이 문제를 풀려고 했을 때는 어렵게 느꼈나 보다.
 * solution1 은 이전 풀이 과정을 담은 코드이고 solution2 는 현재 푼 방법이다.
 */
public class Budget {
    public int solution1(int[] d, int budget) {
        int answer = 0;
        Arrays.sort(d);

        for (int i = 0; i < d.length; i++) {
            for (int j = i + 1; j < d.length - 1; j++) {
                System.out.println(d[j]);
            }
        }

        return answer;
    }

    public int solution2(int[] d, int budget) {
        Arrays.sort(d);
        int depart = 0;

        for (int cost : d) {
            if (budget < cost) {
                break;
            }
            budget -= cost;
            depart++;
        }

        return depart;
    }

}
