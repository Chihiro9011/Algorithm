package com.wy.面试.Rand7实现Rand10;

import java.util.Random;

class Solution {
    //1-7
    private int rand7() {
        Random random = new Random();
        return random.nextInt(7) + 1;
    }
    //1-10
    public int rand10() {
        int value = (rand7() - 1) * 7 + rand7() - 1;
        while (!(value >= 1 && value <= 40)) {
            value = (rand7() - 1) * 7 + rand7() - 1;;
        }
        return value % 10 + 1;
    }
}

public class Test {
    public static void main(String[] args) {
        Solution solution = new Solution();
        for (int i = 0; i < 20; i++) {
            System.out.println(solution.rand10());
        }
    }
}
