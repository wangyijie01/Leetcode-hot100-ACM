package binarysearch;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 74. 搜索二维矩阵
 * 思路：从右上角 (0, n-1) 出发：小于 target 往下移，大于 target 往左移，时间 O(m+n)
 *
 * 输入：
 * 3 4
 * 1 3 5 7
 * 10 11 16 20
 * 23 30 34 60
 * 3
 * 输出：true
 */
public class SearchMatrix {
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
        int m = matrix.length;
        int n = matrix[0].length;
        int i = 0;
        int j = n - 1;
        while (i < m && j >= 0) {
            if (matrix[i][j] == target) {
                return true;
            } else if (matrix[i][j] < target) {
                i++;
            } else {
                j--;
            }
        }
        return false;
    }
}
