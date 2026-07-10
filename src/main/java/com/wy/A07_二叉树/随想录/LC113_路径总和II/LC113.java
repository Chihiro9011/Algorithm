package com.wy.A07_二叉树.随想录.LC113_路径总和II;

import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    public TreeNode(TreeNode left, TreeNode right, int val) {
        this.left = left;
        this.right = right;
        this.val = val;
    }

    public TreeNode(int val) {
        this.val = val;
    }
}

//标准回溯
class Solution {
    List<List<Integer>> ret = new ArrayList<>();
    List<Integer> path = new ArrayList<>();
    int prefixSum = 0;
    int targetSum;
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        this.targetSum = targetSum;
        backtracking(root);
        return ret;
    }
    private void backtracking(TreeNode node) {
        if (node == null) {
            return;
        }
        prefixSum += node.val;
        path.add(node.val);
        if (prefixSum == targetSum && node.left == null && node.right == null) {
            ret.add(new ArrayList<>(path));
        }
        backtracking(node.left);
        backtracking(node.right);
        prefixSum -= node.val;
        path.removeLast();
    }
}

public class LC113 {
    public static void main(String[] args) {

    }
}
