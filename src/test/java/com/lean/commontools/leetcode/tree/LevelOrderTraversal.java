package com.lean.commontools.leetcode.tree;

import com.lean.commontools.leetcode.entry.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class LevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null){
            return result;
        }
        List<TreeNode> tmpQueue = new ArrayList<>();
        tmpQueue.add(root);
        while (!tmpQueue.isEmpty()) {
            int size = tmpQueue.size();
            List<Integer> levelResult = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                // access node
                TreeNode node = tmpQueue.remove(0);
                levelResult.add(node.val);
                // iterator son node
                if (node.left != null) {
                    tmpQueue.add(node.left);
                }
                if (node.right != null) {
                    tmpQueue.add(node.right);
                }
            }
            result.add(levelResult);
        }
        return result;
    }
}
