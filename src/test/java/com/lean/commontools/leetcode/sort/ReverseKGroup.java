package com.lean.commontools.leetcode.sort;

import com.lean.commontools.leetcode.entry.ListNode;

public class ReverseKGroup {
    public static void main(String[] args) {
        ListNode head = ListNode.create(new int[]{1, 2, 3, 4, 5});
        new ReverseKGroup().reverseKGroup(head, 3);
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummp = new ListNode(-1, head);
        ListNode pre = dummp;
        ListNode cur = head;
        while (cur != null) {
            ListNode tmpHead = cur;
            ListNode tmpTail = tmpHead;
            ListNode next = cur.next;
            cur.next = null;
            int i = 1;
            for (; i < k && next != null; i++) {
                cur = next;
                next = cur.next;
                cur.next = tmpHead;
                tmpHead = cur;
            }
            if (i == k) {
                pre.next = tmpHead;
                tmpTail.next = next;
                pre = tmpTail;
                cur = next;
            } else {
                while (tmpHead != null) {
                    tmpHead = tmpHead.next;
                    cur.next = next;
                    next = cur;
                    pre.next = next;
                    cur = tmpHead;
                }
                pre.next = next;
            }

        }
        return dummp.next;
    }
}
