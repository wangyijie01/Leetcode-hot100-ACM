package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 32. 最长有效括号
 * 思路：动态规划，dp[i] 表示以 s[i] 结尾的最长有效括号长度，仅在 ')' 处分两种前驱情况转移
 *
 * 输入：)()())
 * 输出：4
 */
public class LongestValidParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.hasNextLine() ? sc.nextLine().trim() : "";
        System.out.println(longestValidParentheses(s));
        sc.close();
    }

    public static int longestValidParentheses(String s) {
        int len = s.length();
        int[] dp = new int[len];
        int res = 0;

        for (int i = 1; i < len; i++) {
            if (s.charAt(i) == ')') {
                if (s.charAt(i - 1) == '(') {
                    dp[i] = (i - 2 >= 0) ? dp[i - 2] + 2 : 2;
                } else if (s.charAt(i - 1) == ')') {
                    int tmp = i - dp[i - 1] - 1;
                    if (tmp >= 0 && s.charAt(tmp) == '(') {
                        dp[i] = (tmp - 1 >= 0) ? dp[i - 1] + 2 + dp[tmp - 1] : dp[i - 1] + 2;
                    } else {
                        dp[i] = 0;
                    }
                }
                res = Math.max(res, dp[i]);
            }
        }
        return res;
    }
}
