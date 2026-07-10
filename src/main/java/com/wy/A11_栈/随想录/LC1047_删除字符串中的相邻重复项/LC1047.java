package com.wy.A11_栈.随想录.LC1047_删除字符串中的相邻重复项;

import java.util.Deque;
import java.util.LinkedList;

//复杂度n
class Solution {
    public String removeDuplicates(String s) {
        Deque<Character> deque = new LinkedList<>();
        for (char ch : s.toCharArray()) {
            if (!deque.isEmpty() && ch == deque.peekLast()) {
                deque.pollLast();
            } else {
                deque.offerLast(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!deque.isEmpty()) {
            sb.append(deque.pollFirst());
        }
        return sb.toString();
    }
}

public class LC1047 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "abbaca";
        System.out.println(solution.removeDuplicates(s));
    }
}
