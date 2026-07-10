package com.wy.A06_链表.LC138_随机链表的复制;

//复杂度n
class ListNode {
    int val;
    ListNode next;
    ListNode random;

    public ListNode(int val, ListNode next, ListNode random) {
        this.val = val;
        this.next = next;
        this.random = random;
    }

    public ListNode(int val, ListNode next) {
        this.next = next;
        this.val = val;
    }

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode() {
    }
}

class Solution {
    public ListNode copyRandomList(ListNode head) {
        //构造交替链表：765->776655，遍历的是原链表节点
        ListNode curr = head;
        while (curr != null) {
            curr.next = new ListNode(curr.val, curr.next);
            curr = curr.next.next;
        }
        //根据平行关系设置random，遍历的是原链表节点
        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }
        //分离两个链表
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        curr = head;
        while (curr != null) {
            tail.next = curr.next;
            tail = tail.next;
            curr.next = curr.next.next;
            curr = curr.next;
        }
        return dummy.next;
    }
}

public class LC138 {
    public static void main(String[] args) {
        Solution solution = new Solution();
    }
}
