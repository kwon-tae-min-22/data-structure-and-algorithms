package org.study;

import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        execute(System.out::println); 
    }

    private static void execute(Consumer<String> action) {
        String message = "Hello";
        action.accept(message);
    }
}