package matrix;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 73. 矩阵置零
 * 思路：原地置零 O(1) 空间：先记录首行首列是否有 0，再用首行首列充当行列置零标记
 *
 * 输入：
 * 3 3
 * 1 1 1
 * 1 0 1
 * 1 1 1
 * 输出：[[1, 0, 1], [0, 0, 0], [1, 0, 1]]
 */
public class SetZeroes {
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
        setZeroes(matrix);
        System.out.println(Arrays.deepToString(matrix));
        sc.close();
    }

    public static void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        // 记录第一行是否包含 0
        boolean firstRowHasZero = false;
        for (int x : matrix[0]) {
            if (x == 0) {
                firstRowHasZero = true;
                break;
            }
        }
        // 记录第一列是否包含 0
        boolean firstColHasZero = false;
        for (int i = 0; i < m; i++) {
            if (matrix[i][0] == 0) {
                firstColHasZero = true;
                break;
            }
        }

        // 用第一列 matrix[i][0] 保存 rowHasZero[i]，第一行 matrix[0][j] 保存 colHasZero[j]
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }
        if (firstColHasZero) {
            for (int[] row : matrix) {
                row[0] = 0;
            }
        }
        if (firstRowHasZero) {
            Arrays.fill(matrix[0], 0);
        }
    }
}
