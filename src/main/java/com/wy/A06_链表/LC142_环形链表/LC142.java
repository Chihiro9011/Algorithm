package com.wy.A06_链表.LC142_环形链表;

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
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }
}

public class LC142 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode node4 = new ListNode(4);
        ListNode node2 = new ListNode(2, new ListNode(0, node4));
        node4.next = node2;
        ListNode head = new ListNode(3, node2);
        System.out.println(solution.detectCycle(head).val);
    }
}
