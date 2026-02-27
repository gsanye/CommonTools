package com.lean.commontools.leetcode;

public class HuiWenString {
    public static void main(String[] args) {

        System.out.println(isPalindrome("0P"));
    }
    public static boolean isPalindrome(String s) {

        String str = s.toLowerCase();
        char[] charArray = str.toCharArray();
        int index = 0;
        int bund = 0;
        while (index < charArray.length) {
            if ((charArray[index] >= 'a' && charArray[index] <= 'z')
            || (charArray[index] >= '0' && charArray[index] <= '9')) {
                charArray[bund] = charArray[index];
                bund++;
            }
            index++;
        }
        int left = 0;
        int right = bund-1;
        while (left < right) {
            if (charArray[left] != charArray[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

}
