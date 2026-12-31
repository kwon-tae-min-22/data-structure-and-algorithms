package org.review.wrong_answer_archive;

import java.util.*;

public class LargestNumber {
    public String largestNumber(int[] nums) {
        List<Integer> list = new ArrayList<>(Arrays.stream(nums).boxed().toList());
        sort(list);
        // Todo: Convert List to String

        return "";
    }

    public void sort(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            Integer largestNum = 0;
            String x = list.get(i).toString();
            int flag = 0;

            // evaluate
            for (int j = i + 1; j < list.size(); j++) {
                String y = list.get(j).toString();

                int lenMax = Math.max(x.length(), y.length());
                int lenMin = Math.min(x.length(), y.length());

                if (lenMax != lenMin && x.charAt(0) == y.charAt(0)) {
                    if (x.charAt(0) < y.charAt(1)) {
                        largestNum = Integer.parseInt(y);
                        flag = j;
                    } else {
                        largestNum = Integer.parseInt(x);
                        flag = j;
                    }
                } else {
                    for (int z = 0; z < x.length(); z++) {
                        if (x.charAt(z) < y.charAt(z)) {
                            largestNum = Integer.parseInt(y);
                            flag = j;
                            break;
                        } else if (x.charAt(z) > y.charAt(z)) {
                            largestNum = Integer.parseInt(x);
                            flag = j;
                            break;
                        }
                    }
                }
            }

            System.out.println("i: " + i);
            System.out.println("flag: " + flag);
            System.out.println();
            // swap
            list.set(flag, list.get(i));
            list.set(i, largestNum);

        }

        System.out.println(list);

    }
}
