package com.lean.commontools.leetcode.sort;

import java.util.Random;

/**
 * Your Skiplist object will be instantiated and called as such:
 * Skiplist obj = new Skiplist();
 * boolean param_1 = obj.search(target);
 * obj.add(num);
 * boolean param_3 = obj.erase(num);
 */
class Skiplist {

    private static class Node {
        private int val;
        private Node prev, next, up, down;

        public Node() {
        }

        public Node(int val, Node prev, Node next, Node up, Node down) {
            this.val = val;
            this.prev = prev;
            this.next = next;
            this.up = up;
            this.down = down;
        }
    }

    private Node dummy;
    private Random rand;
    private int size = 0;
    private int level = 0;

    public Skiplist() {
        dummy = new Node();
        rand = new Random();
    }

    public boolean search(int target) {
        Node node = searchNodeOrPrev(target);
        return node.val == target;
    }

    private Node searchNodeOrPrev(int target) {
        Node cur = dummy;
        while (cur.next != null) {
            if (cur.next.val == target) {
                return cur.next;
            }
            if (cur.next.val > target) {
                if (cur.down != null) {
                    cur = cur.down;
                } else {
                    break;
                }
            }
            cur = cur.next;
        }
        return cur;
    }

    public void add(int num) {
        Node prev = searchNodeOrPrev(num);
        Node cur = new Node(num, prev, prev.next, null, null);
        Node next = prev.next;
        prev.next = cur;
        if (next == null) {
            next.prev = cur;
        }
        size++;
        while (addIndex()) {
            while (prev.up == null && prev.prev != null) {
                prev = prev.prev;
            }
            prev = prev.up;
            if (prev == null) {
                break;
            }
            Node curDonw = cur;
            cur = new Node(num, prev, prev.next, null, curDonw);
            curDonw.up = cur;
            next = prev.next;
            prev.next = cur;
            if (next == null) {
                next.prev = cur;
            }
        }
    }

    public boolean erase(int num) {
        return false;
    }

    private boolean addIndex() {
        return rand.nextInt(101) % 2 == 0;
    }

    private int getLevel() {
        return (int) Math.log(size);
    }
}

