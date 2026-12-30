package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 62. 不同路径
 * 思路：二维 DP，第一行和第一列路径数均为 1，其余位置 dp[i][j] = dp[i-1][j] + dp[i][j-1]
 *
 * 输入：3 7
 * 输出：28
 */
public class UniquePaths {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        System.out.println(uniquePaths(m, n));
        sc.close();
    }

    public static int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) { // 初始化第一列
            dp[i][0] = 1;
        }
        for (int j = 0; j < n; j++) { // 初始化第一行
            dp[0][j] = 1;
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = dp[i - 1][j] + dp[i][j - 1]; // 从左边走 + 从上面走
            }
        }
        return dp[m - 1][n - 1];
    }
}
