package com.wy.A06_链表.LC02_两数相加;

//复杂度n，n是两个链表长度的最大值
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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(666);
        ListNode tail = dummy;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            if (l1 != null) {
                carry += l1.val;
                l1 = l1.next;
            }
            if (l2 != null) {
                carry += l2.val;
                l2 = l2.next;
            }
            tail.next = new ListNode(carry % 10);
            tail = tail.next;
            carry /= 10;
        }
        return dummy.next;
    }
}

public class LC02 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode l1 = new ListNode(4, new ListNode(3));
        ListNode l2 = new ListNode(6, new ListNode(6, new ListNode(4)));
        ListNode head = solution.addTwoNumbers(l1, l2);
        while (head != null) {
            System.out.print(head.val);
            head = head.next;
        }
    }
}
