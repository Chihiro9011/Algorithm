package com.wy.A11_栈.LC20_有效的括号;

import java.util.Deque;
import java.util.LinkedList;

//复杂度n
class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new LinkedList<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(')
                stack.push(')');
            else if (ch == '[')
                stack.push(']');
            else if (ch == '{')
                stack.push('}');
            else {
                if (stack.isEmpty() || ch != stack.pop())
                    return false;
            }
        }
        //如果有效最后栈应该是空的，此处避免(((
        return stack.isEmpty();
    }
}

public class LC20 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s1 = "((}}";
        String s2 = "))";
        System.out.println(solution.isValid(s1));
        System.out.println(solution.isValid(s2));

    }
}
