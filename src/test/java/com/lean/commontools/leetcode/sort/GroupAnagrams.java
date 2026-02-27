package com.lean.commontools.leetcode.sort;

import java.util.*;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            String sortKey = count(str);
            map.computeIfAbsent(sortKey, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(map.values());
    }

    private String count(String str) {
        int len = str.length();
        byte[] counts = new byte[26];
        for (int i = 0; i < len; i++) {
            counts[str.charAt(i) - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            while (counts[i] > 0) {
                sb.append((char) (i + 'a'));
                counts[i]--;
            }
        }
        return sb.toString();
    }

    private String sort(String str) {
        char[] charArray = str.toCharArray();
        Arrays.sort(charArray);
        return String.valueOf(charArray);
    }
}
