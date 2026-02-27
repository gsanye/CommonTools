package com.lean.commontools.leetcode.sort;

class LRUCache {

    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(2);
        lruCache.put(1, 1);
        lruCache.put(2, 2);
        System.out.println(lruCache.get(1));
        lruCache.put(3, 3);
        System.out.println(lruCache.get(2));
        lruCache.put(4, 4);
        System.out.println(lruCache.get(1));
        System.out.println(lruCache.get(2));
        System.out.println(lruCache.get(3));
        System.out.println(lruCache.get(4));

    }
    private Node[] table;
    private int capacity;
    private int size;
    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        table = new Node[capacity];
        head = new Node(-1, -1);
        tail = head;
    }

    public int get(int key) {
        Node node = getNode(key);
        if (node == null) {
            return -1;
        }
        access(node);
        return node.value;
    }

    public void put(int key, int value) {
        int index = index(key);
        Node slot = table[index];
        Node current = slot;
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                // access
                access(current);
                return;
            }
            current = current.htNext;
        }
        // add node
        Node newNode = new Node(key, value);
        table[index] = newNode;
        newNode.htNext = slot;
        size++;
        // access
        access(newNode);

    }

    private static class Node {
        private int key;
        private int value;
        private Node prev;
        private Node next;
        private Node htNext;

        public Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node getNode(int key) {
        int index = index(key);
        Node node = table[index];
        if (node == null) {
            return null;
        }
        while (node != null) {
            if (node.key == key) {
                return node;
            }
            node = node.htNext;
        }
        return null;
    }

    private void access(Node node) {
        if (node.prev == null) {
            rmLeastIfNeed();
            // append to tail
            tail.next = node;
            node.prev = tail;
            tail = node;
            return;
        }
        if (node == tail) {
            return;
        }
        // remove node from list
        Node prev = node.prev;
        Node next = node.next;
        prev.next = next;
        next.prev = prev;
        // append to tail
        node.prev = tail;
        tail.next = node;
        tail = node;
    }

    private void rmLeastIfNeed() {
        if (size > capacity) {
            // remove from list
            Node remove = head.next;
            Node next = remove.next;
            head.next = next;
            remove.next = null;
            remove.prev = null;
            if (next != null) {
                next.prev = head;
            }
            if (remove == tail){
                tail = head;
            }
            // remove from table
            rmFromTable(remove);
            size--;
        }

    }

    private void rmFromTable(Node node) {
        int index = index(node.key);
        Node slot = table[index];
        if (slot == node) {
            table[index] = node.htNext;
            return;
        }
        while (slot.htNext != null) {
            if (slot.htNext == node) {
                slot.htNext = slot.htNext.htNext;
                return;
            }
            slot = slot.htNext;
        }


    }

    private int index(int key) {
        return Math.abs(key) % capacity;
    }
}