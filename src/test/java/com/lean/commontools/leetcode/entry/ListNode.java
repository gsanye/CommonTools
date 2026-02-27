package com.lean.commontools.leetcode.entry;

import lombok.Data;

@Data
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    public ListNode() {
    }

    public static ListNode create(int... vals) {
        ListNode head = null;
        ListNode current = null;
        for (int val : vals) {
            ListNode node = new ListNode();
            node.val = val;
            if (head == null) {
                head = node;
            }
            if (current == null) {
                current = node;
            } else {
                current.next = node;
                current = current.next;
            }
        }
        return head;
    }
}
