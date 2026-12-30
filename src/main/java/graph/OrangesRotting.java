package graph;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 994. 腐烂的橘子
 * 思路：多源 BFS，先把所有初始腐烂橘子入队，每轮向外扩散一层，最后检查是否还有新鲜橘子
 *
 * 输入：
 * 3 3
 * 2 1 1
 * 1 1 0
 * 0 1 1
 * 输出：4
 */
public class OrangesRotting {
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
        System.out.println(orangesRotting(grid));
        sc.close();
    }

    public static int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> queue = new ArrayDeque<>();
        int count = 0; // 新鲜橘子数量

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    count++;
                } else if (grid[i][j] == 2) {
                    queue.add(new int[]{i, j});
                }
            }
        }

        int res = 0; // 腐烂的轮数（分钟数）
        while (count > 0 && !queue.isEmpty()) {
            res++;
            int size = queue.size();
            for (int k = 0; k < size; k++) {
                int[] orange = queue.remove();
                int i = orange[0];
                int j = orange[1];
                if (i + 1 < m && grid[i + 1][j] == 1) {
                    grid[i + 1][j] = 2;
                    count--;
                    queue.add(new int[]{i + 1, j});
                }
                if (i - 1 >= 0 && grid[i - 1][j] == 1) {
                    grid[i - 1][j] = 2;
                    count--;
                    queue.add(new int[]{i - 1, j});
                }
                if (j + 1 < n && grid[i][j + 1] == 1) {
                    grid[i][j + 1] = 2;
                    count--;
                    queue.add(new int[]{i, j + 1});
                }
                if (j - 1 >= 0 && grid[i][j - 1] == 1) {
                    grid[i][j - 1] = 2;
                    count--;
                    queue.add(new int[]{i, j - 1});
                }
            }
        }
        return count > 0 ? -1 : res;
    }
}
