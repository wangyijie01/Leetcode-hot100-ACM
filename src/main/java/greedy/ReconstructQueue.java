package greedy;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 406. 根据身高重建队列
 * 思路：贪心：身高 h 降序、k 升序排序，再把每个人直接插到 LinkedList 的下标 k 处
 *
 * 输入：
 * 6
 * 7 0
 * 4 4
 * 7 1
 * 5 0
 * 6 1
 * 5 2
 * 输出：[[5, 0], [7, 0], [5, 2], [6, 1], [4, 4], [7, 1]]
 */
public class ReconstructQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] people = new int[n][2];
        for (int i = 0; i < n; i++) {
            people[i][0] = sc.nextInt();
            people[i][1] = sc.nextInt();
        }
        System.out.println(Arrays.deepToString(reconstructQueue(people)));
        sc.close();
    }

    public static int[][] reconstructQueue(int[][] people) {
        Arrays.sort(people, (x, y) -> {
            if (x[0] == y[0]) {
                return x[1] - y[1];
            }
            return y[0] - x[0];
        });

        LinkedList<int[]> res = new LinkedList<>();
        for (int i = 0; i < people.length; i++) {
            res.add(people[i][1], people[i]);
        }
        return res.toArray(new int[res.size()][2]);
    }
}
