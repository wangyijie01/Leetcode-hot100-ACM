package stack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 155. 最小栈
 * 思路：辅助栈 min_stack 仅在 val <= 栈顶时压入，pop 时值相等才同步弹出，实现 O(1) 查最小值
 *
 * 输入：
 * 7
 * push -2
 * push 0
 * push -3
 * getMin
 * pop
 * top
 * getMin
 * 输出：
 * -3
 * 0
 * -2
 */
public class MinStack {
    private final Stack<Integer> stack;
    private final Stack<Integer> min_stack; // 维护堆栈中的最小值

    public MinStack() {
        stack = new Stack<>();
        min_stack = new Stack<>();
    }

    public void push(int val) {
        stack.push(val);
        if (min_stack.isEmpty() || val <= min_stack.peek()) {
            min_stack.add(val);
        }
    }

    public void pop() {
        if (stack.pop().equals(min_stack.peek())) {
            min_stack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return min_stack.peek();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int ops = sc.nextInt();
        MinStack stack = new MinStack();
        for (int i = 0; i < ops; i++) {
            String op = sc.next();
            if ("push".equals(op)) {
                stack.push(sc.nextInt());
            } else if ("pop".equals(op)) {
                stack.pop();
            } else if ("top".equals(op)) {
                System.out.println(stack.top());
            } else if ("getMin".equals(op)) {
                System.out.println(stack.getMin());
            }
        }
        sc.close();
    }
}
