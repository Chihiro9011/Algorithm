package com.wy.A07_二叉树.随想录.LC112_路径总和;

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

//复杂度n
class Solution {
    int prefixSum = 0;
    int targetSum;
    boolean ret = false;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        this.targetSum = targetSum;
        backtracking(root);
        return ret;
    }
    private void backtracking(TreeNode node) {
        if (node == null) {
            return;
        }
        prefixSum += node.val;
        if (prefixSum == targetSum && node.left == null && node.right == null) {
            ret = true;
        }
        backtracking(node.left);
        backtracking(node.right);
        prefixSum -= node.val;
    }
}

public class LC112 {
    public static void main(String[] args) {

    }
}
