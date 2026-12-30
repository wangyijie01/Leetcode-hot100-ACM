package dp;

import java.util.*;

/**
 * @Author: wangyijie
 * @Description: 139. 单词拆分
 * 思路：完全背包思想，valid[i] 表示前 i 个字符能否被字典拼出，枚举切分点 j 查 HashSet
 *
 * 输入：
 * leetcode
 * leet code
 * 输出：true
 */
public class WordBreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();
        String dictLine = sc.nextLine().trim();
        List<String> wordDict = dictLine.isEmpty()
                ? Collections.emptyList()
                : Arrays.asList(dictLine.split("[,\\s]+"));
        System.out.println(wordBreak(s, wordDict));
        sc.close();
    }

    public static boolean wordBreak(String s, List<String> wordDict) {
        HashSet<String> set = new HashSet<>(wordDict);
        boolean[] valid = new boolean[s.length() + 1];
        valid[0] = true;

        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i && !valid[i]; j++) {
                if (set.contains(s.substring(j, i)) && valid[j]) {
                    valid[i] = true;
                }
            }
        }
        return valid[s.length()];
    }
}
