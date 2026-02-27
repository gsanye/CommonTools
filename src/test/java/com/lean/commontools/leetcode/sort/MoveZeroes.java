package com.lean.commontools.leetcode.sort;

public class MoveZeroes {

    public void moveZeroes(int[] nums) {
        moveZeroesTwoPoint(nums);
    }

    public static void moveZeroesTwoPoint(int[] nums) {
        if (nums == null || nums.length < 2) {
            return;
        }
        int j = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[j++] = nums[i];
            }
        }
        while (j < nums.length) {
            nums[j++] = 0;
        }
    }
}
