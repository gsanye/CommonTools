package com.lean.commontools.leetcode.sort;

public class RemoveDuplicates2 {
    public static void main(String[] args) {
        new RemoveDuplicates2().removeDuplicatesWindows(new int[]{1, 1, 1, 2, 2, 3, 3, 4});
    }

    public int removeDuplicatesCount(int[] nums) {
        int len = nums.length;
        if (len < 1) {
            return len;
        }
        int i = 1;
        // 当前元素
        int curNum = nums[0];
        //计数器
        int count = 1;
        for (int j = 1; j < len; j++) {
            // 元素相同
            if (nums[j] == curNum) {
                //计数器++
                count++;
                // 比较计数器
                if (count > 2) {
                    continue;
                }
            } else {
                // 元素切换
                curNum = nums[j];
                // 计数器重置
                count = 1;
            }
            //fast 覆盖slow
            nums[i] = nums[j];
            i++;
        }
        return i;
    }

    public int removeDuplicatesWindows(int[] nums) {
        int len = nums.length;
        if (len < 1) {
            return len;
        }
        // 快慢指针
        int slow = 2;
        int fast = 2;
        // 遍历元素
        while (fast < len) {
            // 判断超过窗口的返回是否还有相同元素
            // 窗口为 slow-2
            if (nums[slow - 2] != nums[fast]) {
                nums[slow] = nums[fast];
                slow++;
            }
            fast++;
        }
        return slow;
    }
}
