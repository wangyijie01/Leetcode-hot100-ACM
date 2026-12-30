package binarysearch;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 153. 寻找旋转排序数组中的最小值
 * 思路：左闭右开 [l, r) 二分找旋转点：前半段满足 >= nums[0]，后半段 < nums[0]
 *
 * 输入：3,4,5,1,2
 * 输出：1
 */
public class FindMin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(findMin(nums));
        sc.close();
    }

    public static int findMin(int[] nums) {
        int l = 0;
        int r = nums.length;
        while (l < r) { // [l, r) 左闭右开
            int mid = (l + r) / 2;
            if (nums[mid] >= nums[0]) { // mid 在前半段，更新 l
                l = mid + 1;
            } else { // mid 在后半段，更新 r
                r = mid;
            }
        }
        return l == nums.length ? nums[0] : nums[l];
    }
}
