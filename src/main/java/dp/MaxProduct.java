package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 152. 乘积最大子数组
 * 思路：动态规划，同时维护以 i 结尾的最小乘积 dp[i][0] 和最大乘积 dp[i][1]，遇到负数会翻转大小关系
 *
 * 输入：2,3,-2,4
 * 输出：6
 */
public class MaxProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(maxProduct(nums));
        sc.close();
    }

    public static int maxProduct(int[] nums) {
        int len = nums.length;
        int[][] dp = new int[len][2];
        dp[0][0] = nums[0]; // 存以 i 为结尾的连续子数组的最小值
        dp[0][1] = nums[0]; // 最大
        int res = dp[0][1];

        for (int i = 1; i < len; i++) {
            if (nums[i] >= 0) { // 正数
                dp[i][0] = Math.min(nums[i], dp[i - 1][0] * nums[i]);
                dp[i][1] = Math.max(nums[i], dp[i - 1][1] * nums[i]);
            } else { // 负数
                dp[i][0] = Math.min(nums[i], dp[i - 1][1] * nums[i]);
                dp[i][1] = Math.max(nums[i], dp[i - 1][0] * nums[i]);
            }
            res = Math.max(res, dp[i][1]);
        }
        return res;
    }
}
