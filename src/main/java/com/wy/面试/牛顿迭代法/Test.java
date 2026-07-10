package com.wy.面试.牛顿迭代法;

class Solution {
    public double sqrt(double c) {
        double err = 1e-10;
        double x = c;
        while (Math.abs(x - c / x) > err * x) {
            x = (x + c / x) / 2;
        }
        return x;
    }
}

public class Test {
    public static void main(String[] args) {
        Solution solution = new Solution();
        System.out.println(solution.sqrt(2));
    }
}
