package com.lean.commontools.leetcode.sort;

public class MyHashMap {
    private volatile KVPair[] table;
    private int size;
    private int capacity;
    private double loadFactor;

    public MyHashMap() {
        capacity = 16;
        table = new KVPair[capacity];
        loadFactor = 0.75;
        size = 0;
    }

    public void put(int key, int value) {
        KVPair kvPair = findKVPair(key);
        if (kvPair != null) {
            kvPair.setValue(value);
            return;
        }
        int index = index(key);
        KVPair newPair = new KVPair(key, value);
        newPair.setNext(table[index]);
        table[index] = newPair;
        size++;
        resize();
    }


    public int get(int key) {
        KVPair kvPair = findKVPair(key);
        if (kvPair != null) {

            return kvPair.getValue();
        }
        return -1;
    }

    public void remove(int key) {
        int index = index(key);
        KVPair pair = table[index];
        if (pair == null) {
            return;
        }
        KVPair prev = null;
        while (pair != null) {
            if (pair.getKey() == key) {
                if (prev != null) {
                    prev.setNext(pair.getNext());
                } else {
                    table[index] = pair.getNext();
                }
            }
            prev = pair;
            pair = pair.getNext();
        }
    }

    public static class KVPair {

        private int key;
        private int value;
        private KVPair next;

        public KVPair(int key, int value) {
            this.key = key;
            this.value = value;
        }

        public void setKey(int key) {
            this.key = key;
        }

        public void setValue(int value) {
            this.value = value;
        }

        public int getKey() {
            return key;
        }

        public int getValue() {
            return value;
        }

        public KVPair getNext() {
            return next;
        }

        public void setNext(KVPair next) {
            this.next = next;
        }
    }

    private KVPair findKVPair(int key) {
        int index = index(key);
        KVPair pair = table[index];
        if (pair == null) {
            return null;
        }
        while (pair != null) {
            if (pair.getKey() == key) {
                return pair;
            }
            pair = pair.getNext();
        }
        return null;
    }

    private void resize() {
        if (size / capacity < loadFactor) {
            return;
        }
        KVPair[] oldTable = table;
        capacity *= 2;
        table = new KVPair[capacity];
        for (int i = 0; i < oldTable.length; i++) {
            KVPair kvPair = oldTable[i];
            KVPair next = null;
            while (kvPair != null) {
                int index = index(kvPair.getKey());
                KVPair newIndexPair = table[index];
                next = kvPair.getNext();
                kvPair.setNext(newIndexPair);
                table[index] = kvPair;
                kvPair = next;
            }
        }
    }

    private int hash(int key) {
        return Math.abs(key);
    }

    private int index(int key) {
        return hash(key) % capacity;
    }
}
