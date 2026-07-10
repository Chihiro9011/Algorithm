package com.wy.面试.LRU_TTL;

import java.util.HashMap;
import java.util.Map;

class LRUCacheTTL {
    private final int capacity;
    private static class ListNode {
        int key, value;
        long expireTime;
        ListNode prev, next;
        ListNode(int key, int value, long expireTime) {
            this.key = key;
            this.value = value;
            this.expireTime = expireTime;
        }
    }
    private final ListNode dummy = new ListNode(0, 0, 0);
    private final Map<Integer, ListNode> map = new HashMap<>();

    LRUCacheTTL(int capacity) {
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
            //检查是否过期（惰性删除）
            if (System.currentTimeMillis() > node.expireTime) {
                map.remove(key);
                remove(node);
                return null;
            }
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
    public void put(int key, int value, long timeoutMillis) {
        long expireTime = System.currentTimeMillis() + timeoutMillis;
        ListNode node = getNode(key);
        if (node == null) {
            node = new ListNode(key, value, expireTime);
            map.put(key, node);
            addFirst(node);
            if (map.size() > capacity) {
                map.remove(dummy.prev.key);
                remove(dummy.prev);
            }
        } else {
            node.value = value;
            node.expireTime = expireTime;
        }
    }
}

