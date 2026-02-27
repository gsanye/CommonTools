package com.lean.commontools.leetcode.sort;

public class HeapSort {
    private int[] a; // 数组，从下标1开始存储数据
    private int n; // 堆可以存储的最大数据个数
    private int count; // 堆中已经存储的数据个数

    public HeapSort(int n) {
        this.n = n;
        this.a = new int[n + 1];
        this.count = 0;
    }

    public void insert(int value) {
        if (count == n) {
            // if array is full
            return;
        }
        // 新增元素加入到最后位置
        a[++count] = value;
        //自下而上调整heap tree
        int cur = count;
        while (cur / 2 > 0 && a[cur] < a[cur / 2]) {
            // 调整子节点和父节点位置
            swap(a, cur, cur / 2);
            // 接续处理父节点
            cur = cur / 2;
        }
    }

    public void removeMax() {
        if (count == 0) {
            // array is empty
            return;
        }
        // last element put to max
        a[1] = a[count];
        count--;
        //自上而下调整
        heapify(a, count, 1);
    }

    public void buildHeap(int[] nums, int count) {
        for (int i = n / 2; i > 0; i--) {
            // 从最后一个非叶子节点开始自上而下调整节点堆化
            heapify(nums, count, i);
        }
    }

    public void sort(int[] nums, int count) {
        // 1. 建堆
        buildHeap(nums, count);
        // 2. 排序
        int k = count;
        while (k > 1) {
            // 堆顶最交换到最后位置
            swap(nums, 1, k);
            //再次堆化
            k--;
            heapify(nums, 1, k);
        }
    }


    private void heapify(int[] arr, int count, int cur) {
        while (true) {
            //对比左右子节点，寻找最大值
            int maxPos = cur;
            if (cur * 2 <= count && a[cur * 2] > a[maxPos]) {
                maxPos = cur * 2;
            }
            if ((cur * 2 + 1) <= count && a[cur * 2 + 1] > a[maxPos]) {
                maxPos = cur * 2 + 1;
            }
            // 当前节点为最大值，调整结束
            if (maxPos == cur) {
                break;
            }
            // 交换后，继续调整子节点
            swap(a, cur, maxPos);
            cur = maxPos;
        }
    }

    private void swap(int[] a, int cur, int parentIndex) {
        int temp = a[cur];
        a[cur] = a[parentIndex];
        a[parentIndex] = temp;
    }
}
