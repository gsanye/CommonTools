package com.lean.commontools.leetcode.sort;

import java.util.Random;

public class FindKthLargest {
    public static void main(String[] args) {
        new FindKthLargest().findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 3);
    }

    public int findKthLargest(int[] nums, int k) {
        return findKthLargestQuickSort(nums, k);
    }

    public int findKthLargestRadix(int[] nums, int k) {
        int max = nums[0];
        int length = nums.length;
        for (int i = 1; i < length; i++) {
            if (max < nums[i]) {
                max = nums[i];
            }
        }

        return -1;
    }

    public int findKthLargestQuickSort(int[] nums, int k) {
        int low = 0;
        int high = nums.length - 1;
        int target = nums.length - k;
        Random random = new Random();
        while (low <= high) {
            int pivot = partition(nums, low, high, random);
            if (pivot == target) {
                return nums[pivot];
            } else if (pivot < target) {
                low = pivot + 1;
            } else {
                high = pivot - 1;
            }
        }
        throw new IllegalArgumentException();
    }

    public int partition(int[] nums, int low, int high, Random random) {
        int pivot = low + random.nextInt(high - low + 1);
        int temp = nums[pivot];
        swap(nums, high, pivot);
        int j = low;
        for (int i = low; i < high; i++) {
            if (nums[i] < temp) {
                swap(nums, j, i);
                j++;
            }
        }
        swap(nums, high, j);
        return j;
    }

    public void swap(int[] nums, int i, int j) {
        if (i == j) {
            return;
        }
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
