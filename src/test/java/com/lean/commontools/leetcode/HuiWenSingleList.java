package com.lean.commontools.leetcode;

import com.lean.commontools.leetcode.entry.ListNode;

import java.util.Stack;

public class HuiWenSingleList {
    public static void main(String[] args) {
        ListNode head = ListNode.create(1, 2, 2, 1);
        System.out.println(isPalindrome(head));
    }

    public static boolean isPalindrome(ListNode head) {
        int index = 0;
        ListNode slowNode = head;
        ListNode fastNode = head;
        Stack<Integer> stack = new Stack<Integer>();
        while (fastNode.next != null) {
            if (index % 2 == 0) {
                stack.push(slowNode.val);
                slowNode = slowNode.next;
            }
            fastNode = fastNode.next;
            index++;
        }
        if (index % 2 == 0) {
            slowNode = slowNode.next;
        }
        while (slowNode != null) {
            Integer pop = stack.pop();
            if (slowNode.val != pop) {
                return false;
            }
            slowNode = slowNode.next;
        }
        return true;
    }
}
