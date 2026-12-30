package trick;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 287. 寻找重复数
 * 思路：HashSet 遍历判重，首次遇到已存在元素直接返回
 *
 * 输入：1,3,4,2,2
 * 输出：2
 */
public class FindDuplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(findDuplicate(nums));
        sc.close();
    }

    public static int findDuplicate(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (set.contains(num)) {
                return num;
            }
            set.add(num);
        }
        return -1;
    }
}
