package binarysearch;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 33. 搜索旋转排序数组
 * 思路：先套 153 题找最小值下标 minIndex，再判断 target 在左半段还是右半段做二分
 *
 * 输入：
 * 4,5,6,7,0,1,2
 * 0
 * 输出：4
 */
public class SearchRotated {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int target = sc.nextInt();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(search(nums, target));
        sc.close();
    }

    public static int search(int[] nums, int target) {
        int minIndex = findMin(nums);
        if (minIndex == 0) { // 表示没有旋转
            return lowBound(nums, 0, nums.length, target);
        }
        if (target < nums[0]) { // 在第二段
            return lowBound(nums, minIndex, nums.length, target);
        } else { // 在第一段
            return lowBound(nums, 0, minIndex, target);
        }
    }

    // 寻找旋转排序数组中的最小值下标
    private static int findMin(int[] nums) {
        int l = 0;
        int r = nums.length;
        while (l < r) {
            int mid = (l + r) >> 1;
            if (nums[mid] >= nums[0]) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l == nums.length ? 0 : l;
    }

    // 寻找 [l, r) 数字等于 target 的下标，没有返回 -1
    private static int lowBound(int[] nums, int l, int r, int target) {
        while (l < r) { // [l, r) 左闭右开
            int mid = (l + r) >> 1;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return -1;
    }
}
