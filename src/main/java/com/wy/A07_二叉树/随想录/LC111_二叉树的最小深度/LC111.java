package com.wy.A07_二叉树.随想录.LC111_二叉树的最小深度;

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
    public int minDepth(TreeNode root) {
        return getDepth(root);
    }

    private int getDepth(TreeNode node) {
        if (node == null) return 0;
        if (node.left == null) return getDepth(node.right) + 1;
        if (node.right == null) return getDepth(node.left) + 1;
        return Math.min(getDepth(node.right), getDepth(node.left)) + 1;

    }
}

public class LC111 {
    public static void main(String[] args) {

    }
}
