package backtrack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 131. 分割回文串
 * 思路：回溯切割，用 StringBuilder 逐字符拼接子串，双指针判断回文后再往后递归
 *
 * 输入：aab
 * 输出：[[a, a, b], [aa, b]]
 */
public class Partition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        System.out.println(partition(s));
        sc.close();
    }

    public static List<List<String>> partition(String s) {
        List<List<String>> res = new LinkedList<>();
        List<String> path = new LinkedList<>();
        backtracking(s, 0, new StringBuilder(), path, res);
        return res;
    }

    private static void backtracking(String s, int index, StringBuilder sb,
                                     List<String> path, List<List<String>> res) {
        if (index == s.length()) { // 收集结果
            res.add(new LinkedList<>(path));
            return;
        }
        for (int i = index; i < s.length(); i++) {
            sb.append(s.charAt(i));
            if (check(sb)) {
                path.add(sb.toString());
                backtracking(s, i + 1, new StringBuilder(), path, res); // 从 i + 1 开始，因为不能重复
                path.remove(path.size() - 1);
            }
        }
    }

    private static boolean check(StringBuilder sb) { // 判断 sb 是否是回文
        for (int i = 0, j = sb.length() - 1; i < j; i++, j--) {
            if (sb.charAt(i) != sb.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}
