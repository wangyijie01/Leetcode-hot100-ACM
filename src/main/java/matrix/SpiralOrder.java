package matrix;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 54. 螺旋矩阵
 * 思路：方向数组 DIRS 顺时针模拟遍历，走过的格子标为 Integer.MAX_VALUE，越界或已访问就顺时针转向
 *
 * 输入：
 * 3 3
 * 1 2 3
 * 4 5 6
 * 7 8 9
 * 输出：[1, 2, 3, 6, 9, 8, 7, 4, 5]
 */
public class SpiralOrder {
    private static final int[][] DIRS = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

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
        System.out.println(spiralOrder(matrix));
        sc.close();
    }

    public static List<Integer> spiralOrder(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        List<Integer> res = new ArrayList<>(m * n);
        int di = 0; // 表示方向
        int i = 0;
        int j = 0;

        for (int k = 0; k < m * n; k++) { // 一共 m * n 个数字
            res.add(matrix[i][j]);
            matrix[i][j] = Integer.MAX_VALUE;

            int x = i + DIRS[di][0];
            int y = j + DIRS[di][1];
            if (x < 0 || x >= m || y < 0 || y >= n || matrix[x][y] == Integer.MAX_VALUE) {
                di = (di + 1) % 4;
            }
            i += DIRS[di][0];
            j += DIRS[di][1];
        }
        return res;
    }
}
