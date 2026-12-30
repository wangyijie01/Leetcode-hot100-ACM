package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 64. 最小路径和
 * 思路：二维 DP，先初始化第一行和第一列累加和，再由上方和左方取最小值转移
 *
 * 输入：
 * 3 3
 * 1 3 1
 * 1 5 1
 * 4 2 1
 * 输出：7
 */
public class MinPathSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        System.out.println(minPathSum(grid));
        sc.close();
    }

    public static int minPathSum(int[][] grid) {
        int m = grid.length; // 行
        int n = grid[0].length; // 列
        int[][] dp = new int[m][n];

        dp[0][0] = grid[0][0];
        for (int i = 1; i < m; i++) { // 初始化第一列
            dp[i][0] = grid[i][0] + dp[i - 1][0];
        }
        for (int j = 1; j < n; j++) { // 初始化第一行
            dp[0][j] = grid[0][j] + dp[0][j - 1];
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
            }
        }
        return dp[m - 1][n - 1];
    }
}
