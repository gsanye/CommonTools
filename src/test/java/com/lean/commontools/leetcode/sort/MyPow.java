package com.lean.commontools.leetcode.sort;

public class MyPow {
    public static void main(String[] args) {
        System.out.println(new MyPow().myPow(2, 10));
    }
    public double myPow(double x, int n) {
        if (n < 0) {
            return 1 / quickPow(x, -n);
        } else {
            return quickPow(x, n);
        }
    }

    private double quickPow(double x, int n) {
        //base case
        if (n == 0) {
            return 1;
        }
        // recursion relation
        double result = quickPow(x, n / 2);
        // combine result
        // n/2 *2
        result *= result;
        if (n % 2 != 0) {
            // n/2 * 2 +1
            result *= x;
        }
        return result;
    }
}
