package priority;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 347. 前 K 个高频元素
 * 思路：HashMap 统计词频 + 容量为 k 的小顶堆筛选前 k 高频元素，最后倒序填入结果数组
 *
 * 输入：
 * 1,1,1,2,2,3
 * 2
 * 输出：[1, 2]
 */
public class TopKFrequent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int k = sc.nextInt();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(Arrays.toString(topKFrequent(nums, k)));
        sc.close();
    }

    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // 小顶堆，按出现次数从小到大排序
        Queue<int[]> q = new PriorityQueue<>((x, y) -> x[1] - y[1]);
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            q.add(new int[]{entry.getKey(), entry.getValue()});
            if (q.size() > k) {
                q.poll();
            }
        }

        int[] res = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            res[i] = q.poll()[0];
        }
        return res;
    }
}
