package binarysearch;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 35. 搜索插入位置
 * 思路：左闭右开 [l, r) 标准二分模板，找到直接返回，否则 l 即为插入位置
 *
 * 输入：
 * 1,3,5,6
 * 5
 * 输出：2
 */
public class SearchInsert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int target = sc.nextInt();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(searchInsert(nums, target));
        sc.close();
    }

    public static int searchInsert(int[] nums, int target) {
        int l = 0;
        int r = nums.length;
        while (l < r) { // [l, r) 左闭右开
            int mid = (l + r) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }
}
