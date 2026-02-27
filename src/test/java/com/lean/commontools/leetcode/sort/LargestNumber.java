package com.lean.commontools.leetcode.sort;

import java.util.HashMap;
import java.util.Map;

public class LargestNumber {
    public static void main(String[] args) {
        new LargestNumber().largestNumber(new int[]{34323,3432});
    }

    public String largestNumber(int[] nums) {
        // 寻找最大值和 位数digits
        int max = 0;
        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }
        int digits = 1;
        while ((max = max / 10) > 0) {
            digits++;
        }
        int length = nums.length;
        //补充缺失位
        int digitsMinValue = (int) Math.pow(10, (digits - 1));
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < length; i++) {
            map.put(nums[i], fillDigit(nums[i], digitsMinValue));
        }
        //申请 计数数组和排序输出数组，以及避免重复计算的当前位数组
        int[] curDigitsArr = new int[length];
        int[] curSortArr = new int[length];
        // 从到右逐位比较
        for (int curDigit = 1; curDigit <= digits; curDigit++) {
            int[] counts = new int[10];
            //子程序：计数排序
            for (int i = 0; i < length; i++) {
                //拿到当前位数据
                int digitVal = getDigit(map.get(nums[i]), curDigit);
                curDigitsArr[i] = digitVal;
                // 对应位数 统计数据
                counts[digitVal]++;
            }
            // 计算对应数据的位置,倒序排
            for (int i = counts.length - 2; i >= 0; i--) {
                counts[i] += counts[i + 1];
            }
            // 按照位置数据从后遍历原始数据，排列到输出数组
            for (int i = length - 1; i >= 0; i--) {
                // 根据排序数据，获取counts中的位置，-1后为索引
                int index = counts[curDigitsArr[i]] - 1;
                // 对应原始数据 -> 输出数组索引位置
                curSortArr[index] = nums[i];
                // 对应数据的位置最大值-1，为后面相同元素准备位置数据
                counts[curDigitsArr[i]]--;
            }
            // 已排序结果指针转换，避免遍历赋值
            int[] tmp = nums;
            nums = curSortArr;
            curSortArr = tmp;
        }
        // 已经排序数组输出结果
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(nums[i]);
        }
        return sb.toString();
    }

    private int getDigit(int num, int curDigit) {
        if (num == 0) {
            return 0;
        }
        for (int i = 1; i < curDigit; i++) {
            num /= 10;
        }
        return num % 10;
    }

    private int fillDigit(int num, int digitsMinValue) {
        if (num == 0) {
            return 0;
        }
        int last = num % 10;
        while (num < digitsMinValue) {
            num = num * 10 + last;
        }
        return num;
    }
}
