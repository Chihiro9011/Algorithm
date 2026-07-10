package com.wy.A07_二叉树.随想录.LC617_合并二叉树;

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

//复杂度min(m, n)
class Solution {
    public TreeNode mergeTrees(TreeNode n1, TreeNode n2) {
        if (n1 == null && n2 == null) return null;
        if (n1 == null) return n2;
        if (n2 == null) return n1;
        TreeNode root = new TreeNode(n1.val + n2.val);
        root.left = mergeTrees(n1.left, n2.left);
        root.right = mergeTrees(n1.right, n2.right);
        return root;
    }
}

public class LC617 {
    public static void main(String[] args) {

    }
}
