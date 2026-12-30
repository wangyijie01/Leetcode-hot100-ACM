package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 72. 编辑距离
 * 思路：二维 DP，dp[i][j] 表示 word1 前 i 个字符变到 word2 前 j 个字符的最少操作数（插/删/换）
 *
 * 输入：
 * horse
 * ros
 * 输出：3
 */
public class MinDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word1 = sc.hasNextLine() ? sc.nextLine().trim() : "";
        String word2 = sc.hasNextLine() ? sc.nextLine().trim() : "";
        System.out.println(minDistance(word1, word2));
        sc.close();
    }

    public static int minDistance(String word1, String word2) {
        int l1 = word1.length();
        int l2 = word2.length();

        int[][] dp = new int[l1 + 1][l2 + 1];
        for (int i = 0; i < l1 + 1; i++) {
            dp[i][0] = i;
        }
        for (int j = 0; j < l2 + 1; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i < l1 + 1; i++) {
            for (int j = 1; j < l2 + 1; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) { // 相同的时候不需要操作
                    dp[i][j] = dp[i - 1][j - 1];
                } else { // 不相同需要进行操作：删除、添加、修改
                    dp[i][j] = Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1);
                    dp[i][j] = Math.min(dp[i][j], dp[i - 1][j - 1] + 1);
                }
            }
        }
        return dp[l1][l2];
    }
}
