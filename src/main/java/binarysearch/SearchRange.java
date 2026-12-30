package binarysearch;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 34. 在排序数组中查找元素的第一个和最后一个位置
 * 思路：两次左闭右开 lowerBound 二分，分别找 >= target 和 >= target+1 的首个位置
 *
 * 输入：
 * 5,7,7,8,8,10
 * 8
 * 输出：[3, 4]
 */
public class SearchRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int target = sc.nextInt();
        int[] nums;
        if (line.isEmpty()) {
            nums = new int[0];
        } else {
            String[] parts = line.split("[,\\s]+");
            nums = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                nums[i] = Integer.parseInt(parts[i]);
            }
        }
        System.out.println(Arrays.toString(searchRange(nums, target)));
        sc.close();
    }

    public static int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) {
            return new int[]{-1, -1};
        }
        int last = lowerBound(nums, target + 1) - 1;
        return new int[]{first, last};
    }

    private static int lowerBound(int[] nums, int target) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
