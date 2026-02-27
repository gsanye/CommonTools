package com.lean.commontools.leetcode.entry;

class MyCircularQueue {
    public static void main(String[] args) {
        MyCircularQueue queue = new MyCircularQueue(3);
        queue.enQueue(1);
        queue.enQueue(1);
        queue.enQueue(1);
    }

    private int[] array;
    private int head = 0;
    private int tail = 0;
    private int size;

    public MyCircularQueue(int k) {
        size = k + 1;
        array = new int[size];
    }

    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        array[tail] = value;
        tail = (tail + 1) % size;
        return true;
    }

    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        head = (head + 1) % size;
        return true;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }
        return array[head];
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }
        if (tail == 0) {
            return array[size - 1];
        }
        return array[tail - 1];
    }

    public boolean isEmpty() {
        return head == tail;
    }

    public boolean isFull() {
        return (tail + 1) % size == head;
    }
}