package org.study;

import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        execute(value -> System.out.println(value));
    }

    private static void execute(Consumer<String> action) {
        String message = "Hello";
        action.accept(message);
    }
}