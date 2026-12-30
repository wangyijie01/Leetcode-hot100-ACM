package trick;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 75. 颜色分类
 * 思路：荷兰国旗三指针（low / mid / high）一趟原地划分 0、1、2 三个区域
 *
 * 输入：2,0,2,1,1,0
 * 输出：[0, 0, 1, 1, 2, 2]
 */
public class SortColors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        sortColors(nums);
        System.out.println(Arrays.toString(nums));
        sc.close();
    }

    public static void sortColors(int[] nums) {
        int p0 = 0, cur = 0, p2 = nums.length - 1;
        while (cur <= p2) {
            if (nums[cur] == 0) {
                swap(nums, p0++, cur++);
            } else if (nums[cur] == 2) {
                swap(nums, cur, p2--);
            } else {
                cur++;
            }
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
