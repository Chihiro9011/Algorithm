package com.wy.A07_二叉树.LC230_BST第K小的元素;

import java.util.Deque;
import java.util.LinkedList;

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

class Solution1 {
    int ret;
    int k;

    public int kthSmallest(TreeNode root, int k) {
        this.k = k;
        traversal(root);
        return ret;
    }

    private void traversal(TreeNode root) {
        if (root == null)
            return;
        traversal(root.left);
        k--;
        if (k == 0) {
            ret = root.val;
        }
        traversal(root.right);
    }
}

class Solution2 {
    public int kthSmallest(TreeNode root, int k) {
        int ret = 0;
        Deque<TreeNode> stack = new LinkedList<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                curr = stack.pop();
                k--;
                if (k == 0) {
                    ret = curr.val;
                    break;
                }
                curr = curr.right;
            }
        }
        return ret;
    }
}

public class LC230 {
    public static void main(String[] args) {
        Solution1 solution1 = new Solution1();
        Solution2 solution2 = new Solution2();
        TreeNode root = new TreeNode(3,
                new TreeNode(1,
                        null,
                        new TreeNode(2)),
                new TreeNode(4));
        System.out.println(solution1.kthSmallest(root, 1));
        System.out.println(solution2.kthSmallest(root, 1));
    }
}
