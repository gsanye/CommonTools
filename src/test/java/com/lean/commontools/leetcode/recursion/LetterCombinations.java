package com.lean.commontools.leetcode.recursion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class LetterCombinations {
    Map<Character, char[]> map = new HashMap<>() {
        {
            put('2', new char[]{'a', 'b', 'c'});
            put('3', new char[]{'d', 'e', 'f'});
            put('4', new char[]{'g', 'h', 'i'});
            put('5', new char[]{'j', 'k', 'l'});
            put('6', new char[]{'m', 'n', 'o'});
            put('7', new char[]{'p', 'q', 'r', 's'});
            put('8', new char[]{'t', 'u', 'v'});
            put('9', new char[]{'w', 'x', 'y', 'z'});
        }
    };

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }
        recursion(digits.toCharArray(), result, new StringBuilder(), 0, digits.length());
        return result;
    }

    private void recursion(char[] digits, List<String> result, StringBuilder sb, int current, int size) {
        // 终止条件
        if (current == size) {
            result.add(sb.toString());
            return;
        }
        // dived
        char digit = digits[current];
        char[] chars = map.get(digit);
        for (char aChar : chars) {
            //sub task
            sb.append(aChar);
            recursion(digits, result, sb, current + 1, size);
            // back track
            sb.deleteCharAt(sb.length() - 1);
        }
    }

}
