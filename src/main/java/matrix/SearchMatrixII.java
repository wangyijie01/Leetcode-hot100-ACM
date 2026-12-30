package matrix;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 240. 搜索二维矩阵 II
 * 思路：从右上角出发逐步排除整行或整列，小于 target 向下、大于 target 向左
 *
 * 输入：
 * 5 5
 * 1 4 7 11 15
 * 2 5 8 12 19
 * 3 6 9 16 22
 * 10 13 14 17 24
 * 18 21 23 26 30
 * 5
 * 输出：true
 */
public class SearchMatrixII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] matrix = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int target = sc.nextInt();
        System.out.println(searchMatrix(matrix, target));
        sc.close();
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int row = 0;
        int col = matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] > target) {
                col--;
            } else {
                row++;
            }
        }
        return false;
    }
}
