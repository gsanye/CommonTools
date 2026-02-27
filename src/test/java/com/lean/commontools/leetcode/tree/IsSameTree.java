package com.lean.commontools.leetcode.tree;

import com.lean.commontools.leetcode.entry.TreeNode;

import java.util.*;

public class IsSameTree {
    public boolean isSameTreeBfs(TreeNode p, TreeNode q) {
        // 队列
        List<TreeNode> queue1 = new LinkedList<>();
        List<TreeNode> queue2 = new LinkedList<>();
        // root enqueue
        queue1.add(p);
        queue2.add(q);
        // bfs
        while (!queue1.isEmpty() && !queue2.isEmpty()) {
            // dequeue pop first
            TreeNode p1 = queue1.remove(0);
            TreeNode p2 = queue2.remove(0);
            // compare
            if (p1 == null && p2 == null) {
                continue;
            }
            if (p1 == null ^ p2 == null) {
                return false;
            }
            if (p1.val != p2.val) {
                return false;
            }
            // left right enqueue
            queue1.add(p1.left);
            queue1.add(p1.right);
            queue2.add(p2.left);
            queue2.add(p2.right);
        }
        // queues all empty
        return queue1.isEmpty() && queue2.isEmpty();
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        // base case
        if (p == null && q == null){
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        Deque<TreeNode> qeque = new ArrayDeque<>();
        qeque.addFirst(p);
        qeque.addLast(q);
        while (!qeque.isEmpty()) {

        }

        // recursion and combine
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
    private boolean isSameNode(TreeNode p, TreeNode q){
        // base case
        if (p == null && q == null){
            return true;
        }
        if (p == null || q == null) {
            return false;
        }
        if (p.val != q.val) {
            return false;
        }
        return true;
    }
}
