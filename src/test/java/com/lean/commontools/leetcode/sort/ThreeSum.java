package com.lean.commontools.leetcode.sort;

import java.util.*;

public class ThreeSum {
    public static void main(String[] args) {
        new ThreeSum().threeSum(new int[]{-1, 0, 1, 2, -1, -4});
    }

    public List<List<Integer>> threeSum(int[] nums) {
        // 排序
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        // for first element
        for (int i = 0; i < nums.length - 2; i++) {
            // 去除 first 重复
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            // inner tow sum target
            int target = -nums[i];
            // var second and third
            int j = i + 1;
            int k = nums.length - 1;
            // 剪枝，一些可以直接返回的场景
            if (nums[i] + nums[i + 1] + nums[i + 2] > 0) {
                //最小值已经大于0，不会再有解
                break;
            }
            if (nums[i] + nums[k - 1] + nums[k] < 0) {
                //次循环中的最大值小于0，此次循环不会再有解
                continue;
            }
            while (j < k) {
                int sum = nums[j] + nums[k];
                if (sum == target) {
                    // 加入结果集合
                    res.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    // 去除 second third重复
                    while (j < k && nums[j] == nums[j + 1]) j++;
                    while (j < k && nums[k] == nums[k - 1]) k--;
                    j++;
                    k--;
                } else if (sum < target) {
                    j++;
                } else {
                    k--;
                }
            }

        }
        return res;
    }

    private void sort(int[] nums) {
        Arrays.sort(nums);
    }

    private void sort(List<Integer> nums) {
        Collections.sort(nums);
    }
}
