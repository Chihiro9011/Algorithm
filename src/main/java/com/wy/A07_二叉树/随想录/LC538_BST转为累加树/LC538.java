package com.wy.A07_二叉树.随想录.LC538_BST转为累加树;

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
    int post = 0;

    public TreeNode convertBST(TreeNode root) {
        traversal(root);
        return root;
    }

    private void traversal(TreeNode node) {
        if (node == null) return;
        traversal(node.right);
        node.val += post;
        post = node.val;
        traversal(node.left);
    }
}

public class LC538 {
    public static void main(String[] args) {

    }
}
