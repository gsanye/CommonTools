package com.lean.commontools.leetcode.tree;

import com.lean.commontools.leetcode.entry.TreeNode;

public class BinarySearchTree {
    private TreeNode root;

    public TreeNode find(int key) {
        TreeNode cur = root;
        // 遍历查找
        while (cur != null) {
            // 当前节点为目标节值，直接返回
            if (cur.val == key) {
                return cur;
            }
            // 当前节点大于目标值，查找左子树
            if (cur.val > key) {
                cur = cur.left;
            } else {
                // 当前节点小于目标值，查找右子树
                cur = cur.right;
            }
        }
        return null;
    }

    public TreeNode insert(int key) {
        if (root == null) {
            // root 为空，插入
            root = new TreeNode(key);
            return root;
        }
        TreeNode cur = root;
        while (cur != null) {
            if (key < cur.val) {
                //目标值小于当前节点，寻找左子树
                if (cur.left == null) {
                    // 当前节点左子树为空，插入
                    cur.left = new TreeNode(key);
                    return cur.left;
                }
                // 继续寻找左子树
                cur = cur.left;
            } else {
                // 目标值大于当前节点，寻找右子树
                if (cur.right == null) {
                    // 右子树为空，插入
                    cur.right = new TreeNode(key);
                    return cur.right;
                }
                // 继续寻找右子树
                cur = cur.right;
            }
        }
        throw new IllegalStateException();
    }

    public void delete(int key) {
        // 待删除节点
        TreeNode p = root;
        // 删除节点的parent
        TreeNode pp = null;
        //Step 1:查找待删除的节点p，以及维护parent
        while (p != null && p.val != key) {
            pp = p;
            if (p.val > key) {
                p = p.left;
            } else {
                p = p.right;
            }
        }
        if (p == null) {
            return;
        }
        // Step2：如果待删除节点存在两个子节点，则找出后继节点，替换当前节点
        if (p.left != null && p.right != null) {
            TreeNode successor = p.right;
            TreeNode successorParent = p;
            // 寻找到后继子树的最左节点，即最小值
            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }
            // 使用后继节点替换待删除节点
            p.val = successor.val;
            //指针替换
            pp = successorParent;
            p = successor;
        }
        // Step 3: 删除节点p
        // 待删除节点最多只有一个子树的场景，因为上面已经遍历到了successor
        // 找到child节点
        TreeNode child = null;
        if (p.right != null) {
            child = p.right;
        } else {
            child = p.left;
        }
        // 使用child节点，替换待删除节点
        if (pp == null) {
            root = child;
        } else if (pp.left == p) {
            pp.left = child;
        } else {
            pp.right = child;
        }
    }
}
