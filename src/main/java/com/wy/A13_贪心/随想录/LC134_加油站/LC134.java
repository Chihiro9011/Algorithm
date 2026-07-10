package com.wy.A13_贪心.随想录.LC134_加油站;

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int sum = 0;
        for (int i = 0; i < gas.length; i++) {
            sum += gas[i] = cost[i];
        }
        if (sum < 0) return -1;
        //净油量大于等于0
        int startIndex = 0;
        int currGas = 0;
        for (int i = 0; i < gas.length; i++) {
            currGas += gas[i] - cost[i];
            if (currGas < 0) {
                //以[startIndex, i]之间的任何一个点作为起点，都迈不出i到i+1这一步，只能以i+1作为新的起点
                startIndex = i + 1;
                currGas = 0;
            }
        }
        //以最后的startIndex作为起点，一定能走完剩余部分，而且剩余部分的油量一定大于等于前半部分的亏损，才能保证净油量大于等于0
        return startIndex;
    }
}

public class LC134 {
    public static void main(String[] args) {

    }
}
