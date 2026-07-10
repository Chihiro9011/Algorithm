package com.wy.A08_图论.LC207_课程表;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

//复杂度E+V，E是边的数量，V是节点的数量
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        for (int[] pre : prerequisites) {
            inDegree[pre[0]]++;
        }
        Deque<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0)
                queue.offer(i);
        }
        List<Integer> ret = new ArrayList<>();
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            ret.add(curr);
            for (int[] pre : prerequisites) {
                if (pre[1] == curr) {
                    inDegree[pre[0]]--;
                    if (inDegree[pre[0]] == 0) {
                        queue.offer(pre[0]);
                    }
                }
            }
        }
        return ret.size() == numCourses;
    }
}

public class LC207 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int numCourses = 2;
        int[][] pre = {{1, 0}};
        System.out.println(solution.canFinish(numCourses, pre));
    }
}
