package com.wy.A07_二叉树.随想录.LC110_平衡二叉树;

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
    public boolean isBalanced(TreeNode root) {
        return judgeOrGetHeight(root) != -1;
    }
    private int judgeOrGetHeight(TreeNode node) {
        if (node == null) return 0;
        int left = judgeOrGetHeight(node.left);
        if (left == -1) return -1;
        int right = judgeOrGetHeight(node.right);
        if (right == -1) return -1;
        if (Math.abs(left - right) > 1) return -1;
        else return Math.max(left, right) + 1;
    }
}

public class LC110 {
    public static void main(String[] args) {

    }
}
