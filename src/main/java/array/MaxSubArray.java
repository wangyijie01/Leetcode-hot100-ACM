package array;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 53. 最大子数组和
 * 思路：动态规划，dp[i] 表示以 nums[i] 结尾的最大连续子数组和，转移方程 dp[i] = max(dp[i-1] + nums[i], nums[i])
 *
 * 输入：-2,1,-3,4,-1,2,1,-5,4
 * 输出：6
 */
public class MaxSubArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(maxSubArray(nums));
        sc.close();
    }

    public static int maxSubArray(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = nums[0]; // 初始化
        int max = dp[0]; // 记录最大子数组和
        for (int i = 1; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1] + nums[i], nums[i]);
            max = Math.max(max, dp[i]);
        }
        return max;
    }
}
