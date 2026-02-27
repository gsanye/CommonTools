package com.lean.commontools.leetcode.tree;

import java.util.*;

public class NTreeLevelOrder {
    static class Node {
        public int val;
        public List<Node> children;

        public Node() {
        }

        public Node(int _val) {
            val = _val;
        }

        public Node(int _val, List<Node> _children) {
            val = _val;
            children = _children;
        }
    }

    ;

    public static void main(String[] args) {
        NTreeLevelOrder solver = new NTreeLevelOrder();

        // 构建测试树:
        //        1
        //     /  |  \
        //    3   2   4
        //   / \
        //  5   6
        Node root = new Node(1, Arrays.asList(
                new Node(3, Arrays.asList(new Node(5), new Node(6))),
                new Node(2),
                new Node(4)
        ));

        List<List<Integer>> result = solver.levelOrder(root);

        System.out.println("N-ary Tree Level Order Traversal Result:");
        for (List<Integer> level : result) {
            System.out.println(level);
        }
    }

    public List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        List<Node> rootLevel = new ArrayList<>();
        rootLevel.add(root);
        levelOrderIterator(rootLevel, result);
        return result;
    }

    private void levelOrderIterator(List<Node> preLevel, List<List<Integer>> result) {
        while (!preLevel.isEmpty()) {
            List<Integer> preResult = new ArrayList<>();
            List<Node> curLevel = new ArrayList<>();
            for (Node node : preLevel) {
                if (node.children != null && node.children.size() > 0) {
                    curLevel.addAll(node.children);
                }
                preResult.add(node.val);
            }
            result.add(preResult);
            preLevel = curLevel;
        }
    }

    private void levelOrderRecursion(List<Node> preLevel, List<List<Integer>> result) {
        if (preLevel.size() == 0) {
            return;
        }
        List<Integer> preResult = new ArrayList<>();
        List<Node> curLevel = new ArrayList<>();
        for (Node node : preLevel) {
            preResult.add(node.val);
            if (node.children != null && node.children.size() > 0) {
                curLevel.addAll(node.children);
            }
        }
        result.add(preResult);
        levelOrderRecursion(curLevel, result);
    }

}
