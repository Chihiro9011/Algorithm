package com.wy.A11_栈.随想录.LC150_逆波兰表达式求值;

import java.util.Deque;
import java.util.LinkedList;

//复杂度n
class Solution {
    public int evalRPN(String[] tokens) {
        Deque<Integer> stack = new LinkedList<>();
        for (String s : tokens) {
            if ("+".equals(s)) {
                int temp2 = stack.pop();
                int temp1 = stack.pop();
                stack.push(temp1 + temp2);
            } else if ("-".equals(s)) {
                int temp2 = stack.pop();
                int temp1 = stack.pop();
                stack.push(temp1 - temp2);
            } else if ("*".equals(s)) {
                int temp2 = stack.pop();
                int temp1 = stack.pop();
                stack.push(temp1 * temp2);
            } else if ("/".equals(s)) {
                int temp2 = stack.pop();
                int temp1 = stack.pop();
                stack.push(temp1 / temp2);
            } else {
                stack.push(Integer.parseInt(s));
            }
        }
        return stack.pop();
    }
}

public class LC150 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String[] tokens = {"2", "1", "-", "5", "+"};
        System.out.println(solution.evalRPN(tokens));
    }
}
