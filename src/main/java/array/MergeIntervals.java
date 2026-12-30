package array;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 56. 合并区间
 * 思路：贪心，先根据左边界升序排序，再维护当前合并区间 [l, r]，重叠就扩右边界，不重叠就写入结果
 *
 * 输入：
 * 4
 * 1 3
 * 2 6
 * 8 10
 * 15 18
 * 输出：[[1, 6], [8, 10], [15, 18]]
 */
public class MergeIntervals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] intervals = new int[n][2];
        for (int i = 0; i < n; i++) {
            intervals[i][0] = sc.nextInt();
            intervals[i][1] = sc.nextInt();
        }
        System.out.println(Arrays.deepToString(merge(intervals)));
        sc.close();
    }

    public static int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return new int[0][2];
        }
        // 左边界升序排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> res = new LinkedList<>();

        int l = intervals[0][0];
        int r = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] > r) { // 不重叠，加入区间并更新 l, r
                res.add(new int[]{l, r});
                l = intervals[i][0];
                r = intervals[i][1];
            } else { // 重叠，更新最大右边界
                r = Math.max(r, intervals[i][1]);
            }
        }
        res.add(new int[]{l, r});
        return res.toArray(new int[res.size()][2]);
    }
}
