package stack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 394. 字符串解码
 * 思路：递归解码，遇字母直接拼接，遇数字用 balance 括号计数找对应 ']' 后递归展开并重复 k 次
 *
 * 输入：3[a2[c]]
 * 输出：accaccacc
 */
public class DecodeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        System.out.println(decodeString(s));
        sc.close();
    }

    public static String decodeString(String s) {
        if (s.isEmpty()) {
            return s;
        }
        // s[0] 是字母
        if (Character.isLetter(s.charAt(0))) {
            return s.charAt(0) + decodeString(s.substring(1));
        }

        // s[0] 是数字，后面至少有一对括号
        int i = s.indexOf('['); // 左括号下标
        int balance = 1; // 左括号个数减去右括号个数，== 0 时匹配成功
        for (int j = i + 1; ; j++) {
            char c = s.charAt(j);
            if (c == '[') {
                balance++;
            } else if (c == ']') {
                balance--;
                if (balance == 0) {
                    int k = Integer.parseInt(s.substring(0, i)); // 重复次数 k
                    String t = decodeString(s.substring(i + 1, j)); // 递归解析括号内部
                    return t.repeat(k) + decodeString(s.substring(j + 1));
                }
            }
        }
    }
}
