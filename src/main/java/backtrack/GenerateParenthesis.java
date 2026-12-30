package backtrack;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 22. 括号生成
 * 思路：回溯剪枝：左括号数 < n 才能放 '('，右括号数 < 左括号数 才能放 ')'
 *
 * 输入：3
 * 输出：[((())), (()()), (())(), ()(()), ()()()]
 */
public class GenerateParenthesis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(generateParenthesis(n));
        sc.close();
    }

    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        dfs(n, 0, 0, new StringBuilder(), res);
        return res;
    }

    private static void dfs(int n, int open, int close, StringBuilder path, List<String> res) {
        if (path.length() == 2 * n) {
            res.add(path.toString());
            return;
        }
        if (open < n) {
            path.append('(');
            dfs(n, open + 1, close, path, res);
            path.deleteCharAt(path.length() - 1);
        }
        if (close < open) {
            path.append(')');
            dfs(n, open, close + 1, path, res);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
