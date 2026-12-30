package graph;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 207. 课程表
 * 思路：有向图判环，三色标记 DFS（0 未访问，1 访问中，2 已确认无环），遇到 1 即存在循环依赖
 *
 * 输入：
 * 2 1
 * 1 0
 * (numCourses m, 接下来 m 行先修关系 a b 表示学 a 前需先学 b)
 * 输出：true
 */
public class CanFinish {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numCourses = sc.nextInt();
        int m = sc.nextInt();
        int[][] prerequisites = new int[m][2];
        for (int i = 0; i < m; i++) {
            prerequisites[i][0] = sc.nextInt();
            prerequisites[i][1] = sc.nextInt();
        }
        System.out.println(canFinish(numCourses, prerequisites));
        sc.close();
    }

    @SuppressWarnings("unchecked")
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] g = new ArrayList[numCourses];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] p : prerequisites) {
            g[p[1]].add(p[0]);
        }

        int[] colors = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (colors[i] == 0 && dfs(i, g, colors)) {
                return false; // 有环
            }
        }
        return true; // 没有环
    }

    // 返回 true 表示找到了环
    private static boolean dfs(int x, List<Integer>[] g, int[] colors) {
        colors[x] = 1; // x 正在访问中
        for (int y : g[x]) {
            if (colors[y] == 1 || (colors[y] == 0 && dfs(y, g, colors))) {
                return true; // 找到了环
            }
        }
        colors[x] = 2; // x 完全访问完毕，从 x 出发无法找到环
        return false;
    }
}
