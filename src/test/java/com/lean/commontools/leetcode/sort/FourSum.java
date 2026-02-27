package com.lean.commontools.leetcode.sort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FourSum {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        // 排序
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        // 循环
        int n = nums.length;
        long targetSum = target;
        for (int i = 0; i < n - 3; i++) {
            //去重
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            //剪枝
            if ((long)nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3] > targetSum) {
                break;
            }
            if ((long)nums[i] + nums[n - 3] + nums[n - 2] + nums[n - 1] < targetSum) {
                continue;
            }
            long targetOne = targetSum - nums[i];
            for (int j = i + 1; j < n - 2; j++) {
                // 去重
                if (j > i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                //剪枝
                if ((long)nums[j] + nums[i + 1] + nums[i + 2] > targetOne) {
                    break;
                }
                if ((long)nums[j] + nums[n - 2] + nums[n - 1] < targetOne) {
                    continue;
                }
                long targetTwo = targetOne - nums[j];
                int left = j + 1, right = n - 1;
                while (left < right) {
                    long sum = nums[left] + nums[right];
                    if (sum == targetTwo) {
                        //记录解，并跳过重复元素
                        result.add(Arrays.asList(nums[i], nums[j], nums[left], nums[right]));
                        while (left < right && nums[left] == nums[left + 1]) left++;
                        while (left < right && nums[right] == nums[right - 1]) right--;
                        left++;
                        right--;
                    } else if (sum < targetTwo) {
                        // left 向右移动
                        left++;
                    } else {
                        // right 向左移动
                        right--;
                    }
                }
            }
        }
        return result;
    }
}
