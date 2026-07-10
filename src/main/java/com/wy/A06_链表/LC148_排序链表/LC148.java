package com.wy.A06_链表.LC148_排序链表;

//复杂度nlogn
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
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        //1.找到中间节点并断开，head是一段，midNode是一段
        ListNode midNode = getMiddleNode(head);
        //2.递归直到两段链表中都满足：只有一个节点或者没有节点，此时两个链表都是有序的
        head = sortList(head);
        midNode = sortList(midNode);
        return mergeTwoLists(head, midNode);
    }

    private ListNode getMiddleNode(ListNode head) {
        ListNode slow = head, fast = head;
        //记录slow前的一个节点，从此处断开
        ListNode prev = head;
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        prev.next = null;
        return slow;
    }

    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if (l1 == null) {
            return l2;
        } else if (l2 == null) {
            return l1;
        }
        if (l1.val <= l2.val) {
            l1.next = mergeTwoLists(l1.next, l2);
            return l1;
        } else {
            l2.next = mergeTwoLists(l1, l2.next);
            return l2;
        }
    }
}

public class LC148 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode head = new ListNode(2, new ListNode(1, new ListNode(4, new ListNode(3))));
        ListNode newHead = solution.sortList(head);
        while (newHead != null) {
            System.out.print(newHead.val);
            newHead = newHead.next;
        }
    }
}
