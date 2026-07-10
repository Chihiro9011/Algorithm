package com.wy.A12_堆.LC347_前K个高频元素;

import java.util.*;

//堆排序，复杂度nlogk
class Solution1 {
    public int[] topKFrequent(int[] nums, int k) {
        //统计出现频率
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.compute(num, (key, value) -> value == null ? 1 : value + 1);
        }
        //堆排序
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(k, (o1, o2) -> o1.getValue() - o2.getValue());
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (minHeap.size() < k) {
                minHeap.offer(entry);
            } else {
                if (entry.getValue() > minHeap.peek().getValue()) {
                    minHeap.poll();
                    minHeap.offer(entry);
                }
            }
        }
        //结果
        int[] ret = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            ret[i] = minHeap.poll().getKey();
        }
        return ret;
    }
}

//桶排序，复杂度n
class Solution2 {
    public int[] topKFrequent(int[] nums, int k) {
        //统计出现频率
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.compute(num, (key, value) -> value == null ? 1 : value + 1);
        }
        //桶排序
        List<Integer>[] buckets = new ArrayList[nums.length + 1];
        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new ArrayList<>();
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            buckets[entry.getValue()].add(entry.getKey());
        }
        //结果
        int[] ret = new int[k];
        int cnt = 0;
        for (int i = nums.length; i >= 0; i--) {
            if (!buckets[i].isEmpty()) {
                for (Integer num : buckets[i]) {
                    ret[cnt] = num;
                    cnt++;
                }
                if (cnt == k)
                    break;
            }
        }
        return ret;
    }
}

public class LC347 {
    public static void main(String[] args) {
        Solution2 solution2 = new Solution2();
        int[] nums = {1, 2, 1, 2, 1, 2, 3, 3, 2};
        int k = 2;
        System.out.println(Arrays.toString(solution2.topKFrequent(nums, k)));
    }
}
