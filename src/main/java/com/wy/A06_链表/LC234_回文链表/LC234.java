package com.wy.A06_链表.LC234_回文链表;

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
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head, fast = head;
        ListNode n1 = null, o1 = head;
        while (fast != null && fast.next != null) {
            //快慢指针移动
            slow = slow.next;
            fast = fast.next.next;
            //移动时顺便链表反转
            o1.next = n1;
            n1 = o1;
            o1 = slow;
        }
        if (fast != null) {//奇数个节点
            slow = slow.next;
        }
        while (slow != null) {
            if (slow.val != n1.val) {
                return false;
            }
            slow = slow.next;
            n1 = n1.next;
        }
        return true;
    }
}

public class LC234 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode head1 = new ListNode(1, new ListNode(2, new ListNode(5, new ListNode(1))));
        System.out.println(solution.isPalindrome(head1));
        ListNode head2 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(2, new ListNode(1)))));
        System.out.println(solution.isPalindrome(head2));
    }
}
