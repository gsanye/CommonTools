package com.lean.commontools.leetcode.tree;

import com.lean.commontools.leetcode.entry.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class InorderTraversal {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorderIteration(root, list);
        return list;
    }

    private void inorderRecursion(TreeNode root, List<Integer> list) {
        // basic condition
        if (root == null) {
            return;
        }
        // recursion left
        inorderRecursion(root.left, list);
        // access root
        list.add(root.val);
        // recursion right
        inorderRecursion(root.right, list);
    }

    private void inorderIteration(TreeNode root,List<Integer> list) {
        Stack<TreeNode> stack = new Stack<>();
        while(root != null || !stack.isEmpty()) {
            while(root != null) {
                //add to stack mock jvm stack
                stack.push(root);
                // iterator to the leftest node
                root = root.left;
            }
            root = stack.pop();
            // access node
            list.add(root.val);
            // iterator to right
            root = root.right;
        }
    }

}
