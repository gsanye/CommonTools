package com.lean.commontools.leetcode.sort;

import com.lean.commontools.leetcode.entry.ListNode;

public class InsertionSortList {
    public static void main(String[] args) {
        new InsertionSortList().insertionSortList(ListNode.create(4, 2, 1, 3));
    }

    public ListNode insertionSortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        // 哨兵节点
        ListNode dummy = new ListNode(-1, head);
        // 已排序队尾，默认第一个元素自然有序
        ListNode sorted_tail = dummy.next;
        // 未排序队首，已排序的下一个节点
        ListNode unsorted_head = sorted_tail.next;
        while (unsorted_head != null) {
            // 插入位置的前一个节点，方便插入
            ListNode prev = dummy;
            // 如果下一个节点符合大小排序，则直接移动到以下各节点进行比较
            if (unsorted_head.val >= sorted_tail.val) {
                sorted_tail = sorted_tail.next;
                unsorted_head = unsorted_head.next;
                continue;
            }
            //比较prev的next value 和 未排序value
            while (prev.next != null) {
                if (prev.next.val <= unsorted_head.val) {
                    prev = prev.next;
                } else {
                    break;
                }
            }
            // 移出比较节点，插入到prev之后，继续比较下一节点
            sorted_tail.next = unsorted_head.next;
            unsorted_head.next = prev.next;
            prev.next = unsorted_head;
            unsorted_head = sorted_tail.next;
        }
        return dummy.next;
    }
}
