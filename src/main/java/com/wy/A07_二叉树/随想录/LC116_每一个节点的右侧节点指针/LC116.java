package com.wy.A07_二叉树.随想录.LC116_每一个节点的右侧节点指针;

import java.util.Deque;
import java.util.LinkedList;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode next;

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
    public TreeNode connect(TreeNode root) {
        Deque<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            //先弹出来一个
            TreeNode n1 = queue.poll();
            if (n1.left != null) queue.offer(n1.left);
            if (n1.right != null) queue.offer(n1.right);
            //再弹其它的
            for (int i = 1; i < levelSize; i++) {
                TreeNode n2 = queue.poll();
                n1.next = n2;
                n1 = n2;
                if (n2.left != null) queue.offer(n2.left);
                if (n2.right != null) queue.offer(n2.right);
            }
        }
        return root;
    }
}

public class LC116 {
    public static void main(String[] args) {

    }
}
