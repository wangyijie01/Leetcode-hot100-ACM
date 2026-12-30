package backtrack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 17. 电话号码的字母组合
 * 思路：数字到字母映射表 + 回溯组合，每层枚举当前数字对应的字母
 *
 * 输入：23
 * 输出：[ad, ae, af, bd, be, bf, cd, ce, cf]
 */
public class LetterCombinations {
    private static final String[] MAPPING = {
            "", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String digits = sc.hasNextLine() ? sc.nextLine().trim() : "";
        System.out.println(letterCombinations(digits));
        sc.close();
    }

    public static List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return res;
        }
        dfs(digits, 0, new StringBuilder(), res);
        return res;
    }

    private static void dfs(String digits, int idx, StringBuilder path, List<String> res) {
        if (idx == digits.length()) {
            res.add(path.toString());
            return;
        }
        String letters = MAPPING[digits.charAt(idx) - '0'];
        for (int i = 0; i < letters.length(); i++) {
            path.append(letters.charAt(i));
            dfs(digits, idx + 1, path, res);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
