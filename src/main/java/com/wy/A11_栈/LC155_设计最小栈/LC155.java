package com.wy.A11_栈.LC155_设计最小栈;

import java.util.Deque;
import java.util.LinkedList;

class MinStack {
    Deque<Integer> stack1;
    Deque<Integer> stack2;

    public MinStack() {
        stack1 = new LinkedList<>();
        stack2 = new LinkedList<>();
    }

    public void push(int val) {
        stack1.push(val);
        if (stack2.isEmpty() || val <= stack2.peek())
            stack2.push(val);
    }

    public void pop() {
        int temp = stack1.pop();
        if (temp == stack2.peek())
            stack2.pop();
    }

    public int top() {
        return stack1.peek();
    }

    public int getMin() {
        return stack2.peek();
    }
}

public class LC155 {
    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin());   //返回 -3
        minStack.pop();
        System.out.println(minStack.top());      //返回 0
        System.out.println(minStack.getMin());   //返回 -2
    }
}
