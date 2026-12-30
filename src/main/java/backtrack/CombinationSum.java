package backtrack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 39. 组合总和
 * 思路：回溯 + 排序剪枝，元素可重复选所以递归仍传当前下标 i，sum + candidates[i] > target 时直接 break
 *
 * 输入：
 * 2,3,6,7
 * 7
 * 输出：[[2, 2, 3], [7]]
 */
public class CombinationSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int target = sc.nextInt();
        String[] parts = line.split("[,\\s]+");
        int[] candidates = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            candidates[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(combinationSum(candidates, target));
        sc.close();
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates); // 先进行排序
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        tracking(candidates, target, 0, 0, path, res);
        return res;
    }

    private static void tracking(int[] candidates, int target, int index, int sum,
                                 List<Integer> path, List<List<Integer>> res) {
        if (sum == target) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = index; i < candidates.length; i++) {
            if (sum + candidates[i] > target) {
                break;
            }
            sum += candidates[i];
            path.add(candidates[i]);
            tracking(candidates, target, i, sum, path, res);
            path.remove(path.size() - 1);
            sum -= candidates[i];
        }
    }
}
