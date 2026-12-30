package trick;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 169. 多数元素
 * 思路：摩尔投票法，维护候选众数与票数，票数归零时换候选人，时间 O(n) 空间 O(1)
 *
 * 输入：2,2,1,1,1,2,2
 * 输出：2
 */
public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(majorityElement(nums));
        sc.close();
    }

    public static int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }
        return candidate;
    }
}
