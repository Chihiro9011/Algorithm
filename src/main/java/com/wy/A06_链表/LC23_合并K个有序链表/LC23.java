package com.wy.A06_链表.LC23_合并K个有序链表;

//复杂度Nlogk，递归的深度是logk，每一层需要合并的节点数量都是N
class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        return merge(lists, 0, lists.length - 1);
    }
    private ListNode merge(ListNode[] lists, int i, int j) {
        if (i == j) {
            return lists[i];
        }
        int m = i + (j - i) / 2;
        ListNode left = merge(lists, i, m);
        ListNode right = merge(lists, m + 1, j);
        return mergeTwoLists(left, right);
    }
    private ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        } else if (list2 == null) {
            return list1;
        }
        if (list1.val <= list2.val) {
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        } else {
            list2.next = mergeTwoLists(list1, list2.next);
            return list2;
        }
    }
}

public class LC23 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode[] lists = new ListNode[3];
        ListNode list1 = new ListNode(1, new ListNode(4, new ListNode(5)));
        ListNode list2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        ListNode list3 = new ListNode(2, new ListNode(6));
        lists[0] = list1;
        lists[1] = list2;
        lists[2] = list3;
        ListNode head = solution.mergeKLists(lists);
        while (head != null) {
            System.out.print(head.val);
            head = head.next;
        }
    }
}
