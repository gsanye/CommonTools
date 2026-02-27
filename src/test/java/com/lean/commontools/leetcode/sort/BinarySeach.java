package com.lean.commontools.leetcode.sort;

public class BinarySeach {
    public static void main(String[] args) {

    }

    public int binarySearch(int[] nums, int target) {
        int low = 0;
        // 注意high边界为length-1 ，避免越界
        int high = nums.length - 1;
        // 注意终止条件为<=,防止遗漏数据
        while (low <= high) {
            // 注意mid计算，防止溢出
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                // 向右侧寻找 ,注意mid+1
                low = mid + 1;
            } else {
                // 向左侧寻找，注意mid-1
                high = mid - 1;
            }
        }
        return -1;
    }

    public int binarySearchRecursion(int[] nums, int target, int low, int high) {
        // base case
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        if (nums[mid] == target) {
            return mid;
        }
        // recursion relation
        if (nums[mid] < target) {
            return binarySearchRecursion(nums, target, mid + 1, high);
        } else {
            return binarySearchRecursion(nums, target, low, mid - 1);
        }
    }
}
