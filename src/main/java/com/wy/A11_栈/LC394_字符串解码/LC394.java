package com.wy.A11_栈.LC394_字符串解码;

import java.util.Deque;
import java.util.LinkedList;

//复杂度n
//以 abc32[cd] 为例
class Solution {
    public String decodeString(String s) {
        Deque<Integer> numStack = new LinkedList<>();
        Deque<StringBuilder> strStack = new LinkedList<>();
        int multi = 0;
        StringBuilder curr = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                curr.append(ch);
            } else if (ch >= '0' && ch <= '9') {
                multi = multi * 10 + ch - '0';
            } else if (ch == '[') {
                numStack.push(multi);
                strStack.push(curr);
                multi = 0;
                curr = new StringBuilder();
            } else {
                int k = numStack.pop();
                StringBuilder temp = strStack.pop();
                for (int i = 0; i < k; i++) {
                    temp.append(curr);
                }
                curr = temp;
            }
        }
        return curr.toString();
    }
}

public class LC394 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        String s = "abc32[cd]";
        System.out.println(solution.decodeString(s));
    }
}
