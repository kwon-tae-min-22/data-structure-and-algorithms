package org.review.core;
class A {
    int x;
    A(int x) {
        this.x = x;
    }
}

class B {
    int x;
    B(int x) {
        this.x = x;
    }

    public String toString() {
        return "B[" + x + "]";
    }
}

public class OverideToString {
    public static void main(String[] args) {
        A a1 = new A(25);
        System.out.println("A[" + a1.x + "]");
        B b1 = new B(25);
        System.out.println(b1);
    }
}
