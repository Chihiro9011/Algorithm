package com.wy.A10_二分查找.LC04_两个排序数组的中位数;

//复杂度log(min(m, n))
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n = nums1.length + nums2.length;
        if (n % 2 == 1) {
            return findKthSmallest(nums1, nums2, (n + 1) / 2) * 1.0;
        } else {
            return (findKthSmallest(nums1, nums2, n / 2) + findKthSmallest(nums1, nums2, n / 2 + 1)) / 2.0;
        }
    }

    private int findKthSmallest(int[] a, int[] b, int k) {
        if (a.length > b.length) {
            int[] temp = a;
            a = b;
            b = temp;
        }
        int m = a.length, n = b.length;
        int iLeft = 0, iRight = Math.min(m, k) - 1;
        while (iLeft <= iRight) {
            int i = iLeft + (iRight - iLeft) / 2;
            int j = k - i - 2;
            //为什么只比较一侧
            int ai = i >= 0 ? a[i] : Integer.MIN_VALUE;
            int bj1 = j + 1 < n ? b[j + 1] : Integer.MAX_VALUE;
            //为什么只比较一组
            if (ai <= bj1) {
                iLeft = i + 1;
            } else {
                iRight = i - 1;
            }
        }
        int i = iLeft - 1;
        int j = k - i - 2;
        int ai = i >= 0 ? a[i] : Integer.MIN_VALUE;
        int bj = j >= 0 ? b[j] : Integer.MIN_VALUE;
        return Math.max(ai, bj);
    }
}

public class LC04 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums1 = {1, 2, 3};
        int[] nums2 = {4, 5, 6};
        System.out.println(solution.findMedianSortedArrays(nums1, nums2));
    }
}
