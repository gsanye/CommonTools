package com.lean.commontools.leetcode.tree;

import com.lean.commontools.leetcode.entry.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PreorderTraversal {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        preorderIteration(root, result);
        return result;
    }

    public void preorderRecursion(TreeNode root, List<Integer> result) {
        // basic condition
        if (root == null) {
            return;
        }
        // access node
        result.add(root.val);
        // recursion left
        preorderRecursion(root.left, result);
        // recursion right
        preorderRecursion(root.right, result);
    }
    public void preorderIteration(TreeNode root, List<Integer> result) {
        Stack<TreeNode> stack = new Stack<>();
        while (root != null || !stack.isEmpty()) {
            while (root != null) {
                // access node
                result.add(root.val);
                // push stack ,mock jvm stack
                stack.push(root);
                // iterator to the leftest node
                root = root.left;
            }
            root = stack.pop();
            // iterator right subtree
            root = root.right;
        }
    }
}
