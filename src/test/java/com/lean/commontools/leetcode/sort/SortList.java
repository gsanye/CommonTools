package com.lean.commontools.leetcode.sort;

import com.lean.commontools.leetcode.entry.ListNode;

public class SortList {
    public static void main(String[] args) {
        ListNode listNode = ListNode.create(4, 2, 1, 3);
        ListNode head = new SortList().mergeSortLoop(listNode);
        System.out.println(head);
    }

    public ListNode sortListRecursion(ListNode head) {
        // 终止条件
        if (head == null || head.next == null) {
            return head;
        }
        // find half
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode left = head;
        ListNode right = slow.next;
        slow.next = null;
        // 递推公式 divide
        left = sortListRecursion(left);
        right = sortListRecursion(right);
        // combine 合并子问题解
        return merge(left, right);
    }

    public ListNode mergeSortLoop(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        //获取列表长度
        int length = 0;
        ListNode cur = head;
        while (cur != null) {
            length++;
            cur = cur.next;
        }
        ListNode dummy = new ListNode(-1, head);
        // 自下而上，步长从1开始，2倍递增
        for (int segment = 1; segment < length; segment <<= 1) {
            ListNode curr = dummy.next;
            ListNode prev = dummy;
            while (curr != null) {
                // 划分出2个相邻的 segment
                ListNode left = curr;
                // 注意：i从1开始，因为下一段的head再取next时，长度会+1
                for (int i = 1; i < segment && curr != null; i++) {
                    curr = curr.next;
                }
                ListNode right = null;
                if (curr != null){
                     right = curr.next;
                    curr.next = null;
                    curr = right;
                }
                for (int i = 1; i < segment && curr != null; i++) {
                    curr = curr.next;
                }
                // 避免空指针
                if (curr != null) {
                    ListNode next = curr.next;
                    curr.next = null;
                    curr = next;
                }
                // merge 相邻两段链表
                ListNode merged = merge(left, right);
                // 排序后的链表拼接到已经排序链表
                prev.next = merged;
                // prev指向已排序链表tail
                while (prev.next != null) {
                    prev = prev.next;
                }
            }
        }
        return dummy.next;
    }

    private ListNode merge(ListNode left, ListNode right) {
        ListNode dump = new ListNode();
        ListNode cur = dump;
        while (left != null && right != null) {
            if (left.val <= right.val) {
                cur.next = left;
                left = left.next;
            } else {
                cur.next = right;
                right = right.next;
            }
            cur = cur.next;
        }
        cur.next = left == null ? right : left;
        return dump.next;
    }

    public void mergeSortLoop(int[] nums) {
        int length = nums.length;
        int[] tmp = new int[length];
        // 步长从1开始，2倍递增
        for (int segment = 1; segment < length; segment <<= 1) {
            // 合并相邻两个已经排序的数组
            for (int i = 0; i < length - segment; i += (segment * 2)) {
                int left = i;
                // 确保不会数组越界
                int right = Math.min(i += (segment * 2), length);
                //确保mid为正确值 可能与right相同
                int mid = Math.min(left + (right - left) / 2, length);
//                merge(nums, tmp, left, mid, right);
            }
        }
    }
}
