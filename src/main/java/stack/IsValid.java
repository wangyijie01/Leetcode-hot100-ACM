package stack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 20. 有效的括号
 * 思路：先特判奇数长度，再用 HashMap 存右括号到左括号的映射配合栈做匹配
 *
 * 输入：()[]{}
 * 输出：true
 */
public class IsValid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.hasNextLine() ? sc.nextLine().trim() : "";
        System.out.println(isValid(s));
        sc.close();
    }

    public static boolean isValid(String s) {
        if (s.length() % 2 != 0) { // s 长度必须是偶数
            return false;
        }
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');

        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (!map.containsKey(c)) { // c 是左括号
                stack.push(c);
            } else if (stack.isEmpty() || map.get(c) != stack.pop()) {
                return false; // 没有左括号，或者左括号类型不对
            }
        }
        return stack.isEmpty(); // 所有左括号必须匹配完毕
    }
}
