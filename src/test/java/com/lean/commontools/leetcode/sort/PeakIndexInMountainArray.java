package com.lean.commontools.leetcode.sort;

public class PeakIndexInMountainArray {
    public static void main(String[] args) {
        new PeakIndexInMountainArray().peakIndexInMountainArray(new int[]{0, 1, 0});
    }

    public int peakIndexInMountainArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[mid + 1]) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;

    }
}
