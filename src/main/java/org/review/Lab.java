package org.review;

import java.util.*;

public class Lab {

    private static class Coordination {
        int x;
        int y;

        private Coordination (int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        int temp = 0;
        Coordination c = new Coordination(2, 4);
        System.out.println(c.x);
        System.out.println(c.y);
        System.out.println(temp);
        System.out.println("--------");

        swap(c, temp);
        System.out.println(c.x);
        System.out.println(c.y);
        System.out.println(temp);
    }

    private static void swap(Coordination coordination, int temp) {
        temp = coordination.x;
        coordination.x = coordination.y;
        coordination.y = temp;
    }
}
