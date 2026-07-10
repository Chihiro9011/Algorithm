package com.wy.A07_二叉树.LC114_二叉树展开为链表;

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
    public void flatten(TreeNode root) {
        root = spread(root);
    }

    private TreeNode spread(TreeNode node) {
        if (node == null)
            return null;
        TreeNode leftList = spread(node.left);
        TreeNode rightList = spread(node.right);
        if (leftList == null) {
            //中右连接
            node.right = rightList;
        } else {
            node.left = null;
            //中左连接
            node.right = leftList;
            //找到左的末尾
            while (leftList.right != null) {
                leftList = leftList.right;
            }
            //左右连接
            leftList.right = rightList;
        }
        return node;
    }
}

public class LC114 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(3),
                        new TreeNode(4)),
                new TreeNode(5,
                        null,
                        new TreeNode(6)));
        solution.flatten(root);
        TreeNode curr = root;
        while (curr != null) {
            System.out.print(curr.val);
            curr = curr.right;
        }
    }
}
