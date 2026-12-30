package slidingwindow;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 239. 滑动窗口最大值
 * 思路：单调递减双端队列存下标，队头过期及时出队、入队前弹掉尾部更小元素，队头始终为窗口最大值
 *
 * 输入：
 * 1,3,-1,-3,5,3,6,7
 * 3
 * 输出：
 * [3, 3, 5, 5, 6, 7]
 */
public class MaxSlidingWindow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        int k = sc.nextInt();
        String[] parts = line.split("[,\\s]+");
        int[] nums = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            nums[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(Arrays.toString(maxSlidingWindow(nums, k)));
        sc.close();
    }

    public static int[] maxSlidingWindow(int[] nums, int k) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        int n = nums.length;
        int[] res = new int[n - k + 1]; // 存放最终结果
        int index = 0;

        for (int i = 0; i < n; i++) {
            // 1. 队列头结点需要在 [i - k + 1, i] 范围内，不符合则弹出
            while (!deque.isEmpty() && deque.peek() < i - k + 1) {
                deque.poll();
            }
            // 2. 维护单调递减队列：新元素 > 队尾元素，弹出队尾
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast();
            }
            deque.add(i);
            if (i >= k - 1) {
                res[index++] = nums[deque.peek()];
            }
        }
        return res;
    }
}
