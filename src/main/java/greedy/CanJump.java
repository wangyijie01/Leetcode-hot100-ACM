package greedy;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 55. 跳跃游戏
 * 思路：贪心维护最大覆盖下标 cover，只在 i <= cover 范围内推进，覆盖到末尾即返回 true
 *
 * 输入：2,3,1,1,4
 * 输出：true
 */
public class CanJump {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(canJump(nums));
        sc.close();
    }

    public static boolean canJump(int[] nums) {
        int cover = 0; // 覆盖范围
        for (int i = 0; i <= cover; i++) {
            cover = Math.max(cover, i + nums[i]);
            if (cover >= nums.length - 1) { // 全覆盖
                return true;
            }
        }
        return false;
    }
}
