package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 300. 最长递增子序列
 * 思路：动态规划，dp[i] 表示以 nums[i] 结尾的最长递增子序列长度，初始化全为 1
 *
 * 输入：10,9,2,5,3,7,101,18
 * 输出：4
 */
public class LengthOfLIS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(lengthOfLIS(nums));
        sc.close();
    }

    public static int lengthOfLIS(int[] nums) {
        if (nums.length == 1) {
            return 1;
        }
        int[] dp = new int[nums.length]; // 表示以 nums[i] 为结尾的最长递增子序列
        Arrays.fill(dp, 1);
        int res = 0; // 记录数组的最长递增子序列，不一定是数组的最后一个元素

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
            res = Math.max(res, dp[i]);
        }
        return res;
    }
}
