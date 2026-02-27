package com.lean.commontools.leetcode.sort;

public class RemoveDuplicates {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 1) {
            return nums.length;
        }
        int fast = 1, slow = 1;
        for (; fast < nums.length; fast++) {
            if (nums[fast] == nums[fast - 1]) {
                continue;
            }
            if (fast != slow) {
                nums[slow] = nums[fast];
            }
            slow++;
        }
        return slow;
    }
}
