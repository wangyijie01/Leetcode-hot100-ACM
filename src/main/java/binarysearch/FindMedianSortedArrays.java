package binarysearch;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 4. 寻找两个正序数组的中位数
 * 思路：转化为求两有序数组的第 k 小元素，每次比较第 k/2 个位置排除掉较小的一半，时间 O(log(m+n))
 *
 * 输入：
 * 1,3
 * 2
 * 输出：2.0
 */
public class FindMedianSortedArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String l1 = sc.hasNextLine() ? sc.nextLine().trim() : "";
        String l2 = sc.hasNextLine() ? sc.nextLine().trim() : "";
        int[] nums1 = parseArray(l1);
        int[] nums2 = parseArray(l2);
        System.out.println(findMedianSortedArrays(nums1, nums2));
        sc.close();
    }

    private static int[] parseArray(String line) {
        if (line.isEmpty()) {
            return new int[0];
        }
        String[] parts = line.split("[,\\s]+");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }
        return arr;
    }

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int length1 = nums1.length, length2 = nums2.length;
        int totalLength = length1 + length2;
        if (totalLength % 2 == 1) {
            int midIndex = totalLength / 2;
            return getKthElement(nums1, nums2, midIndex + 1);
        } else {
            int midIndex1 = totalLength / 2 - 1, midIndex2 = totalLength / 2;
            return (getKthElement(nums1, nums2, midIndex1 + 1) + getKthElement(nums1, nums2, midIndex2 + 1)) / 2.0;
        }
    }

    private static int getKthElement(int[] nums1, int[] nums2, int k) {
        int length1 = nums1.length, length2 = nums2.length;
        int index1 = 0, index2 = 0;

        while (true) {
            if (index1 == length1) {
                return nums2[index2 + k - 1];
            }
            if (index2 == length2) {
                return nums1[index1 + k - 1];
            }
            if (k == 1) {
                return Math.min(nums1[index1], nums2[index2]);
            }

            int half = k / 2;
            int newIndex1 = Math.min(index1 + half, length1) - 1;
            int newIndex2 = Math.min(index2 + half, length2) - 1;
            int pivot1 = nums1[newIndex1], pivot2 = nums2[newIndex2];
            if (pivot1 <= pivot2) {
                k -= (newIndex1 - index1 + 1);
                index1 = newIndex1 + 1;
            } else {
                k -= (newIndex2 - index2 + 1);
                index2 = newIndex2 + 1;
            }
        }
    }
}
