package array;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 189. 轮转数组
 * 思路：三次原地反转：整体反转 -> 反转前 k 个 -> 反转剩余部分，注意先对 k 取模
 *
 * 输入：
 * 1,2,3,4,5,6,7
 * 3
 * 输出：[5, 6, 7, 1, 2, 3, 4]
 */
public class RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int k = sc.nextInt();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        rotate(nums, k);
        System.out.println(Arrays.toString(nums));
        sc.close();
    }

    public static void rotate(int[] nums, int k) {
        if (nums == null || nums.length <= 1) {
            return;
        }
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            int tmp = nums[left];
            nums[left] = nums[right];
            nums[right] = tmp;
            left++;
            right--;
        }
    }
}
