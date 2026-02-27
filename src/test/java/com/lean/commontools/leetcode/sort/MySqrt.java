package com.lean.commontools.leetcode.sort;

public class MySqrt {
    public static void main(String[] args) {
        int i = new MySqrt().mySqrt(2147395599);
    }

    public int mySqrt(int x) {
        if (x <= 1) {
            return x;
        }
        // 声明 l、r
        int left = 0, right = x;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if ((long)mid * mid<=x) {
                left = mid;
            } else {
                right = mid;
            }
        }
        return left;
    }

}
