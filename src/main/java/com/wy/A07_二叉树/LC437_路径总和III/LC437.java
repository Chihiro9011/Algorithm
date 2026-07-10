package com.wy.A07_二叉树.LC437_路径总和III;

import java.util.HashMap;
import java.util.Map;

//复杂度n
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode() {
    }

}

class Solution {
    int ret = 0;
    int targetSum;
    int prefixSum = 0;//记录根节点到每个节点的路径和
    Map<Integer, Integer> map = new HashMap<>();//记录每个路径和出现的次数

    public int pathSum(TreeNode root, int targetSum) {
        map.put(0, 1);
        this.targetSum = targetSum;
        backtracking(root);
        return ret;
    }

    private void backtracking(TreeNode node) {
        if (node == null) {
            return;
        }
        prefixSum += node.val;
        ret += map.getOrDefault(prefixSum - targetSum, 0);
        map.compute(prefixSum, (k, v) -> v == null ? 1 : v + 1);
        backtracking(node.left);
        backtracking(node.right);
        map.compute(prefixSum, (k, v) -> v - 1);
        prefixSum -= node.val;
    }
}

public class LC437 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(10,
                new TreeNode(5,
                        new TreeNode(3,
                                new TreeNode(3),
                                new TreeNode(2)),
                        new TreeNode(2,
                                null,
                                new TreeNode(1))),
                new TreeNode(-3,
                        null,
                        new TreeNode(11)));
        int targetSum = 8;
        System.out.println(solution.pathSum(root, targetSum));
    }
}
