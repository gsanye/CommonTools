package com.lean.commontools.leetcode.sort;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutive {
    public static void main(String[] args) {
        new LongestConsecutive().longestConsecutive(new int[]{1, 0, 1, 2});
    }

    public int longestConsecutive(int[] nums) {
        return hashAndCount(nums);
    }

    private int hashAndCount(int[] nums) {
        // 使用Hash 去重记录数据，无需记录index，所以使用set结构
        Set<Integer> set = new HashSet<>(nums.length);
        for (int num : nums) {
            set.add(num);
        }
        int maxCount = 0;
        // 遍历数组元素
        for (int num : set) {
            // 判断是否为连续序列起始元素，即无比它小1的元素
            if (!set.contains(num - 1)) {
                int count = 1;
                // 遍历连续序列长度
                while (set.contains(num + 1)) {
                    num += 1;
                    count += 1;
                }
                // 记录最大值
                maxCount = Math.max(maxCount, count);
            }
        }
        return maxCount;
    }

    private int sortAndCount(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        int maxCount = 0;
        for (int i = 0; i < nums.length; i++) {
            int start = nums[i];
            while (i < nums.length - 1 && (nums[i + 1] - nums[i] == 1 || nums[i + 1] == nums[i])) {
                i++;
            }
            int end = nums[i];
            int count = end - start + 1;
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }

    private void quickSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int pi = (right - left) / 2 + left;
        int pivot = nums[pi];
        swap(nums, pi, right);
        int i = left;
        for (int j = left; j < right; j++) {
            if (nums[j] < pivot) {
                swap(nums, i, j);
                i++;
            }
        }
        swap(nums, i, right);
        quickSort(nums, left, i - 1);
        quickSort(nums, i + 1, right);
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
