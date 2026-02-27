package com.lean.commontools.leetcode.tree;

import java.util.*;

public class NTreePreOrder {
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
        NTreePreOrder solver = new NTreePreOrder();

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

        List<Integer> result = solver.preorder(root);

        System.out.println("N-ary Tree Level Order Traversal Result:");
        for (Integer level : result) {
            System.out.println(level);
        }
    }

    public List<Integer> preorder(Node root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        preorderIteration(root, result);
        return result;
    }


    public void preorderIteration(Node root, List<Integer> result) {
        if (root == null) {
            return;
        }
        Node cur = root;
        Stack<Node> stack = new Stack<>();
        Map<Node, Integer> map = new HashMap<>();
        while (cur != null || !stack.isEmpty()) {
            // iterator to the leftest node
            while (cur != null) {
                //access root
                result.add(cur.val);
                stack.push(cur);
                List<Node> children = cur.children;
                if (children != null && !children.isEmpty()) {
                    //获取第一个子节点
                    map.put(cur, 0);
                    cur = children.get(0);
                } else {
                    cur = null;
                }
            }
            // 查看栈顶元素
            cur = stack.peek();
            List<Node> children = cur.children;
            // 本地要获取的子元素index
            int index = map.getOrDefault(cur, -1) + 1;
            //查看当前栈顶元素的子节点是否全部遍历结束
            if (children != null && children.size() > index) {
                //遍历其下一个子节点
                map.put(cur, index);
                cur = children.get(index);
            } else {
                // 子节点已经遍历结束，栈顶元素弹出
                stack.pop();
                map.remove(cur);
                // 当前节点置空，下次循环遍历其堆栈中的父节点
                cur = null;
            }
        }
    }

    private void preorderRecursion(Node node, List<Integer> result) {
        if (node == null) {
            return;
        }
        result.add(node.val);
        if (node.children != null && node.children.size() > 0) {
            for (Node child : node.children) {
                preorderRecursion(child, result);
            }
        }
    }
}
