package com.wy.A06_链表.LC146_LRU缓存;

import java.util.HashMap;
import java.util.Map;

class LRUCache {
    private final int capacity;
    private static class ListNode {
        int key, value;
        ListNode prev, next;
        ListNode(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    private final ListNode dummy = new ListNode(0, 0);
    private final Map<Integer, ListNode> map = new HashMap<>();

    LRUCache(int capacity) {
        this.capacity = capacity;
        dummy.prev = dummy;
        dummy.next = dummy;
    }

    //三个底层方法remove+addFirst+getNode
    private void remove(ListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    private void addFirst(ListNode node) {
        node.prev = dummy;
        node.next = dummy.next;
        node.prev.next = node;
        node.next.prev = node;
    }
    private ListNode getNode(int key) {
        ListNode node = map.get(key);
        if (node != null) {
            remove(node);
            addFirst(node);
        }
        return node;
    }

    //两个接口方法
    public int get(int key) {
        ListNode node = getNode(key);
        return node == null ? -1 : node.value;
    }
    public void put(int key, int value) {
        ListNode node = getNode(key);
        if (node == null) {
            node = new ListNode(key, value);
            map.put(key, node);
            addFirst(node);
            if (map.size() > capacity) {
                map.remove(dummy.prev.key);
                remove(dummy.prev);
            }
        } else {
            node.value = value;
        }
    }
}

public class LC146 {
    public static void main(String[] args) {
        LRUCache lRUCache = new LRUCache(2);
        lRUCache.put(1, 1); // 缓存是 {1=1}
        lRUCache.put(2, 2); // 缓存是 {1=1, 2=2}
        System.out.println(lRUCache.get(1));    // 返回 1
        lRUCache.put(3, 3); // 该操作会使得关键字 2 作废，缓存是 {1=1, 3=3}
        System.out.println(lRUCache.get(2));    // 返回 -1 (未找到)
        lRUCache.put(4, 4); // 该操作会使得关键字 1 作废，缓存是 {3=3, 4=4}
        System.out.println(lRUCache.get(1));    // 返回 -1 (未找到)
        System.out.println(lRUCache.get(3));    // 返回 3
        System.out.println(lRUCache.get(4));    // 返回 4
    }
}
