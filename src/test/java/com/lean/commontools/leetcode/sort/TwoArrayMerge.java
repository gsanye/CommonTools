package com.lean.commontools.leetcode.sort;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TwoArrayMerge {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // do merge
        mergeTwoArraysSort(nums1, m, nums2, n);

    }

    public void mergeTwoArraysSort(int[] nums1, int m, int[] nums2, int n) {
        int idx = 0;
        while (idx < n) {
            nums1[m + idx] = nums2[idx];
            idx++;
        }
        quickSort(nums1, 0, m + n - 1);
    }

    public void quickSort(int[] nums, int left, int right) {
        // base condition
        if (left >= right) {
            return;
        }
        // do partition
        int pivotIdx = (right - left) / 2 + left;
        int pivot = nums[pivotIdx];
        // move pivot to right
        swap(nums, pivotIdx, right);
        // index i left less than pivot
        int i = left;
        for (int j = left; j <= right - 1; j++) {
            if (nums[j] < pivot) {
                swap(nums, i, j);
                i++;
            }
        }
        // move pivot to middle position
        swap(nums, i, right);
        // reduce sub problem
        quickSort(nums, left, i - 1);
        quickSort(nums, i + 1, right);
    }

    public void swap(int[] nums, int i, int j) {
        if (i == j) {
            return;
        }
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public void mergeTwoArraysReverse(int[] nums1, int m, int[] nums2, int n) {
        // variables index
        int reverseIndex = m + n - 1, i = m - 1, j = n - 1;
        // reverse from last sort
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[reverseIndex--] = nums1[i--];
            } else {
                nums1[reverseIndex--] = nums2[j--];
            }
        }
        while (i >= 0) {
            nums1[reverseIndex--] = nums1[i--];
        }
        while (j >= 0) {
            nums1[reverseIndex--] = nums2[j--];
        }
    }

    public int[] mergeTwoArrays(int[] nums1, int m, int[] nums2, int n) {
        int[] result = new int[m + n];
        int i = 0, j = 0, k = 0;
        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                result[k++] = nums1[i++];
            } else {
                result[k++] = nums2[j++];
            }
        }
        while (i < m) {
            result[k++] = nums1[i++];
        }
        while (j < n) {
            result[k++] = nums2[j++];
        }
        return result;
    }
}
