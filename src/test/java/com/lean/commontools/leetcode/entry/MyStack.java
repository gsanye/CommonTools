package com.lean.commontools.leetcode.entry;

import java.util.ArrayDeque;
import java.util.Queue;

class MyStack {
    private Queue<Integer> current  ;
    private Queue<Integer> backup   ;

    public MyStack() {
          current  = new ArrayDeque<>();
          backup  = new ArrayDeque<>();
    }
    
    public void push(int x) {
        backup.offer(x);
        while(!current.isEmpty()){
            backup.offer(current.poll());
        }
        Queue<Integer> tmp = backup;
        backup = current;
        current = tmp;
    }
    
    public int pop() {
        if (empty()){
            throw new IllegalStateException();
        }
        return current.poll();
    }
    
    public int top() {
        if (empty()){
            throw new IllegalStateException();
        }
        return current.peek();
    }
    
    public boolean empty() {
        return current.isEmpty();
    }
}