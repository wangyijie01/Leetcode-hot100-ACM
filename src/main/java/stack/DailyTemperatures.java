package stack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 739. 每日温度
 * 思路：单调栈从右向左遍历，栈中存下标且对应温度自顶向下递增，栈顶即右侧第一个更高温度
 *
 * 输入：73,74,75,71,69,72,76,73
 * 输出：[1, 1, 4, 2, 1, 1, 0, 0]
 */
public class DailyTemperatures {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] temperatures = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            temperatures[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(Arrays.toString(dailyTemperatures(temperatures)));
        sc.close();
    }

    public static int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] res = new int[n];
        Arrays.fill(res, 0);

        Stack<Integer> stack = new Stack<>(); // 栈中存元素下标
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && temperatures[stack.peek()] <= temperatures[i]) {
                stack.pop(); // 实现单调性
            }
            if (!stack.isEmpty()) { // 获取结果
                res[i] = stack.peek() - i;
            }
            stack.push(i); // 压入栈中，栈中从上到下对应的温度依次上升
        }
        return res;
    }
}
