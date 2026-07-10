package com.wy.A07_二叉树.随想录.LC701_BST的插入操作;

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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode parent = null;
        TreeNode curr = root;
        while (curr != null) {
            parent = curr;
            if (curr.val > val) curr = curr.left;
            else curr = curr.right;
        }
        if (parent.val > val) parent.left = new TreeNode(val);
        else parent.right = new TreeNode(val);
        return root;
    }
}

public class LC701 {
    public static void main(String[] args) {

    }
}
