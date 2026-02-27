package com.lean.commontools.leetcode.recursion;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<String>();
        StringBuilder sb = new StringBuilder();
        backtrack(result, sb, n, n);
        return result;
    }

    public static void backtrack(List<String> result, StringBuilder sb, int left, int right) {
        if (left == 0 && right == 0) {
            // solution
            result.add(sb.toString());
            return;
        }
        if (left > right) {
            // error
            return;
        }
        if (left > 0) {
            //place
            sb.append('(');
            // backtrack
            backtrack(result, sb, left - 1, right);
            // remove
            sb.deleteCharAt(sb.length() - 1);
        }
        if (right > 0) {
            sb.append(')');
            backtrack(result, sb, left, right - 1);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
