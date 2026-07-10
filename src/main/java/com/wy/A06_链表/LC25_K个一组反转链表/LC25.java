package com.wy.A06_链表.LC25_K个一组反转链表;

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
    public ListNode reverseKGroup(ListNode head, int k) {
        //统计链表节点数量
        int count = 0;
        ListNode curr = head;
        while (curr != null) {
            count++;
            curr = curr.next;
        }
        ListNode dummy = new ListNode(0, head);
        ListNode tail = dummy;
        ListNode n1 = head, o1 = head;
        for (; count >= k; count -= k) {
            //找新链表的头节点
            for (int i = 0; i < k; i++) {
                n1 = n1.next;
            }
            //反转K个节点
            for (int i = 0; i < k; i++) {
                ListNode o2 = o1.next;
                o1.next = n1;
                n1 = o1;
                o1 = o2;
            }
            //维护tail指针
            tail.next = n1;
            for (int i = 0; i < k; i++) {
                tail = tail.next;
            }
            //维护n1
            n1 = o1;
        }
        return dummy.next;
    }
}

public class LC25 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode newHead = solution.reverseKGroup(head, 2);
        while (newHead != null) {
            System.out.print(newHead.val);
            newHead = newHead.next;
        }
    }
}
