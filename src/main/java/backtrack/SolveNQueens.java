package backtrack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 51. N 皇后
 * 思路：逐行回溯放皇后，用 isValid 检查同列及 45 度、135 度两条对角线是否冲突
 *
 * 输入：4
 * 输出：[[.Q.., ...Q, Q..., ..Q.], [..Q., Q..., ...Q, .Q..]]
 */
public class SolveNQueens {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(solveNQueens(n));
        sc.close();
    }

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] chessboard = new char[n][n];
        for (char[] c : chessboard) {
            Arrays.fill(c, '.');
        }
        backTrack(n, 0, chessboard, res);
        return res;
    }

    private static void backTrack(int n, int row, char[][] chessboard, List<List<String>> res) {
        if (row == n) {
            res.add(array2List(chessboard));
            return;
        }
        for (int col = 0; col < n; ++col) {
            if (isValid(row, col, n, chessboard)) {
                chessboard[row][col] = 'Q';
                backTrack(n, row + 1, chessboard, res);
                chessboard[row][col] = '.';
            }
        }
    }

    private static List<String> array2List(char[][] chessboard) {
        List<String> list = new ArrayList<>();
        for (char[] c : chessboard) {
            list.add(String.copyValueOf(c));
        }
        return list;
    }

    private static boolean isValid(int row, int col, int n, char[][] chessboard) {
        // 检查列
        for (int i = 0; i < row; i++) {
            if (chessboard[i][col] == 'Q') {
                return false;
            }
        }
        // 检查 45 度对角线
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (chessboard[i][j] == 'Q') {
                return false;
            }
        }
        // 检查 135 度对角线
        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (chessboard[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }
}
