package com.wy.A07_二叉树.随想录.LC235_BST的最近公共祖先;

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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;
        while (true) {
            if (curr.val > Math.max(p.val, q.val)) {
                curr = curr.left;
            } else if (curr.val < Math.min(p.val, q.val)) {
                curr = curr.right;
            } else {
                break;
            }
        }
        return curr;
    }
}

public class LC235 {
    public static void main(String[] args) {

    }
}
