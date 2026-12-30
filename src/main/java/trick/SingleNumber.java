package trick;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 136. 只出现一次的数字
 * 思路：异或运算性质：相同数异或为 0，0 异或任意数得本身，全部异或即得唯一元素
 *
 * 输入：4,1,2,1,2
 * 输出：4
 */
public class SingleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(singleNumber(nums));
        sc.close();
    }

    public static int singleNumber(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            ans ^= num;
        }
        return ans;
    }
}
