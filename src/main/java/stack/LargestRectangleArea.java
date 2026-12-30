package stack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 84. 柱状图中最大的矩形
 * 思路：单调栈一次遍历求出每根柱子左右首个更矮柱子的位置 left[] 与 right[]，再算最大矩形面积
 *
 * 输入：2,1,5,6,2,3
 * 输出：10
 */
public class LargestRectangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();
        String[] parts = line.split("[,\\s]+");
        int[] heights = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            heights[i] = Integer.parseInt(parts[i]);
        }
        System.out.println(largestRectangleArea(heights));
        sc.close();
    }

    public static int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(right, n);

        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                right[st.peek()] = i;
                st.pop();
            }
            left[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        int res = 0;
        for (int i = 0; i < n; i++) {
            res = Math.max(res, (right[i] - left[i] - 1) * heights[i]);
        }
        return res;
    }
}
