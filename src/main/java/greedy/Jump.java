package greedy;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 45. 跳跃游戏 II
 * 思路：贪心记录当前步覆盖边界 curCover 和下一步最远位置 maxCover，走到边界就步数 +1
 *
 * 输入：2,3,1,1,4
 * 输出：2
 */
public class Jump {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(jump(nums));
        sc.close();
    }

    public static int jump(int[] nums) {
        if (nums.length == 1) { // 只有一个数字时不需要跳
            return 0;
        }
        int count = 0;    // 记录跳跃次数
        int curCover = 0; // 当前的覆盖最大区域
        int maxCover = 0; // 最大的覆盖区域
        for (int i = 0; i < nums.length; i++) {
            maxCover = Math.max(maxCover, i + nums[i]);
            // 说明当前一步，再跳一步就到达了末尾
            if (maxCover >= nums.length - 1) {
                count++;
                break;
            }
            // 走到当前覆盖的最大区域时，更新下一步可达的最大区域
            if (i == curCover) {
                curCover = maxCover;
                count++;
            }
        }
        return count;
    }
}
