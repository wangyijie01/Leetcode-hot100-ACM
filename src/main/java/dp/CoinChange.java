package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 322. 零钱兑换
 * 思路：完全背包求最小硬币数：外层遍历硬币、内层正序遍历金额，注意跳过不可达状态
 *
 * 输入：
 * 1,2,5
 * 11
 * 输出：3
 */
public class CoinChange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int amount = sc.nextInt();
        String[] parts = line.split("[,\\s]+");
        int[] coins = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            coins[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(coinChange(coins, amount));
        sc.close();
    }

    public static int coinChange(int[] coins, int amount) {
        if (amount == 0) {
            return 0;
        }
        // dp[j]：凑足总额为 j 所需钱币的最少个数
        int[] dp = new int[amount + 1];
        int max = Integer.MAX_VALUE;
        for (int i = 1; i < amount + 1; i++) {
            dp[i] = max;
        }
        dp[0] = 0;

        for (int i = 0; i < coins.length; i++) { // 遍历物品
            for (int j = coins[i]; j < amount + 1; j++) { // 遍历背包
                if (dp[j - coins[i]] != max) {
                    dp[j] = Math.min(dp[j], dp[j - coins[i]] + 1);
                }
            }
        }
        return dp[amount] == max ? -1 : dp[amount];
    }
}
