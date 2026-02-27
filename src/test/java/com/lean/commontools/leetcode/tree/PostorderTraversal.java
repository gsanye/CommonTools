package com.lean.commontools.leetcode.tree;

import com.lean.commontools.leetcode.entry.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PostorderTraversal {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        postorderIteration(root, result);
        return result;
    }

    private void postorderRecursion(TreeNode root, List<Integer> result) {
        // basic condition
        if (root == null) {
            return;
        }
        postorderRecursion(root.left, result);
        postorderRecursion(root.right, result);
        result.add(root.val);
    }

    private void postorderIteration(TreeNode root, List<Integer> result) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode cur = root;
        TreeNode prev = null;
        while (cur != null || !stack.isEmpty()) {
            // Step 1: 一路向左，全部压栈（不访问！因为后序要最后访问根）
            while (cur != null) {
                // push stack, mock jvm stack
                stack.push(cur);
                // iterator to the leftest node
                cur = cur.left;

            }
            // Step 2: 查看栈顶元素（不出栈！）
            cur = stack.peek();
            // Step 3: 判断是否可以访问当前节点 cur
            // 条件1：cur没有右子树
            // 条件2：cur右子树就是prev，说明右子树刚被访问完，可以访问cur
            if (cur.right == null || cur.right == prev) {
                // access cur 安全访问cur
                result.add(cur.val);
                // pop 真正弹出
                stack.pop();
                // 更新prev为当前访问的节点
                prev = cur;
                // cur已经处理结束，置为null，防止再次向左走
                cur = null;
            } else {
                // Step 4: 右子树存在且未访问，转向右子树
                cur = cur.right;
                // 注意：此处不压栈，因为下一轮外层while会进入一路向左
            }
        }
    }
}
