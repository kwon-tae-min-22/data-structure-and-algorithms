package org.review.kata;

import java.util.*;

public class LetterCombinations36 {
    static Map<Character, List<Character>> keyboard = new HashMap<>();
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        keyboard.put('2', new ArrayList<>(Arrays.asList('a', 'b', 'c')));
        keyboard.put('3', new ArrayList<>(Arrays.asList('d', 'e', 'f')));
        keyboard.put('4', new ArrayList<>(Arrays.asList('g', 'h', 'i')));
        keyboard.put('5', new ArrayList<>(Arrays.asList('j', 'k', 'l')));
        keyboard.put('6', new ArrayList<>(Arrays.asList('m', 'n', 'o')));
        keyboard.put('7', new ArrayList<>(Arrays.asList('p', 'q', 'r', 's')));
        keyboard.put('8', new ArrayList<>(Arrays.asList('t', 'u', 'v')));
        keyboard.put('9', new ArrayList<>(Arrays.asList('w', 'x', 'y', 'z')));

        dfs(digits, new StringBuilder(), result, 0);

        return result;
    }

    public void dfs(String digits, StringBuilder word, List<String> result, int idx) {
        if (word.length() == digits.length()) {
            result.add(word.toString());
            return;
        }

        for (char c : keyboard.get(digits.charAt(idx))) {
            dfs(digits, new StringBuilder(word).append(c), result, idx+1);
        }
    }
}