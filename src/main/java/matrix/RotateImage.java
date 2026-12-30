package matrix;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 48. 旋转图像
 * 思路：原地顺时针旋转 90 度：先上下水平翻转，再沿主对角线翻转
 *
 * 输入：
 * 3
 * 1 2 3
 * 4 5 6
 * 7 8 9
 * 输出：[[7, 4, 1], [8, 5, 2], [9, 6, 3]]
 */
public class RotateImage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] matrix = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        rotate(matrix);
        System.out.println(Arrays.deepToString(matrix));
        sc.close();
    }

    public static void rotate(int[][] matrix) {
        int n = matrix.length;
        // 水平翻转
        for (int i = 0; i < n / 2; ++i) {
            for (int j = 0; j < n; ++j) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[n - i - 1][j];
                matrix[n - i - 1][j] = temp;
            }
        }
        // 主对角线翻转
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < i; ++j) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }
}
