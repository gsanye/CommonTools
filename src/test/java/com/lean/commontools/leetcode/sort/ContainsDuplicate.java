package com.lean.commontools.leetcode.sort;

import java.util.*;

public class ContainsDuplicate {
    public boolean containsDuplicate(int[] nums) {
        return containsDuplicateByHash(nums);
    }

    public static void main(String[] args) {
        new ContainsDuplicate().containsDuplicateByMergeSort(new int[]{1, 2, 3, 1});
    }

    public boolean containsDuplicateByQuickSort(int[] nums) {
        int len = nums.length;
        // quick sort
        quickSort(nums, 0, len - 1);
        for (int i = 0; i < len - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    public void quickSort(int[] nums, int start, int end) {
        // base case
        if (start >= end) {
            return;
        }
        // divide sub problems
        int pivot = partition(nums, start, end);
        // recursion
        quickSort(nums, start, pivot - 1);
        quickSort(nums, pivot + 1, end);
    }

    private int partition(int[] nums, int start, int end) {
        // 选取pivot
        int pivot = new Random().nextInt(end - start + 1) + start;
        int pivotVal = nums[pivot];
        // pivot 换到end位置
        swap(nums, pivot, end);
        // j 指向下一个“<= pivot”的位置
        // 小于等于 pivot [start ,j)
        // 大于 pivot [j,i)
        // 未partition [i,end]
        int j = start;
        for (int i = start; i < end; i++) {
            if (nums[i] <= pivotVal) {
                swap(nums, i, j);
                j++;
            }
        }
        // pivot 换到 j位置，将数组分为两段
        swap(nums, j, end);
        return j;
    }

    private void swap(int[] nums, int i, int j) {
        if (i == j) {
            return;
        }
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public boolean containsDuplicateByMergeSort(int[] nums) {
        int len = nums.length;
        //使用循环实现,步长从1开始
        int[] tmp = new int[len];
        for (int segment = 1; segment < len; segment <<= 1) {
            // 合并相邻有序子数组
            int start = 0;
            while (start + segment < len) {
                int left = start;
                int right = start + segment;
                int end = Math.min(right + segment, len);
                merger(nums, tmp, left, right, end);
                start = end;
            }
        }
        for (int i = 0; i < len - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    private void merger(int[] nums, int[] tmp, int left, int right, int end) {
        int cur = left;
        int c1 = left;
        int c2 = right;
        // 比较两段数组，插入临时数组
        while (c1 < right && c2 < end) {
            // 保持有序
            if (nums[c1] <= nums[c2]) {
                tmp[cur] = nums[c1];
                c1++;
            } else {
                tmp[cur] = nums[c2];
                c2++;
            }
            cur++;
        }
        // 剩余数据插入排序数组
        while (c1 < right) {
            tmp[cur] = nums[c1];
            c1++;
            cur++;
        }
        while (c2 < end) {
            tmp[cur] = nums[c2];
            c2++;
            cur++;
        }
        // copy 已排序数据到原数组
        for (int i = left; i < end; i++) {
            nums[i] = tmp[i];
        }
    }

    public boolean containsDuplicateBySelectSort(int[] nums) {
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            int minIndex = i;
            int min = nums[minIndex];
            // 寻找未排序数据中的最小值
            for (int j = i + 1; j < len; j++) {
                if (nums[j] < min) {
                    min = nums[j];
                    minIndex = j;
                }
            }
            // 如果最小值不在当前位置，则交换
            if (minIndex != i) {
                int temp = nums[i];
                nums[i] = nums[minIndex];
                nums[minIndex] = temp;
            }
        }
        for (int i = 0; i < len - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    public boolean containsDuplicateByInsertSortOp(int[] nums) {
        int len = nums.length;
        for (int i = 1; i < len; i++) {
            int value = nums[i];
            int j = i - 1;
            // 一次遍历，完成比较和移动：向右移动所有大于 key 的元素
            while (j >= 0 && nums[j] > value) {
                nums[j + 1] = nums[j];
                j--;
            }
            //  插入到正确位置
            nums[j + 1] = value;
        }
        for (int i = 0; i < len - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    public boolean containsDuplicateByInsertSort(int[] nums) {
        int len = nums.length;
        for (int i = 1; i < len; i++) {
            int value = nums[i];
            int index = -1;
            for (int j = i - 1; j >= 0; j--) {
                // 当前元素和之前的元素进行比较，选择合适位置
                if (value >= nums[j]) {
                    index = j;
                    break;
                }
            }
            if (i - index > 1) {
                // 将当前元素插入到目标位置
                insert(nums, i, index + 1);
            }
        }
        for (int i = 0; i < len - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    private void insert(int[] nums, int source, int target) {
        int value = nums[source];
        for (int i = source; i > target; i--) {
            nums[i] = nums[i - 1];
        }
        nums[target] = value;
    }

    public boolean containsDuplicateByBubbleSort(int[] nums) {
        int len = nums.length;
        for (int i = 1; i < len; i++) {
            //判断本轮比较是否发生交换
            boolean swapped = false;
            for (int j = 0; j < len - i; j++) {
                // 相邻两个元素比较，只有>时交换，保证有序
                if (nums[j] > nums[j + 1]) {
                    // 交换元素
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                //未发生交换，数据已经有序
                break;
            }
        }
        for (int i = 0; i < len - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true;
            }
        }
        return false;
    }

    public boolean containsDuplicateByHash(int[] nums) {
        Set<Integer> set = new HashSet<Integer>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }
}
