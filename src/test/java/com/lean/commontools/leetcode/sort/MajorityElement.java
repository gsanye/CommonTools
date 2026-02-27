package com.lean.commontools.leetcode.sort;

public class MajorityElement {
    public int majorityElement(int[] nums) {
        int curNum = nums[0];
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == curNum) {
                count++;
            } else if (count == 0) {
                curNum = nums[i];
            } else {
                count--;
            }
        }
        return curNum;
    }
}
