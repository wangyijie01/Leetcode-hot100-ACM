package backtrack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 79. 单词搜索
 * 思路：DFS + 回溯，访问过的格子原地改成空格防重复走，返回前恢复原字符
 *
 * 输入：
 * 3 4
 * A B C E
 * S F C S
 * A D E E
 * ABCCED
 * 输出：true
 */
public class Exist {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        char[][] board = new char[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = sc.next().charAt(0);
            }
        }
        String word = sc.next();
        System.out.println(exist(board, word));
        sc.close();
    }

    public static boolean exist(char[][] board, String word) {
        char[] words = word.toCharArray();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (dfs(board, words, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean dfs(char[][] board, char[] words, int i, int j, int k) {
        if (i >= board.length || i < 0 || j >= board[i].length || j < 0 || board[i][j] != words[k]) {
            return false;
        }
        if (k == words.length - 1) {
            return true;
        }

        board[i][j] = ' ';
        // 向四个方向走
        boolean res = dfs(board, words, i + 1, j, k + 1)
                || dfs(board, words, i - 1, j, k + 1)
                || dfs(board, words, i, j + 1, k + 1)
                || dfs(board, words, i, j - 1, k + 1);
        board[i][j] = words[k]; // 恢复现场
        return res;
    }
}
