package com.wy.A06_链表.LC24_两两交换链表中的节点;

//复杂度n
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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(666, head);
        ListNode p1 = dummy;
        while (p1.next != null && p1.next.next != null) {
            ListNode p2 = p1.next;
            ListNode p3 = p2.next;
            p1.next = p3;
            p2.next = p3.next;
            p3.next = p2;
            p1 = p1.next.next;
        }
        return dummy.next;
    }
}

public class LC24 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4))));
        ListNode newHead = solution.swapPairs(head);
        while (newHead != null) {
            System.out.print(newHead.val);
            newHead = newHead.next;
        }
    }
}
