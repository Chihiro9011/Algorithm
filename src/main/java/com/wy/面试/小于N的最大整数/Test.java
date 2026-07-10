package com.wy.面试.小于N的最大整数;

import java.util.Arrays;

class Solution {
    StringBuilder path = new StringBuilder();

    public int lessNMaxInteger(int[] nums, int n) {
        Arrays.sort(nums);
        if (backtracking(nums, String.valueOf(n).toCharArray(), 0)) {   //先找和N位数相同的
            return Integer.parseInt(path.toString());
        } else {    //找不到，返回比N少一位的nums的最大值构造的数
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < String.valueOf(n).length() - 1; i++) {
                sb.append(nums[nums.length - 1]);
            }
            return sb.isEmpty() ? -1 : Integer.parseInt(sb.toString());
        }
    }

    //回溯函数的意义：能否用nums中的数，构造一个和n相同位数，但小于n的最大整数
    private boolean backtracking(int[] nums, char[] target, int idx) {
        //能走到这里说明构造结果等于n，认为无法构造
        if (idx == target.length) return false;
        //当前位的最大值
        int currMax = target[idx] - '0';
        //倒序遍历可以剪枝
        for (int i = nums.length - 1; i >= 0; i--) {
            //当前位的最大值只能是currMax，不符合条件
            if (nums[i] > currMax) continue;
            //构造的数，第一位不能是0
            if (idx == 0 && nums[i] == 0) continue;
            //分为两种，nums[i] == currMax 和 nums[i] < currMax
            int len = path.length();
            path.append(nums[i]);
            if (nums[i] == currMax) {   //等于就继续构造下一位
                if (backtracking(nums, target, idx + 1)) return true;
            } else {    //一旦当前位小于currMax，则后续可以直接补nums的最大值
                while (path.length() < target.length) {
                    path.append(nums[nums.length - 1]);
                }
                return true;
            }
            path.setLength(len);
        }
        return false;
    }
}

public class Test {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int n = 100;
        int[] nums = {0, 9};
        System.out.println(solution.lessNMaxInteger(nums, n));
    }
}
