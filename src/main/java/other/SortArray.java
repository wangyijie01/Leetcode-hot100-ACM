package other;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 912. 排序数组
 * 思路：随机化快排：加入已有序提前返回剪枝 + 双指针相向 partition，避免退化
 *
 * 输入：5,2,3,1
 * 输出：[1, 2, 3, 5]
 */
public class SortArray {
    private static final Random rand = new Random();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(Arrays.toString(sortArray(nums)));
        sc.close();
    }

    public static int[] sortArray(int[] nums) {
        quicksort(nums, 0, nums.length - 1); // 闭区间
        return nums;
    }

    private static void quicksort(int[] nums, int left, int right) {
        boolean ordered = true;
        for (int i = left; i < right; i++) {
            if (nums[i] > nums[i + 1]) {
                ordered = false;
                break;
            }
        }
        if (ordered) {
            return;
        }
        int index = partition(nums, left, right);
        quicksort(nums, left, index - 1);
        quicksort(nums, index + 1, right);
    }

    private static int partition(int[] nums, int left, int right) {
        int i = left + rand.nextInt(right - left + 1);
        int pivot = nums[i];
        swap(nums, left, i);

        int l = left + 1;
        int r = right;
        while (true) {
            while (l <= r && nums[l] < pivot) {
                l++;
            }
            while (l <= r && nums[r] > pivot) {
                r--;
            }
            if (l >= r) {
                break;
            }
            swap(nums, l, r);
            l++;
            r--;
        }
        swap(nums, left, r);
        return r;
    }

    private static void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }
}
