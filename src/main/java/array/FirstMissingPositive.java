package array;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 41. 缺失的第一个正数
 * 思路：HashSet 存下出现过的数，再从 1 到 n 顺序找第一个缺失的正整数
 *
 * 输入：3,4,-1,1
 * 输出：2
 */
public class FirstMissingPositive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(firstMissingPositive(nums));
        sc.close();
    }

    public static int firstMissingPositive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int i = 1; i <= nums.length; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }
        return nums.length + 1;
    }
}
