package com.lean.commontools.leetcode.tree;

import com.lean.commontools.leetcode.entry.TreeNode;

import java.util.Stack;

public class IsValidBST {
    public boolean isValidBST(TreeNode root) {
        return isValidBST(root, Long.MIN_VALUE, Long.MIN_VALUE);
    }

    private boolean isValidBST(TreeNode cur, long downVal, long upperVal) {
        if (cur == null) {
            return true;
        }
        long curVal = cur.val;
        if (curVal >= upperVal || curVal <= downVal) {
            return false;
        }
        return isValidBST(cur.left, downVal, curVal) &&
                isValidBST(cur.right, curVal, upperVal);
    }

    long preVal = Long.MIN_VALUE;

    /**
     * 递归实现
     */
    private boolean inorder(TreeNode cur) {
        // recursion base case
        if (cur == null) return true;
        // left
        if (!inorder(cur.left)) {
            return false;
        }
        // access root
        if (preVal > cur.val) return false;
        preVal = cur.val;
        // right
        return inorder(cur.right);
    }

    /**
     * 递归实现
     */
    private boolean inorderFor(TreeNode cur) {
        Stack<TreeNode> stack = new Stack<>();
        stack.push(cur);
        while (!stack.isEmpty()) {

        }
        return false;
    }


}
