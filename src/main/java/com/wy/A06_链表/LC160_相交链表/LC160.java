package com.wy.A06_链表.LC160_相交链表;

//复杂度m+n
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
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int a = 0, b = 0;
        ListNode pa = headA, pb = headB;
        while (pa != null) {
            a++;
            pa = pa.next;
        }
        while (pb != null) {
            b++;
            pb = pb.next;
        }
        pa = headA;
        pb = headB;
        if (a > b) {
            for (int i = 0; i < a - b; i++) {
                pa = pa.next;
            }
        } else {
            for (int i = 0; i < b - a; i++) {
                pb = pb.next;
            }
        }
        while (pa != null) {
            if (pa == pb) {
                return pa;
            }
            pa = pa.next;
            pb = pb.next;
        }
        return null;
    }
}

public class LC160 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode node4 = new ListNode(4);
        ListNode node2 = new ListNode(2, node4);
        ListNode headA = new ListNode(1, new ListNode(9, new ListNode(1, node2)));
        ListNode headB = new ListNode(3, node2);
        System.out.println(solution.getIntersectionNode(headA, headB));
        System.out.println(node2);
    }
}
