package com.lean.commontools.leetcode.sort;

public class RemoveElement {
    public int removeElement(int[] nums, int val) {
        return doublePointer(nums, 0, nums.length - 1, val);
    }

    private int doublePointer(int[] nums, int val, int left, int right) {
        while (left < right) {
            if (nums[left] == val) {
                swap(nums, left, right);
                right--;
            } else {
                left++;
            }
        }
        return left;
    }

    private void swap(int[] nums, int i, int j) {
        if (i == j) {
            return;
        }
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
